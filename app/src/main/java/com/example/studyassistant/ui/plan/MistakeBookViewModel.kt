package com.example.studyassistant.ui.plan

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.studyassistant.data.local.entity.MistakeQuestion
import com.example.studyassistant.data.repository.MistakeRepository
import com.example.studyassistant.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class MistakeBookUiState(
    val examMode: String = "考研",
    val mistakes: List<MistakeQuestion> = emptyList(),
    val selectedSubject: String = "全部"
)

@HiltViewModel
class MistakeBookViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val mistakeRepository: MistakeRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(MistakeBookUiState())
    val uiState: StateFlow<MistakeBookUiState> = _uiState.asStateFlow()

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
                    mistakeRepository.getAllMistakes(examMode).collect { mistakes ->
                        _uiState.update { state ->
                            state.copy(mistakes = mistakes)
                        }
                    }
                } catch (_: Exception) { }
            }
        }
    }

    fun addMistake(subject: String, question: String, answer: String, analysis: String?) {
        viewModelScope.launch {
            try {
                val mistake = MistakeQuestion(
                    examMode = _uiState.value.examMode,
                    subject = subject,
                    questionContent = question,
                    answer = answer,
                    analysis = analysis
                )
                mistakeRepository.insertMistake(mistake)
            } catch (_: Exception) { }
        }
    }

    fun deleteMistake(mistake: MistakeQuestion) {
        viewModelScope.launch {
            try {
                mistakeRepository.deleteMistake(mistake)
            } catch (_: Exception) { }
        }
    }

    fun selectSubject(subject: String) {
        _uiState.update { state -> state.copy(selectedSubject = subject) }
    }
}
