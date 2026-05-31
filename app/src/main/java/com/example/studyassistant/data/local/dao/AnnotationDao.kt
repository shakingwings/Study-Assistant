package com.example.studyassistant.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.studyassistant.data.local.entity.PdfAnnotation
import kotlinx.coroutines.flow.Flow

@Dao
interface AnnotationDao {
    @Query("SELECT * FROM pdf_annotations WHERE resourceUri = :resourceUri AND pageIndex = :pageIndex ORDER BY createdAt ASC")
    fun getAnnotations(resourceUri: String, pageIndex: Int): Flow<List<PdfAnnotation>>

    @Query("SELECT * FROM pdf_annotations WHERE resourceUri = :resourceUri ORDER BY pageIndex ASC, createdAt ASC")
    fun getAllAnnotations(resourceUri: String): Flow<List<PdfAnnotation>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(annotation: PdfAnnotation): Long

    @Delete
    suspend fun delete(annotation: PdfAnnotation)

    @Query("DELETE FROM pdf_annotations WHERE resourceUri = :resourceUri")
    suspend fun deleteByResource(resourceUri: String)

    @Query("DELETE FROM pdf_annotations WHERE resourceUri = :resourceUri AND pageIndex = :pageIndex")
    suspend fun deleteByPage(resourceUri: String, pageIndex: Int)
}
