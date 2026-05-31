package com.example.studyassistant.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.studyassistant.data.local.entity.Task
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {
    @Query("SELECT * FROM tasks WHERE examMode = :examMode AND date = :date ORDER BY priority DESC, createdAt ASC")
    fun getTasksByDate(examMode: String, date: String): Flow<List<Task>>

    @Query("SELECT * FROM tasks WHERE examMode = :examMode ORDER BY date DESC, priority DESC")
    fun getAllTasks(examMode: String): Flow<List<Task>>

    @Query("SELECT * FROM tasks WHERE id = :id")
    suspend fun getTaskById(id: Long): Task?

    @Query("SELECT COUNT(*) FROM tasks WHERE examMode = :examMode AND date = :date")
    fun getTaskCountByDate(examMode: String, date: String): Flow<Int>

    @Query("SELECT COUNT(*) FROM tasks WHERE examMode = :examMode AND date = :date AND isCompleted = 1")
    fun getCompletedTaskCountByDate(examMode: String, date: String): Flow<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(task: Task): Long

    @Update
    suspend fun updateTask(task: Task)

    @Delete
    suspend fun deleteTask(task: Task)

    @Query("DELETE FROM tasks WHERE examMode = :examMode AND date = :date")
    suspend fun deleteTasksByDate(examMode: String, date: String)
}
