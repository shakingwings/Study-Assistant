package com.example.studyassistant.ui.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.studyassistant.data.local.entity.LearningGoal
import com.example.studyassistant.data.repository.GoalRepository
import com.example.studyassistant.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class GoalSettingUiState(
    val wordTarget: Int = 0,
    val morningTarget: Int = 0,
    val afternoonTarget: Int = 0,
    val eveningTarget: Int = 0,
    val pomodoroTarget: Int = 0,
    val taskTarget: Int = 0
)

@HiltViewModel
class GoalViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val goalRepository: GoalRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(GoalSettingUiState())
    val uiState: StateFlow<GoalSettingUiState> = _uiState.asStateFlow()

    private var currentGoal: LearningGoal? = null
    private var examMode: String = "考研"

    init {
        viewModelScope.launch {
            try {
                examMode = userRepository.getUserSettingsOnce()?.examMode ?: "考研"
                val goal = goalRepository.getOrCreateTodayGoal(examMode)
                currentGoal = goal
                _uiState.update {
                    it.copy(
                        wordTarget = goal.wordTarget,
                        morningTarget = goal.morningTarget,
                        afternoonTarget = goal.afternoonTarget,
                        eveningTarget = goal.eveningTarget,
                        pomodoroTarget = goal.pomodoroTarget,
                        taskTarget = goal.taskTarget
                    )
                }
            } catch (_: Exception) { }
        }
    }

    fun saveGoal() {
        viewModelScope.launch {
            try {
                val state = _uiState.value
                val goal = currentGoal?.copy(
                    wordTarget = state.wordTarget,
                    morningTarget = state.morningTarget,
                    afternoonTarget = state.afternoonTarget,
                    eveningTarget = state.eveningTarget,
                    pomodoroTarget = state.pomodoroTarget,
                    taskTarget = state.taskTarget
                ) ?: return@launch
                goalRepository.updateGoal(goal)
                currentGoal = goal
            } catch (_: Exception) { }
        }
    }

    fun updateWordTarget(value: Int) {
        _uiState.update { it.copy(wordTarget = value) }
    }

    fun updateMorningTarget(value: Int) {
        _uiState.update { it.copy(morningTarget = value) }
    }

    fun updateAfternoonTarget(value: Int) {
        _uiState.update { it.copy(afternoonTarget = value) }
    }

    fun updateEveningTarget(value: Int) {
        _uiState.update { it.copy(eveningTarget = value) }
    }

    fun updatePomodoroTarget(value: Int) {
        _uiState.update { it.copy(pomodoroTarget = value) }
    }

    fun updateTaskTarget(value: Int) {
        _uiState.update { it.copy(taskTarget = value) }
    }
}
