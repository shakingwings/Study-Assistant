package com.example.studyassistant.ui.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.studyassistant.data.local.entity.Countdown
import com.example.studyassistant.data.repository.CountdownRepository
import com.example.studyassistant.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*
import javax.inject.Inject

data class CountdownUiState(
    val countdowns: List<Countdown> = emptyList(),
    val examMode: String = "考研",
    val hasExamDate: Boolean = false
)

@HiltViewModel
class CountdownViewModel @Inject constructor(
    private val countdownRepository: CountdownRepository,
    private val userRepository: UserRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CountdownUiState())
    val uiState: StateFlow<CountdownUiState> = _uiState.asStateFlow()

    private val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            try {
                val examMode = userRepository.getUserSettingsOnce()?.examMode ?: "考研"
                _uiState.update { it.copy(examMode = examMode) }

                countdownRepository.getAllCountdowns().collect { countdowns ->
                    val hasExam = countdowns.any { it.isExamDate }
                    _uiState.update { it.copy(countdowns = countdowns, hasExamDate = hasExam) }
                }
            } catch (_: Exception) { }
        }
    }

    fun addCountdown(title: String, dateStr: String, isExam: Boolean) {
        viewModelScope.launch {
            try {
                val date = dateFormat.parse(dateStr)
                val targetDate = date?.time ?: return@launch

                val examMode = _uiState.value.examMode
                val shouldBeExam = isExam || !_uiState.value.hasExamDate

                val countdown = Countdown(
                    examMode = examMode,
                    title = title,
                    targetDate = targetDate,
                    isExamDate = shouldBeExam
                )
                countdownRepository.insertCountdown(countdown)
            } catch (_: Exception) { }
        }
    }

    fun deleteCountdown(countdown: Countdown) {
        viewModelScope.launch {
            try { countdownRepository.deleteCountdown(countdown) } catch (_: Exception) { }
        }
    }

    fun setAsExamDate(countdown: Countdown) {
        viewModelScope.launch {
            try {
                _uiState.value.countdowns.filter { it.isExamDate }.forEach {
                    countdownRepository.updateCountdown(it.copy(isExamDate = false))
                }
                countdownRepository.updateCountdown(countdown.copy(isExamDate = true))
            } catch (_: Exception) { }
        }
    }
}
