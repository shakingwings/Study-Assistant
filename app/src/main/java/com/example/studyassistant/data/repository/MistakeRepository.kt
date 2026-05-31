package com.example.studyassistant.data.repository

import com.example.studyassistant.data.local.dao.MistakeDao
import com.example.studyassistant.data.local.entity.MistakeQuestion
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MistakeRepository @Inject constructor(
    private val mistakeDao: MistakeDao
) {
    fun getAllMistakes(examMode: String): Flow<List<MistakeQuestion>> =
        mistakeDao.getAllMistakes(examMode)

    fun getMistakesBySubject(examMode: String, subject: String): Flow<List<MistakeQuestion>> =
        mistakeDao.getMistakesBySubject(examMode, subject)

    suspend fun insertMistake(mistake: MistakeQuestion): Long = mistakeDao.insertMistake(mistake)

    suspend fun updateMistake(mistake: MistakeQuestion) = mistakeDao.updateMistake(mistake)

    suspend fun deleteMistake(mistake: MistakeQuestion) = mistakeDao.deleteMistake(mistake)
}
