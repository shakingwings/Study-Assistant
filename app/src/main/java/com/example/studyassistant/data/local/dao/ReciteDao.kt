package com.example.studyassistant.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.studyassistant.data.local.entity.ReciteContent
import kotlinx.coroutines.flow.Flow

@Dao
interface ReciteDao {
    @Query("SELECT * FROM recite_contents WHERE examMode = :examMode ORDER BY createdAt DESC")
    fun getAllContents(examMode: String): Flow<List<ReciteContent>>

    @Query("SELECT * FROM recite_contents WHERE examMode = :examMode AND category = :category ORDER BY createdAt DESC")
    fun getContentsByCategory(examMode: String, category: String): Flow<List<ReciteContent>>

    @Query("SELECT * FROM recite_contents WHERE examMode = :examMode AND nextReviewTime <= :time ORDER BY nextReviewTime ASC")
    fun getContentsForReview(examMode: String, time: Long): Flow<List<ReciteContent>>

    @Query("SELECT * FROM recite_contents WHERE id = :id")
    suspend fun getContentById(id: Long): ReciteContent?

    @Query("SELECT DISTINCT category FROM recite_contents WHERE examMode = :examMode")
    fun getCategories(examMode: String): Flow<List<String>>

    @Query("SELECT COUNT(*) FROM recite_contents WHERE examMode = :examMode")
    fun getContentCount(examMode: String): Flow<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertContent(content: ReciteContent): Long

    @Update
    suspend fun updateContent(content: ReciteContent)

    @Delete
    suspend fun deleteContent(content: ReciteContent)
}
