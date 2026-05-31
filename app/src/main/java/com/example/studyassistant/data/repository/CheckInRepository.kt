package com.example.studyassistant.data.repository

import com.example.studyassistant.data.local.dao.CheckInDao
import com.example.studyassistant.data.local.entity.CheckIn
import kotlinx.coroutines.flow.Flow
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CheckInRepository @Inject constructor(
    private val checkInDao: CheckInDao
) {
    private val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

    fun getTodayCheckIn(examMode: String): Flow<CheckIn?> {
        val today = dateFormat.format(Calendar.getInstance().time)
        return checkInDao.getCheckInByDateFlow(examMode, today)
    }

    fun getAllCheckIns(examMode: String): Flow<List<CheckIn>> =
        checkInDao.getAllCheckIns(examMode)

    fun getCheckInsByDateRange(examMode: String, startDate: String, endDate: String): Flow<List<CheckIn>> =
        checkInDao.getCheckInsByDateRange(examMode, startDate, endDate)

    fun getTotalCheckInDays(examMode: String): Flow<Int> =
        checkInDao.getTotalCheckInDays(examMode)

    fun getMaxConsecutiveDays(examMode: String): Flow<Int> =
        checkInDao.getMaxConsecutiveDays(examMode)

    fun getCurrentConsecutiveDays(examMode: String): Flow<Int?> =
        checkInDao.getCurrentConsecutiveDays(examMode)

    suspend fun checkIn(examMode: String): Boolean {
        val today = dateFormat.format(Calendar.getInstance().time)
        val existing = checkInDao.getCheckInByDate(examMode, today)

        if (existing != null) {
            return false // 已经打卡
        }

        // 计算连续天数
        val yesterday = Calendar.getInstance().apply {
            add(Calendar.DAY_OF_MONTH, -1)
        }.let { dateFormat.format(it.time) }

        val yesterdayCheckIn = checkInDao.getCheckInByDate(examMode, yesterday)
        val consecutiveDays = if (yesterdayCheckIn != null) {
            yesterdayCheckIn.consecutiveDays + 1
        } else {
            1
        }

        checkInDao.insertCheckIn(
            CheckIn(
                examMode = examMode,
                date = today,
                consecutiveDays = consecutiveDays
            )
        )
        return true
    }

    suspend fun supplementCheckIn(examMode: String, date: String): Boolean {
        val existing = checkInDao.getCheckInByDate(examMode, date)
        if (existing != null) {
            return false // 该日期已打卡
        }

        checkInDao.insertCheckIn(
            CheckIn(
                examMode = examMode,
                date = date,
                isSupplement = true
            )
        )
        return true
    }

    suspend fun isTodayCheckedIn(examMode: String): Boolean {
        val today = dateFormat.format(Calendar.getInstance().time)
        return checkInDao.getCheckInByDate(examMode, today) != null
    }
}
