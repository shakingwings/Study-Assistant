package com.example.studyassistant.data.repository

import com.example.studyassistant.data.local.dao.WordDao
import com.example.studyassistant.data.local.entity.Word
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class WordRepository @Inject constructor(
    private val wordDao: WordDao
) {
    fun getWordsByExamMode(examMode: String): Flow<List<Word>> =
        wordDao.getWordsByExamMode(examMode)

    fun getWordsByMasteryLevel(examMode: String, level: Int): Flow<List<Word>> =
        wordDao.getWordsByMasteryLevel(examMode, level)

    fun getWordsForReview(examMode: String, time: Long): Flow<List<Word>> =
        wordDao.getWordsForReview(examMode, time)

    suspend fun getRandomNewWords(examMode: String, limit: Int): List<Word> =
        wordDao.getRandomNewWords(examMode, limit)

    suspend fun getWordById(id: Long): Word? = wordDao.getWordById(id)

    fun getWordCount(examMode: String): Flow<Int> = wordDao.getWordCount(examMode)

    fun getMasteredWordCount(examMode: String): Flow<Int> = wordDao.getMasteredWordCount(examMode)

    fun getTodayLearnedCount(examMode: String, todayStart: Long): Flow<Int> =
        wordDao.getTodayLearnedCount(examMode, todayStart)

    suspend fun insertWord(word: Word): Long = wordDao.insertWord(word)

    suspend fun insertWords(words: List<Word>) = wordDao.insertWords(words)

    suspend fun updateWord(word: Word) = wordDao.updateWord(word)

    suspend fun deleteWord(word: Word) = wordDao.deleteWord(word)

    suspend fun updateWordMastery(wordId: Long, masteryLevel: Int) {
        val word = wordDao.getWordById(wordId)
        word?.let {
            wordDao.updateWord(it.copy(
                masteryLevel = masteryLevel,
                learnCount = it.learnCount + 1,
                lastLearnTime = System.currentTimeMillis()
            ))
        }
    }
}
