package com.example.studyassistant.ui.exam

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.studyassistant.data.local.entity.ReciteContent
import com.example.studyassistant.data.repository.ReciteRepository
import com.example.studyassistant.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ReciteUiState(
    val examMode: String = "考研",
    val contents: List<ReciteContent> = emptyList(),
    val selectedCategory: String = "全部"
)

@HiltViewModel
class ReciteViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val reciteRepository: ReciteRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ReciteUiState())
    val uiState: StateFlow<ReciteUiState> = _uiState.asStateFlow()

    private var modeDataJob: Job? = null

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            try {
                userRepository.getUserSettings().collect { settings ->
                    val examMode = settings?.examMode ?: "考研"
                    _uiState.update { state ->
                        state.copy(examMode = examMode)
                    }
                    loadModeData(examMode)
                }
            } catch (e: Exception) {
                loadModeData("考研")
            }
        }
    }

    private fun loadModeData(examMode: String) {
        modeDataJob?.cancel()
        modeDataJob = viewModelScope.launch {
            launch {
                try {
                    reciteRepository.getAllContents(examMode).collect { contents ->
                        _uiState.update { state ->
                            state.copy(contents = contents)
                        }
                    }
                } catch (_: Exception) { }
            }
        }
    }

    fun addContent(title: String, content: String, category: String, subject: String?) {
        viewModelScope.launch {
            try {
                val reciteContent = ReciteContent(
                    examMode = _uiState.value.examMode,
                    title = title,
                    content = content,
                    category = category,
                    subject = subject
                )
                reciteRepository.insertContent(reciteContent)
            } catch (_: Exception) { }
        }
    }

    fun deleteContent(content: ReciteContent) {
        viewModelScope.launch {
            try {
                reciteRepository.deleteContent(content)
            } catch (_: Exception) { }
        }
    }

    fun selectCategory(category: String) {
        _uiState.update { state -> state.copy(selectedCategory = category) }
    }
}
