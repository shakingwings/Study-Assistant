package com.example.studyassistant.data.repository

import com.example.studyassistant.data.local.dao.ReciteDao
import com.example.studyassistant.data.local.entity.ReciteContent
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ReciteRepository @Inject constructor(
    private val reciteDao: ReciteDao
) {
    fun getAllContents(examMode: String): Flow<List<ReciteContent>> =
        reciteDao.getAllContents(examMode)

    fun getContentsByCategory(examMode: String, category: String): Flow<List<ReciteContent>> =
        reciteDao.getContentsByCategory(examMode, category)

    suspend fun insertContent(content: ReciteContent): Long = reciteDao.insertContent(content)

    suspend fun updateContent(content: ReciteContent) = reciteDao.updateContent(content)

    suspend fun deleteContent(content: ReciteContent) = reciteDao.deleteContent(content)
}
