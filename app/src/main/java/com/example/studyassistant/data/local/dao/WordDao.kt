package com.example.studyassistant.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.studyassistant.data.local.entity.Word
import kotlinx.coroutines.flow.Flow

@Dao
interface WordDao {
    @Query("SELECT * FROM words WHERE examMode = :examMode ORDER BY createdAt DESC")
    fun getWordsByExamMode(examMode: String): Flow<List<Word>>

    @Query("SELECT * FROM words WHERE examMode = :examMode AND masteryLevel = :level ORDER BY nextReviewTime ASC")
    fun getWordsByMasteryLevel(examMode: String, level: Int): Flow<List<Word>>

    @Query("SELECT * FROM words WHERE examMode = :examMode AND nextReviewTime <= :time ORDER BY nextReviewTime ASC")
    fun getWordsForReview(examMode: String, time: Long): Flow<List<Word>>

    @Query("SELECT * FROM words WHERE examMode = :examMode AND masteryLevel = 0 ORDER BY RANDOM() LIMIT :limit")
    suspend fun getRandomNewWords(examMode: String, limit: Int): List<Word>

    @Query("SELECT * FROM words WHERE id = :id")
    suspend fun getWordById(id: Long): Word?

    @Query("SELECT COUNT(*) FROM words WHERE examMode = :examMode")
    fun getWordCount(examMode: String): Flow<Int>

    @Query("SELECT COUNT(*) FROM words WHERE examMode = :examMode AND masteryLevel = 2")
    fun getMasteredWordCount(examMode: String): Flow<Int>

    @Query("SELECT COUNT(*) FROM words WHERE examMode = :examMode AND lastLearnTime > :todayStart")
    fun getTodayLearnedCount(examMode: String, todayStart: Long): Flow<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWord(word: Word): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWords(words: List<Word>)

    @Update
    suspend fun updateWord(word: Word)

    @Delete
    suspend fun deleteWord(word: Word)

    @Query("DELETE FROM words WHERE examMode = :examMode")
    suspend fun deleteAllWordsByExamMode(examMode: String)
}
