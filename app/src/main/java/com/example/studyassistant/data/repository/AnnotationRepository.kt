package com.example.studyassistant.data.repository

import com.example.studyassistant.data.local.dao.AnnotationDao
import com.example.studyassistant.data.local.entity.PdfAnnotation
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AnnotationRepository @Inject constructor(
    private val annotationDao: AnnotationDao
) {
    fun getAnnotations(resourceUri: String, pageIndex: Int): Flow<List<PdfAnnotation>> {
        return annotationDao.getAnnotations(resourceUri, pageIndex)
    }

    fun getAllAnnotations(resourceUri: String): Flow<List<PdfAnnotation>> {
        return annotationDao.getAllAnnotations(resourceUri)
    }

    suspend fun insert(annotation: PdfAnnotation): Long {
        return annotationDao.insert(annotation)
    }

    suspend fun delete(annotation: PdfAnnotation) {
        annotationDao.delete(annotation)
    }

    suspend fun deleteByPage(resourceUri: String, pageIndex: Int) {
        annotationDao.deleteByPage(resourceUri, pageIndex)
    }

    suspend fun deleteByResource(resourceUri: String) {
        annotationDao.deleteByResource(resourceUri)
    }
}
