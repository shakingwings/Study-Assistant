package com.example.studyassistant.ui.pomodoro

import android.content.Context
import android.os.CountDownTimer
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.studyassistant.data.repository.GoalRepository
import com.example.studyassistant.data.repository.PomodoroRepository
import com.example.studyassistant.data.repository.UserRepository
import com.example.studyassistant.service.PomodoroService
import com.example.studyassistant.service.WhiteNoisePlayer
import com.example.studyassistant.service.WhiteNoiseType
import com.example.studyassistant.widget.WidgetRefresher
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

enum class PomodoroState {
    IDLE, FOCUS, SHORT_BREAK, LONG_BREAK, PAUSED
}

data class PomodoroUiState(
    val state: PomodoroState = PomodoroState.IDLE,
    val timeRemaining: Long = 0,
    val totalTime: Long = 0,
    val focusDuration: Int = 25,
    val shortBreakDuration: Int = 5,
    val longBreakDuration: Int = 15,
    val cycles: Int = 4,
    val currentCycle: Int = 0,
    val completedCount: Int = 0,
    val whiteNoiseEnabled: Boolean = false,
    val selectedWhiteNoise: WhiteNoiseType = WhiteNoiseType.RAIN
)

@HiltViewModel
class PomodoroViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
    private val userRepository: UserRepository,
    private val pomodoroRepository: PomodoroRepository,
    private val goalRepository: GoalRepository,
    private val whiteNoisePlayer: WhiteNoisePlayer,
    private val widgetRefresher: WidgetRefresher
) : ViewModel() {

    private val _uiState = MutableStateFlow(PomodoroUiState())
    val uiState: StateFlow<PomodoroUiState> = _uiState.asStateFlow()

    private var timer: CountDownTimer? = null
    private var currentRecordId: Long = 0

    init {
        loadSettings()
    }

    private fun loadSettings() {
        viewModelScope.launch {
            try {
                userRepository.getUserSettings().collect { settings ->
                    settings?.let {
                        _uiState.update { state ->
                            state.copy(
                                focusDuration = it.pomodoroFocusDuration,
                                shortBreakDuration = it.pomodoroBreakDuration,
                                longBreakDuration = it.pomodoroLongBreakDuration,
                                cycles = it.pomodoroCycles
                            )
                        }
                    }
                }
            } catch (_: Exception) { }
        }

        viewModelScope.launch {
            try {
                val examMode = userRepository.getUserSettingsOnce()?.examMode ?: "考研"
                pomodoroRepository.getTodayCompletedCount(examMode).collect { count ->
                    _uiState.update { state -> state.copy(completedCount = count) }
                }
            } catch (_: Exception) { }
        }
    }

    fun startFocus() {
        val duration = _uiState.value.focusDuration * 60 * 1000L
        _uiState.update { state ->
            state.copy(
                state = PomodoroState.FOCUS,
                timeRemaining = duration,
                totalTime = duration
            )
        }
        startTimer()
        try {
            PomodoroService.startService(context, _uiState.value.focusDuration)
        } catch (_: Exception) { }

        viewModelScope.launch {
            try {
                val examMode = userRepository.getUserSettingsOnce()?.examMode ?: "考研"
                currentRecordId = pomodoroRepository.startPomodoro(examMode, _uiState.value.focusDuration)
            } catch (_: Exception) { }
        }
    }

    fun startShortBreak() {
        val duration = _uiState.value.shortBreakDuration * 60 * 1000L
        _uiState.update { state ->
            state.copy(
                state = PomodoroState.SHORT_BREAK,
                timeRemaining = duration,
                totalTime = duration
            )
        }
        startTimer()
    }

    fun startLongBreak() {
        val duration = _uiState.value.longBreakDuration * 60 * 1000L
        _uiState.update { state ->
            state.copy(
                state = PomodoroState.LONG_BREAK,
                timeRemaining = duration,
                totalTime = duration
            )
        }
        startTimer()
    }

    fun pause() {
        timer?.cancel()
        _uiState.update { state -> state.copy(state = PomodoroState.PAUSED) }
        try { PomodoroService.pauseService(context) } catch (_: Exception) { }
    }

    fun resume() {
        _uiState.update { state ->
            state.copy(
                state = if (state.currentCycle % 2 == 0) PomodoroState.FOCUS else PomodoroState.SHORT_BREAK
            )
        }
        startTimer()
        try { PomodoroService.resumeService(context) } catch (_: Exception) { }
    }

    fun stop() {
        timer?.cancel()
        try { whiteNoisePlayer.stop() } catch (_: Exception) { }
        try { PomodoroService.stopService(context) } catch (_: Exception) { }
        _uiState.update { state ->
            state.copy(
                state = PomodoroState.IDLE,
                timeRemaining = 0,
                currentCycle = 0,
                whiteNoiseEnabled = false
            )
        }
    }

    private fun startTimer() {
        timer?.cancel()
        timer = object : CountDownTimer(_uiState.value.timeRemaining, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                _uiState.update { state -> state.copy(timeRemaining = millisUntilFinished) }
            }

            override fun onFinish() {
                onTimerFinish()
            }
        }.start()
    }

    private fun onTimerFinish() {
        val currentState = _uiState.value.state

        when (currentState) {
            PomodoroState.FOCUS -> {
                try { PomodoroService.stopService(context) } catch (_: Exception) { }

                viewModelScope.launch {
                    try {
                        pomodoroRepository.completePomodoro(currentRecordId)
                        val examMode = userRepository.getUserSettingsOnce()?.examMode ?: "考研"
                        goalRepository.incrementPomodoroCompleted(examMode)
                        widgetRefresher.refresh()
                    } catch (_: Exception) { }
                }

                val newCycle = _uiState.value.currentCycle + 1
                _uiState.update { state -> state.copy(currentCycle = newCycle) }

                if (newCycle % _uiState.value.cycles == 0) {
                    startLongBreak()
                } else {
                    startShortBreak()
                }
            }
            PomodoroState.SHORT_BREAK, PomodoroState.LONG_BREAK -> {
                startFocus()
            }
            else -> {}
        }
    }

    fun updateSettings(focusDuration: Int, breakDuration: Int, cycles: Int) {
        _uiState.update { state ->
            state.copy(
                focusDuration = focusDuration,
                shortBreakDuration = breakDuration,
                cycles = cycles
            )
        }
        viewModelScope.launch {
            try {
                userRepository.updatePomodoroSettings(
                    focus = focusDuration,
                    brk = breakDuration,
                    longBreak = _uiState.value.longBreakDuration,
                    cycles = cycles
                )
            } catch (_: Exception) { }
        }
    }

    fun toggleWhiteNoise() {
        val currentlyEnabled = _uiState.value.whiteNoiseEnabled
        if (currentlyEnabled) {
            try { whiteNoisePlayer.pause() } catch (_: Exception) { }
            _uiState.update { it.copy(whiteNoiseEnabled = false) }
        } else {
            val type = _uiState.value.selectedWhiteNoise
            try { whiteNoisePlayer.play(type) } catch (_: Exception) { }
            _uiState.update { it.copy(whiteNoiseEnabled = true) }
        }
    }

    fun selectWhiteNoise(type: WhiteNoiseType) {
        _uiState.update { it.copy(selectedWhiteNoise = type) }
        if (_uiState.value.whiteNoiseEnabled) {
            try { whiteNoisePlayer.play(type) } catch (_: Exception) { }
        }
    }

    override fun onCleared() {
        super.onCleared()
        timer?.cancel()
        whiteNoisePlayer.stop()
    }
}
