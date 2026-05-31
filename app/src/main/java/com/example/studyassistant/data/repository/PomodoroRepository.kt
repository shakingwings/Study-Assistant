package com.example.studyassistant.data.repository

import com.example.studyassistant.data.local.dao.PomodoroDao
import com.example.studyassistant.data.local.entity.PomodoroRecord
import kotlinx.coroutines.flow.Flow
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PomodoroRepository @Inject constructor(
    private val pomodoroDao: PomodoroDao
) {
    private val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

    fun getTodayRecords(examMode: String): Flow<List<PomodoroRecord>> {
        val today = dateFormat.format(Calendar.getInstance().time)
        return pomodoroDao.getRecordsByDate(examMode, today)
    }

    fun getTodayCompletedCount(examMode: String): Flow<Int> {
        val today = dateFormat.format(Calendar.getInstance().time)
        return pomodoroDao.getCompletedCountByDate(examMode, today)
    }

    fun getTotalCompletedCount(examMode: String): Flow<Int> =
        pomodoroDao.getTotalCompletedCount(examMode)

    fun getTodayTotalDuration(examMode: String): Flow<Int?> {
        val today = dateFormat.format(Calendar.getInstance().time)
        return pomodoroDao.getTotalDurationByDate(examMode, today)
    }

    fun getTotalDuration(examMode: String): Flow<Int?> =
        pomodoroDao.getTotalDuration(examMode)

    suspend fun startPomodoro(examMode: String, duration: Int): Long {
        val today = dateFormat.format(Calendar.getInstance().time)
        return pomodoroDao.insertRecord(
            PomodoroRecord(
                examMode = examMode,
                date = today,
                startTime = System.currentTimeMillis(),
                duration = duration
            )
        )
    }

    suspend fun completePomodoro(recordId: Long) {
        pomodoroDao.markAsCompleted(recordId)
    }
}
