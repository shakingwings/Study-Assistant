package com.example.studyassistant.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.studyassistant.data.local.entity.PomodoroRecord
import kotlinx.coroutines.flow.Flow

@Dao
interface PomodoroDao {
    @Query("SELECT * FROM pomodoro_records WHERE examMode = :examMode AND date = :date ORDER BY startTime DESC")
    fun getRecordsByDate(examMode: String, date: String): Flow<List<PomodoroRecord>>

    @Query("SELECT COUNT(*) FROM pomodoro_records WHERE examMode = :examMode AND date = :date AND isCompleted = 1")
    fun getCompletedCountByDate(examMode: String, date: String): Flow<Int>

    @Query("SELECT COUNT(*) FROM pomodoro_records WHERE examMode = :examMode AND isCompleted = 1")
    fun getTotalCompletedCount(examMode: String): Flow<Int>

    @Query("SELECT SUM(duration) FROM pomodoro_records WHERE examMode = :examMode AND date = :date AND isCompleted = 1")
    fun getTotalDurationByDate(examMode: String, date: String): Flow<Int?>

    @Query("SELECT SUM(duration) FROM pomodoro_records WHERE examMode = :examMode AND isCompleted = 1")
    fun getTotalDuration(examMode: String): Flow<Int?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRecord(record: PomodoroRecord): Long

    @Query("UPDATE pomodoro_records SET isCompleted = 1 WHERE id = :id")
    suspend fun markAsCompleted(id: Long)
}
