package com.example.studyassistant.data.repository

import android.content.Context
import android.net.Uri
import com.example.studyassistant.data.local.dao.ResourceDao
import com.example.studyassistant.data.local.entity.StudyResource
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import java.io.File
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ResourceRepository @Inject constructor(
    private val resourceDao: ResourceDao,
    @ApplicationContext private val context: Context
) {
    fun getResourcesByParent(examMode: String, parentFolderId: Long?): Flow<List<StudyResource>> {
        return if (parentFolderId == null) {
            resourceDao.getRootResources(examMode)
        } else {
            resourceDao.getResourcesByParentId(examMode, parentFolderId)
        }
    }

    suspend fun getResourcesByParentOnce(examMode: String, parentFolderId: Long?): List<StudyResource> {
        return if (parentFolderId == null) {
            resourceDao.getRootResourcesOnce(examMode)
        } else {
            resourceDao.getResourcesByParentIdOnce(examMode, parentFolderId)
        }
    }

    fun searchResources(examMode: String, keyword: String): Flow<List<StudyResource>> {
        return resourceDao.searchResources(examMode, keyword)
    }

    suspend fun getResourceById(id: Long): StudyResource? {
        return resourceDao.getResourceById(id)
    }

    suspend fun addFolder(examMode: String, name: String, parentFolderId: Long?): Long {
        val maxOrder = if (parentFolderId == null) {
            resourceDao.getRootMaxSortOrder(examMode)
        } else {
            resourceDao.getMaxSortOrder(examMode, parentFolderId)
        }
        return resourceDao.insertResource(
            StudyResource(
                examMode = examMode,
                fileName = name,
                fileType = "folder",
                parentFolderId = parentFolderId,
                sortOrder = maxOrder + 1
            )
        )
    }

    suspend fun addNote(examMode: String, title: String, content: String, parentFolderId: Long?): Long {
        val maxOrder = if (parentFolderId == null) {
            resourceDao.getRootMaxSortOrder(examMode)
        } else {
            resourceDao.getMaxSortOrder(examMode, parentFolderId)
        }
        return resourceDao.insertResource(
            StudyResource(
                examMode = examMode,
                fileName = title,
                fileType = "note",
                content = content,
                parentFolderId = parentFolderId,
                sortOrder = maxOrder + 1
            )
        )
    }

    suspend fun importFile(
        examMode: String,
        uri: Uri,
        fileName: String,
        fileType: String,
        parentFolderId: Long?
    ): Long {
        val internalPath = copyToInternalStorage(uri, fileName)

        val maxOrder = if (parentFolderId == null) {
            resourceDao.getRootMaxSortOrder(examMode)
        } else {
            resourceDao.getMaxSortOrder(examMode, parentFolderId)
        }
        return resourceDao.insertResource(
            StudyResource(
                examMode = examMode,
                fileName = fileName,
                filePath = internalPath,
                fileType = fileType,
                uri = uri.toString(),
                parentFolderId = parentFolderId,
                sortOrder = maxOrder + 1
            )
        )
    }

    private fun copyToInternalStorage(uri: Uri, fileName: String): String {
        val dir = File(context.filesDir, "resources")
        if (!dir.exists()) dir.mkdirs()
        val destFile = File(dir, "${System.currentTimeMillis()}_$fileName")
        context.contentResolver.openInputStream(uri)?.use { input ->
            destFile.outputStream().use { output ->
                input.copyTo(output)
            }
        }
        return destFile.absolutePath
    }

    suspend fun updateResource(resource: StudyResource) {
        resourceDao.updateResource(resource)
    }

    suspend fun deleteResource(resource: StudyResource) {
        if (resource.fileType == "folder") {
            resourceDao.deleteChildrenOf(resource.id)
        }
        if (resource.filePath.isNotBlank()) {
            try {
                File(resource.filePath).delete()
            } catch (_: Exception) {}
        }
        resourceDao.deleteResource(resource)
    }

    suspend fun moveItem(item: StudyResource, newParentFolderId: Long?) {
        val maxOrder = if (newParentFolderId == null) {
            resourceDao.getRootMaxSortOrder(item.examMode)
        } else {
            resourceDao.getMaxSortOrder(item.examMode, newParentFolderId)
        }
        resourceDao.updateResource(
            item.copy(parentFolderId = newParentFolderId, sortOrder = maxOrder + 1)
        )
    }

    suspend fun moveUp(item: StudyResource, items: List<StudyResource>) {
        val index = items.indexOfFirst { it.id == item.id }
        if (index <= 0) return
        val prevItem = items[index - 1]
        resourceDao.updateSortOrder(item.id, prevItem.sortOrder)
        resourceDao.updateSortOrder(prevItem.id, item.sortOrder)
    }

    suspend fun moveDown(item: StudyResource, items: List<StudyResource>) {
        val index = items.indexOfFirst { it.id == item.id }
        if (index < 0 || index >= items.size - 1) return
        val nextItem = items[index + 1]
        resourceDao.updateSortOrder(item.id, nextItem.sortOrder)
        resourceDao.updateSortOrder(nextItem.id, item.sortOrder)
    }

    suspend fun updateNoteContent(id: Long, content: String) {
        val resource = resourceDao.getResourceById(id) ?: return
        resourceDao.updateResource(resource.copy(content = content))
    }
}
