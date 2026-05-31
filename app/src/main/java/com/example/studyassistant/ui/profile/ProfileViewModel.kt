package com.example.studyassistant.ui.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.studyassistant.data.repository.CheckInRepository
import com.example.studyassistant.data.repository.PomodoroRepository
import com.example.studyassistant.data.repository.UserRepository
import com.example.studyassistant.data.repository.WordRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*
import java.util.Calendar
import javax.inject.Inject

data class ProfileUiState(
    val checkInDays: Int = 0,
    val studyMinutes: Int = 0,
    val wordCount: Int = 0,
    val pomodoroCount: Int = 0
)

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val checkInRepository: CheckInRepository,
    private val pomodoroRepository: PomodoroRepository,
    private val wordRepository: WordRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    private var statsJob: Job? = null

    init {
        viewModelScope.launch {
            userRepository.getUserSettings().collect { settings ->
                val examMode = settings?.examMode ?: "考研"
                loadStats(examMode)
            }
        }
    }

    private fun loadStats(examMode: String) {
        statsJob?.cancel()
        statsJob = viewModelScope.launch {
            _uiState.value = ProfileUiState()

            launch {
                try {
                    checkInRepository.getTotalCheckInDays(examMode).collect { days ->
                        _uiState.update { it.copy(checkInDays = days) }
                    }
                } catch (_: Exception) { }
            }
            launch {
                try {
                    pomodoroRepository.getTodayTotalDuration(examMode).collect { minutes ->
                        _uiState.update { it.copy(studyMinutes = minutes ?: 0) }
                    }
                } catch (_: Exception) { }
            }
            launch {
                try {
                    pomodoroRepository.getTodayCompletedCount(examMode).collect { count ->
                        _uiState.update { it.copy(pomodoroCount = count) }
                    }
                } catch (_: Exception) { }
            }
            launch {
                try {
                    val todayStart = Calendar.getInstance().apply {
                        set(Calendar.HOUR_OF_DAY, 0)
                        set(Calendar.MINUTE, 0)
                        set(Calendar.SECOND, 0)
                    }.timeInMillis
                    wordRepository.getTodayLearnedCount(examMode, todayStart).collect { count ->
                        _uiState.update { it.copy(wordCount = count) }
                    }
                } catch (_: Exception) { }
            }
        }
    }
}
