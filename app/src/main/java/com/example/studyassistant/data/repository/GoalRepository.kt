package com.example.studyassistant.data.repository

import com.example.studyassistant.data.local.dao.GoalDao
import com.example.studyassistant.data.local.entity.LearningGoal
import kotlinx.coroutines.flow.Flow
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GoalRepository @Inject constructor(
    private val goalDao: GoalDao
) {
    private val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

    fun getTodayGoal(examMode: String): Flow<LearningGoal?> {
        val today = dateFormat.format(Calendar.getInstance().time)
        return goalDao.getGoalByDate(examMode, today)
    }

    fun getRecentGoals(examMode: String, limit: Int = 7): Flow<List<LearningGoal>> =
        goalDao.getRecentGoals(examMode, limit)

    suspend fun getOrCreateTodayGoal(examMode: String): LearningGoal {
        val today = dateFormat.format(Calendar.getInstance().time)
        return goalDao.getGoalByDateOnce(examMode, today) ?: run {
            val goal = LearningGoal(examMode = examMode, date = today)
            goalDao.insertGoal(goal)
            goal
        }
    }

    suspend fun updateGoal(goal: LearningGoal) = goalDao.updateGoal(goal)

    suspend fun incrementWordCompleted(examMode: String) {
        val today = dateFormat.format(Calendar.getInstance().time)
        goalDao.incrementWordCompleted(examMode, today)
    }

    suspend fun incrementStudyMinutes(examMode: String, period: String, minutes: Int) {
        val today = dateFormat.format(Calendar.getInstance().time)
        when (period) {
            "morning" -> goalDao.incrementMorningMinutes(examMode, today, minutes)
            "afternoon" -> goalDao.incrementAfternoonMinutes(examMode, today, minutes)
            "evening" -> goalDao.incrementEveningMinutes(examMode, today, minutes)
        }
    }

    suspend fun incrementPomodoroCompleted(examMode: String) {
        val today = dateFormat.format(Calendar.getInstance().time)
        goalDao.incrementPomodoroCompleted(examMode, today)
    }

    suspend fun incrementTaskCompleted(examMode: String) {
        val today = dateFormat.format(Calendar.getInstance().time)
        goalDao.incrementTaskCompleted(examMode, today)
    }
}
