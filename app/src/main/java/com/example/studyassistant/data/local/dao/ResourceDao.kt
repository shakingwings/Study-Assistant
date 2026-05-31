package com.example.studyassistant.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.studyassistant.data.local.entity.ResourceCategory
import com.example.studyassistant.data.local.entity.StudyResource
import kotlinx.coroutines.flow.Flow

@Dao
interface ResourceDao {
    // 资源操作
    @Query("SELECT * FROM study_resources WHERE examMode = :examMode ORDER BY isPinned DESC, createdAt DESC")
    fun getAllResources(examMode: String): Flow<List<StudyResource>>

    @Query("SELECT * FROM study_resources WHERE examMode = :examMode AND categoryId = :categoryId ORDER BY isPinned DESC, createdAt DESC")
    fun getResourcesByCategory(examMode: String, categoryId: Long): Flow<List<StudyResource>>

    @Query("SELECT * FROM study_resources WHERE examMode = :examMode AND isFavorite = 1 ORDER BY createdAt DESC")
    fun getFavoriteResources(examMode: String): Flow<List<StudyResource>>

    @Query("SELECT * FROM study_resources WHERE examMode = :examMode AND fileName LIKE '%' || :keyword || '%' ORDER BY createdAt DESC")
    fun searchResources(examMode: String, keyword: String): Flow<List<StudyResource>>

    @Query("SELECT * FROM study_resources WHERE id = :id")
    suspend fun getResourceById(id: Long): StudyResource?

    @Insert
    suspend fun insertResource(resource: StudyResource): Long

    @Update
    suspend fun updateResource(resource: StudyResource)

    @Delete
    suspend fun deleteResource(resource: StudyResource)

    // 按父文件夹查询（资料管理主查询）
    @Query("SELECT * FROM study_resources WHERE examMode = :examMode AND parentFolderId IS NULL ORDER BY sortOrder ASC, createdAt ASC")
    fun getRootResources(examMode: String): Flow<List<StudyResource>>

    @Query("SELECT * FROM study_resources WHERE examMode = :examMode AND parentFolderId = :parentFolderId ORDER BY sortOrder ASC, createdAt ASC")
    fun getResourcesByParentId(examMode: String, parentFolderId: Long): Flow<List<StudyResource>>

    // 一次性查询（用于操作后立即刷新）
    @Query("SELECT * FROM study_resources WHERE examMode = :examMode AND parentFolderId IS NULL ORDER BY sortOrder ASC, createdAt ASC")
    suspend fun getRootResourcesOnce(examMode: String): List<StudyResource>

    @Query("SELECT * FROM study_resources WHERE examMode = :examMode AND parentFolderId = :parentFolderId ORDER BY sortOrder ASC, createdAt ASC")
    suspend fun getResourcesByParentIdOnce(examMode: String, parentFolderId: Long): List<StudyResource>

    // 获取最大排序号
    @Query("SELECT COALESCE(MAX(sortOrder), -1) FROM study_resources WHERE examMode = :examMode AND parentFolderId IS NULL")
    suspend fun getRootMaxSortOrder(examMode: String): Int

    @Query("SELECT COALESCE(MAX(sortOrder), -1) FROM study_resources WHERE examMode = :examMode AND parentFolderId = :parentFolderId")
    suspend fun getMaxSortOrder(examMode: String, parentFolderId: Long): Int

    // 更新排序
    @Query("UPDATE study_resources SET sortOrder = :sortOrder WHERE id = :id")
    suspend fun updateSortOrder(id: Long, sortOrder: Int)

    // 删除文件夹下的所有子项
    @Query("DELETE FROM study_resources WHERE parentFolderId = :folderId")
    suspend fun deleteChildrenOf(folderId: Long)

    // 分类操作
    @Query("SELECT * FROM resource_categories WHERE examMode = :examMode ORDER BY sortOrder ASC, createdAt ASC")
    fun getAllCategories(examMode: String): Flow<List<ResourceCategory>>

    @Query("SELECT * FROM resource_categories WHERE id = :id")
    suspend fun getCategoryById(id: Long): ResourceCategory?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCategory(category: ResourceCategory): Long

    @Update
    suspend fun updateCategory(category: ResourceCategory)

    @Delete
    suspend fun deleteCategory(category: ResourceCategory)

    @Query("SELECT COUNT(*) FROM study_resources WHERE examMode = :examMode AND categoryId = :categoryId")
    fun getResourceCountByCategory(examMode: String, categoryId: Long): Flow<Int>
}
