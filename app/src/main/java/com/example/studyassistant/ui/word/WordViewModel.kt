package com.example.studyassistant.ui.word

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.studyassistant.data.local.entity.Word
import com.example.studyassistant.data.repository.GoalRepository
import com.example.studyassistant.data.repository.UserRepository
import com.example.studyassistant.data.repository.WordRepository
import com.example.studyassistant.util.EbbinghausUtil
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class WordUiState(
    val examMode: String = "考研",
    val currentWord: Word? = null,
    val isFlipped: Boolean = false,
    val wordsToLearn: List<Word> = emptyList(),
    val currentIndex: Int = 0,
    val todayLearnedCount: Int = 0,
    val todayReviewCount: Int = 0,
    val totalWords: Int = 0,
    val masteredWords: Int = 0,
    val isLoading: Boolean = false
)

@HiltViewModel
class WordViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val wordRepository: WordRepository,
    private val goalRepository: GoalRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(WordUiState())
    val uiState: StateFlow<WordUiState> = _uiState.asStateFlow()

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            try {
                userRepository.getUserSettings().collect { settings ->
                    settings?.let {
                        _uiState.update { state -> state.copy(examMode = it.examMode) }
                        loadWords(it.examMode)
                    }
                }
            } catch (_: Exception) { }
        }
    }

    private fun loadWords(examMode: String) {
        viewModelScope.launch {
            try {
                wordRepository.getWordCount(examMode).collect { count ->
                    _uiState.update { state -> state.copy(totalWords = count) }
                }
            } catch (_: Exception) { }
        }

        viewModelScope.launch {
            try {
                wordRepository.getMasteredWordCount(examMode).collect { count ->
                    _uiState.update { state -> state.copy(masteredWords = count) }
                }
            } catch (_: Exception) { }
        }

        viewModelScope.launch {
            try {
                val now = System.currentTimeMillis()
                wordRepository.getWordsForReview(examMode, now).collect { words ->
                    if (words.isNotEmpty()) {
                        _uiState.update { state ->
                            state.copy(
                                wordsToLearn = words,
                                currentWord = words.first(),
                                currentIndex = 0,
                                todayReviewCount = words.size
                            )
                        }
                    } else {
                        loadNewWords(examMode)
                    }
                }
            } catch (_: Exception) { }
        }
    }

    private fun loadNewWords(examMode: String) {
        viewModelScope.launch {
            try {
                val newWords = wordRepository.getRandomNewWords(examMode, 20)
                if (newWords.isNotEmpty()) {
                    _uiState.update { state ->
                        state.copy(
                            wordsToLearn = newWords,
                            currentWord = newWords.first(),
                            currentIndex = 0
                        )
                    }
                }
            } catch (_: Exception) { }
        }
    }

    fun flipCard() {
        _uiState.update { state -> state.copy(isFlipped = !state.isFlipped) }
    }

    fun markAsKnown() {
        val currentWord = _uiState.value.currentWord ?: return
        viewModelScope.launch {
            try {
                wordRepository.updateWordMastery(currentWord.id, 2)
                goalRepository.incrementWordCompleted(_uiState.value.examMode)
                moveToNextWord()
            } catch (_: Exception) { }
        }
    }

    fun markAsVague() {
        val currentWord = _uiState.value.currentWord ?: return
        viewModelScope.launch {
            try {
                wordRepository.updateWordMastery(currentWord.id, 1)
                val nextReviewTime = EbbinghausUtil.getNextReviewTime(
                    System.currentTimeMillis(),
                    currentWord.learnCount
                )
                wordRepository.updateWord(currentWord.copy(nextReviewTime = nextReviewTime))
                moveToNextWord()
            } catch (_: Exception) { }
        }
    }

    fun markAsUnknown() {
        val currentWord = _uiState.value.currentWord ?: return
        viewModelScope.launch {
            try {
                wordRepository.updateWordMastery(currentWord.id, 0)
                moveToNextWord()
            } catch (_: Exception) { }
        }
    }

    private fun moveToNextWord() {
        val state = _uiState.value
        val nextIndex = state.currentIndex + 1

        if (nextIndex < state.wordsToLearn.size) {
            _uiState.update { currentState ->
                currentState.copy(
                    currentIndex = nextIndex,
                    currentWord = state.wordsToLearn[nextIndex],
                    isFlipped = false,
                    todayLearnedCount = currentState.todayLearnedCount + 1
                )
            }
        } else {
            // 当前批次完成，加载新词
            _uiState.update { currentState ->
                currentState.copy(
                    todayLearnedCount = currentState.todayLearnedCount + 1,
                    isLoading = true
                )
            }
            loadNewWords(state.examMode)
        }
    }

    fun importWords(words: List<Word>) {
        viewModelScope.launch {
            wordRepository.insertWords(words)
        }
    }
}
