package com.example.studyassistant.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.studyassistant.data.local.entity.MistakeQuestion
import kotlinx.coroutines.flow.Flow

@Dao
interface MistakeDao {
    @Query("SELECT * FROM mistake_questions WHERE examMode = :examMode ORDER BY createdAt DESC")
    fun getAllMistakes(examMode: String): Flow<List<MistakeQuestion>>

    @Query("SELECT * FROM mistake_questions WHERE examMode = :examMode AND subject = :subject ORDER BY createdAt DESC")
    fun getMistakesBySubject(examMode: String, subject: String): Flow<List<MistakeQuestion>>

    @Query("SELECT * FROM mistake_questions WHERE examMode = :examMode AND nextReviewTime <= :time ORDER BY nextReviewTime ASC")
    fun getMistakesForReview(examMode: String, time: Long): Flow<List<MistakeQuestion>>

    @Query("SELECT * FROM mistake_questions WHERE id = :id")
    suspend fun getMistakeById(id: Long): MistakeQuestion?

    @Query("SELECT DISTINCT subject FROM mistake_questions WHERE examMode = :examMode")
    fun getSubjects(examMode: String): Flow<List<String>>

    @Query("SELECT COUNT(*) FROM mistake_questions WHERE examMode = :examMode")
    fun getMistakeCount(examMode: String): Flow<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMistake(mistake: MistakeQuestion): Long

    @Update
    suspend fun updateMistake(mistake: MistakeQuestion)

    @Delete
    suspend fun deleteMistake(mistake: MistakeQuestion)
}
