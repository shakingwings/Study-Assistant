package com.example.studyassistant.widget

import com.example.studyassistant.data.local.dao.CheckInDao
import com.example.studyassistant.data.local.dao.CountdownDao
import com.example.studyassistant.data.local.dao.PomodoroDao
import com.example.studyassistant.data.local.dao.TaskDao
import com.example.studyassistant.data.local.dao.UserSettingsDao
import kotlinx.coroutines.flow.first
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.concurrent.TimeUnit
import javax.inject.Inject
import javax.inject.Singleton

data class WidgetData(
    val daysUntilExam: Int = 0,
    val examTitle: String = "考试",
    val taskTotal: Int = 0,
    val taskCompleted: Int = 0,
    val pomodoroCount: Int = 0,
    val isCheckedIn: Boolean = false,
    val examMode: String = "考研"
)

@Singleton
class WidgetDataProvider @Inject constructor(
    private val countdownDao: CountdownDao,
    private val taskDao: TaskDao,
    private val checkInDao: CheckInDao,
    private val pomodoroDao: PomodoroDao,
    private val userSettingsDao: UserSettingsDao
) {
    suspend fun getData(): WidgetData {
        val settings = userSettingsDao.getUserSettingsOnce()
        val examMode = settings?.examMode ?: "考研"
        val today = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())

        // 倒计时 - 优先使用 CountdownDao 中的考试倒计时
        val examCountdown = try {
            countdownDao.getExamCountdown(examMode).first()
        } catch (_: Exception) { null }

        val daysUntil: Int
        val examTitle: String

        if (examCountdown != null) {
            val diff = examCountdown.targetDate - System.currentTimeMillis()
            daysUntil = TimeUnit.MILLISECONDS.toDays(diff).toInt().coerceAtLeast(0)
            examTitle = examCountdown.title
        } else {
            // 回退到 settings 中的 examDate
            val examDate = settings?.examDate ?: 0L
            daysUntil = if (examDate > 0) {
                val diff = examDate - System.currentTimeMillis()
                TimeUnit.MILLISECONDS.toDays(diff).toInt().coerceAtLeast(0)
            } else 0
            examTitle = "考试倒计时"
        }

        // 任务完成情况
        val taskTotal = try {
            taskDao.getTaskCountByDate(examMode, today).first()
        } catch (_: Exception) { 0 }

        val taskCompleted = try {
            taskDao.getCompletedTaskCountByDate(examMode, today).first()
        } catch (_: Exception) { 0 }

        // 番茄钟数
        val pomodoroCount = try {
            pomodoroDao.getCompletedCountByDate(examMode, today).first()
        } catch (_: Exception) { 0 }

        // 打卡状态
        val isCheckedIn = try {
            checkInDao.getCheckInByDate(examMode, today) != null
        } catch (_: Exception) { false }

        return WidgetData(
            daysUntilExam = daysUntil,
            examTitle = examTitle,
            taskTotal = taskTotal,
            taskCompleted = taskCompleted,
            pomodoroCount = pomodoroCount,
            isCheckedIn = isCheckedIn,
            examMode = examMode
        )
    }
}
