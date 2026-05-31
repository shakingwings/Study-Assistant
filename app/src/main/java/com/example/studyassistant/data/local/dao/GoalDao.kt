package com.example.studyassistant.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.studyassistant.data.local.entity.LearningGoal
import kotlinx.coroutines.flow.Flow

@Dao
interface GoalDao {
    @Query("SELECT * FROM learning_goals WHERE examMode = :examMode AND date = :date LIMIT 1")
    fun getGoalByDate(examMode: String, date: String): Flow<LearningGoal?>

    @Query("SELECT * FROM learning_goals WHERE examMode = :examMode AND date = :date LIMIT 1")
    suspend fun getGoalByDateOnce(examMode: String, date: String): LearningGoal?

    @Query("SELECT * FROM learning_goals WHERE examMode = :examMode ORDER BY date DESC LIMIT :limit")
    fun getRecentGoals(examMode: String, limit: Int = 7): Flow<List<LearningGoal>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertGoal(goal: LearningGoal): Long

    @Update
    suspend fun updateGoal(goal: LearningGoal)

    @Query("UPDATE learning_goals SET wordCompleted = wordCompleted + :count WHERE examMode = :examMode AND date = :date")
    suspend fun incrementWordCompleted(examMode: String, date: String, count: Int = 1)

    @Query("UPDATE learning_goals SET morningCompleted = morningCompleted + :minutes WHERE examMode = :examMode AND date = :date")
    suspend fun incrementMorningMinutes(examMode: String, date: String, minutes: Int)

    @Query("UPDATE learning_goals SET afternoonCompleted = afternoonCompleted + :minutes WHERE examMode = :examMode AND date = :date")
    suspend fun incrementAfternoonMinutes(examMode: String, date: String, minutes: Int)

    @Query("UPDATE learning_goals SET eveningCompleted = eveningCompleted + :minutes WHERE examMode = :examMode AND date = :date")
    suspend fun incrementEveningMinutes(examMode: String, date: String, minutes: Int)

    @Query("UPDATE learning_goals SET pomodoroCompleted = pomodoroCompleted + 1 WHERE examMode = :examMode AND date = :date")
    suspend fun incrementPomodoroCompleted(examMode: String, date: String)

    @Query("UPDATE learning_goals SET taskCompleted = taskCompleted + 1 WHERE examMode = :examMode AND date = :date")
    suspend fun incrementTaskCompleted(examMode: String, date: String)
}
