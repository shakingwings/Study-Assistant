package com.example.studyassistant.ui.settings

import android.content.Context
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.studyassistant.data.local.entity.Word
import com.example.studyassistant.data.repository.UserRepository
import com.example.studyassistant.data.repository.WordRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class WordBookUiState(
    val selectedBook: String = "graduate_english",
    val customBooks: List<WordBook> = emptyList(),
    val isImporting: Boolean = false,
    val importMessage: String? = null
)

@HiltViewModel
class WordBookViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
    private val userRepository: UserRepository,
    private val wordRepository: WordRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(WordBookUiState())
    val uiState: StateFlow<WordBookUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            try {
                val settings = userRepository.getUserSettingsOnce()
            } catch (_: Exception) { }
        }
    }

    fun selectBook(bookId: String) {
        _uiState.update { it.copy(selectedBook = bookId) }
    }

    fun importWordsFromUri(uri: Uri, bookName: String, description: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isImporting = true, importMessage = null) }
            try {
                val examMode = userRepository.getUserSettingsOnce()?.examMode ?: "考研"
                val bookType = "custom_${System.currentTimeMillis()}"

                val inputStream = context.contentResolver.openInputStream(uri)
                val content = inputStream?.bufferedReader()?.use { it.readText() } ?: ""
                inputStream?.close()

                if (content.isBlank()) {
                    _uiState.update { it.copy(isImporting = false, importMessage = "文件内容为空") }
                    return@launch
                }

                val words = parseWordFile(content, examMode, bookType)

                if (words.isEmpty()) {
                    _uiState.update { it.copy(isImporting = false, importMessage = "未找到有效单词，请检查文件格式") }
                    return@launch
                }

                wordRepository.insertWords(words)

                val newBook = WordBook(
                    id = bookType,
                    name = bookName,
                    wordCount = words.size,
                    description = description.ifBlank { "导入${words.size}个单词" },
                    isCustom = true
                )
                _uiState.update { state ->
                    state.copy(
                        customBooks = state.customBooks + newBook,
                        isImporting = false,
                        importMessage = "成功导入 ${words.size} 个单词"
                    )
                }
            } catch (e: Exception) {
                _uiState.update { it.copy(isImporting = false, importMessage = "导入失败: ${e.message}") }
            }
        }
    }

    fun clearImportMessage() {
        _uiState.update { it.copy(importMessage = null) }
    }

    private fun parseWordFile(content: String, examMode: String, bookType: String): List<Word> {
        val words = mutableListOf<Word>()
        val lines = content.lines().filter { it.isNotBlank() }

        for (line in lines) {
            // Try different formats:
            // 1. word\tmeaning
            // 2. word,meaning
            // 3. word meaning (space separated)
            val parts = when {
                line.contains('\t') -> line.split('\t', limit = 2)
                line.contains(',') -> line.split(',', limit = 2)
                else -> line.split(Regex("\\s+"), limit = 2)
            }

            if (parts.size >= 2) {
                val wordText = parts[0].trim()
                val meaning = parts[1].trim()
                if (wordText.isNotBlank() && meaning.isNotBlank()) {
                    words.add(
                        Word(
                            examMode = examMode,
                            word = wordText,
                            meaning = meaning,
                            bookType = bookType,
                            isCustom = true
                        )
                    )
                }
            }
        }
        return words
    }
}
