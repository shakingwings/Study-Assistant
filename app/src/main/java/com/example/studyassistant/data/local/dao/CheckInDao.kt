package com.example.studyassistant.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.studyassistant.data.local.entity.CheckIn
import kotlinx.coroutines.flow.Flow

@Dao
interface CheckInDao {
    @Query("SELECT * FROM check_in_records WHERE examMode = :examMode AND date = :date LIMIT 1")
    suspend fun getCheckInByDate(examMode: String, date: String): CheckIn?

    @Query("SELECT * FROM check_in_records WHERE examMode = :examMode AND date = :date LIMIT 1")
    fun getCheckInByDateFlow(examMode: String, date: String): Flow<CheckIn?>

    @Query("SELECT * FROM check_in_records WHERE examMode = :examMode ORDER BY date DESC")
    fun getAllCheckIns(examMode: String): Flow<List<CheckIn>>

    @Query("SELECT * FROM check_in_records WHERE examMode = :examMode AND date BETWEEN :startDate AND :endDate ORDER BY date ASC")
    fun getCheckInsByDateRange(examMode: String, startDate: String, endDate: String): Flow<List<CheckIn>>

    @Query("SELECT COUNT(*) FROM check_in_records WHERE examMode = :examMode")
    fun getTotalCheckInDays(examMode: String): Flow<Int>

    @Query("SELECT MAX(consecutiveDays) FROM check_in_records WHERE examMode = :examMode")
    fun getMaxConsecutiveDays(examMode: String): Flow<Int>

    @Query("SELECT consecutiveDays FROM check_in_records WHERE examMode = :examMode ORDER BY date DESC LIMIT 1")
    fun getCurrentConsecutiveDays(examMode: String): Flow<Int?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCheckIn(checkIn: CheckIn)

    @Query("UPDATE check_in_records SET isSupplement = 1 WHERE id = :id")
    suspend fun markAsSupplement(id: Long)
}
