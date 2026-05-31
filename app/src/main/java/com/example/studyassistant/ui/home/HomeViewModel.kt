package com.example.studyassistant.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.studyassistant.data.local.entity.*
import com.example.studyassistant.data.repository.*
import com.example.studyassistant.widget.WidgetRefresher
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*
import javax.inject.Inject

data class HomeUiState(
    val examMode: String = "考研",
    val customExamName: String? = null,
    val examDate: Long = 0,
    val daysRemaining: Int = 0,
    val isCheckedIn: Boolean = false,
    val consecutiveDays: Int = 0,
    val totalCheckInDays: Int = 0,
    val pomodoroCount: Int = 0,
    val todayStudyMinutes: Int = 0,
    val todayWordCount: Int = 0,
    val taskCompletionRate: Float = 0f,
    val todayGoal: LearningGoal? = null,
    val recentCheckIns: List<CheckIn> = emptyList()
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val checkInRepository: CheckInRepository,
    private val pomodoroRepository: PomodoroRepository,
    private val wordRepository: WordRepository,
    private val taskRepository: TaskRepository,
    private val goalRepository: GoalRepository,
    private val countdownRepository: CountdownRepository,
    private val widgetRefresher: WidgetRefresher
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    private val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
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
                        state.copy(
                            examMode = examMode,
                            customExamName = settings?.customExamName,
                            examDate = settings?.examDate ?: 0
                        )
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
            // 计算倒计时天数 - 加载所有倒数日，优先显示考试日期
            launch {
                try {
                    countdownRepository.getAllCountdowns().collect { countdowns ->
                        val targetCountdown = countdowns.find { it.isExamDate }
                            ?: countdowns.minByOrNull { it.targetDate }

                        if (targetCountdown != null) {
                            val daysRemaining = calculateDaysRemaining(targetCountdown.targetDate)
                            _uiState.update { state -> state.copy(daysRemaining = daysRemaining) }
                        } else {
                            _uiState.update { state -> state.copy(daysRemaining = 0) }
                        }
                    }
                } catch (_: Exception) { }
            }

            // 检查今日打卡状态
            launch {
                try {
                    checkInRepository.getTodayCheckIn(examMode).collect { checkIn ->
                        _uiState.update { state ->
                            state.copy(
                                isCheckedIn = checkIn != null,
                                consecutiveDays = checkIn?.consecutiveDays ?: 0
                            )
                        }
                    }
                } catch (_: Exception) { }
            }

            // 累计打卡天数
            launch {
                try {
                    checkInRepository.getTotalCheckInDays(examMode).collect { days ->
                        _uiState.update { state -> state.copy(totalCheckInDays = days) }
                    }
                } catch (_: Exception) { }
            }

            // 今日番茄钟数量
            launch {
                try {
                    pomodoroRepository.getTodayCompletedCount(examMode).collect { count ->
                        _uiState.update { state -> state.copy(pomodoroCount = count) }
                    }
                } catch (_: Exception) { }
            }

            // 今日学习时长
            launch {
                try {
                    pomodoroRepository.getTodayTotalDuration(examMode).collect { minutes ->
                        _uiState.update { state -> state.copy(todayStudyMinutes = minutes ?: 0) }
                    }
                } catch (_: Exception) { }
            }

            // 今日背词数量
            launch {
                try {
                    val todayStart = Calendar.getInstance().apply {
                        set(Calendar.HOUR_OF_DAY, 0)
                        set(Calendar.MINUTE, 0)
                        set(Calendar.SECOND, 0)
                    }.timeInMillis
                    wordRepository.getTodayLearnedCount(examMode, todayStart).collect { count ->
                        _uiState.update { state -> state.copy(todayWordCount = count) }
                    }
                } catch (_: Exception) { }
            }

            // 今日任务完成率
            launch {
                try {
                    val today = dateFormat.format(Date())
                    combine(
                        taskRepository.getTaskCountByDate(examMode, today),
                        taskRepository.getCompletedTaskCountByDate(examMode, today)
                    ) { total, completed ->
                        if (total > 0) completed.toFloat() / total else 0f
                    }.collect { rate ->
                        _uiState.update { state -> state.copy(taskCompletionRate = rate) }
                    }
                } catch (_: Exception) { }
            }

            // 今日学习目标
            launch {
                try {
                    goalRepository.getTodayGoal(examMode).collect { goal ->
                        _uiState.update { state -> state.copy(todayGoal = goal) }
                    }
                } catch (_: Exception) { }
            }
        }
    }

    fun checkIn() {
        viewModelScope.launch {
            try {
                checkInRepository.checkIn(_uiState.value.examMode)
                widgetRefresher.refresh()
            } catch (_: Exception) { }
        }
    }

    fun switchExamMode(mode: String) {
        viewModelScope.launch {
            userRepository.updateExamMode(mode)
            if (mode != "自定义") {
                userRepository.updateCustomExamName(null)
            }
            _uiState.update { state -> state.copy(examMode = mode, customExamName = if (mode != "自定义") null else state.customExamName) }
            loadModeData(mode)
        }
    }

    fun setCustomExamName(name: String) {
        viewModelScope.launch {
            userRepository.updateCustomExamName(name)
            _uiState.update { state -> state.copy(customExamName = name) }
        }
    }

    fun getDisplayExamMode(): String {
        val state = _uiState.value
        return if (state.examMode == "自定义" && !state.customExamName.isNullOrBlank()) {
            state.customExamName
        } else {
            state.examMode
        }
    }

    private fun calculateDaysRemaining(targetDate: Long): Int {
        val today = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }.timeInMillis

        return ((targetDate - today) / (24 * 60 * 60 * 1000)).toInt()
    }
}
