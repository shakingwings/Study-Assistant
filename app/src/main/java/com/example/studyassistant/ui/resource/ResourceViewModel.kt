package com.example.studyassistant.ui.resource

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.studyassistant.data.local.entity.StudyResource
import com.example.studyassistant.data.repository.ResourceRepository
import com.example.studyassistant.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ResourceUiState(
    val items: List<StudyResource> = emptyList(),
    val currentFolderId: Long? = null,
    val currentFolderName: String = "资料管理",
    val isLoading: Boolean = false
)

@HiltViewModel
class ResourceViewModel @Inject constructor(
    private val resourceRepository: ResourceRepository,
    private val userRepository: UserRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ResourceUiState())
    val uiState: StateFlow<ResourceUiState> = _uiState.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private var examMode: String = "考研"
    private var itemsJob: Job? = null

    init {
        viewModelScope.launch {
            try {
                val settings = userRepository.getUserSettingsOnce()
                examMode = settings?.examMode ?: "考研"
                loadItems()
            } catch (_: Exception) { }
        }
    }

    fun reload() {
        loadItems()
    }

    private fun loadItems() {
        itemsJob?.cancel()
        itemsJob = viewModelScope.launch {
            try {
                val items = resourceRepository.getResourcesByParentOnce(examMode, _uiState.value.currentFolderId)
                _uiState.update { it.copy(items = items) }
            } catch (_: Exception) { }
        }
    }

    fun navigateToFolder(folderId: Long?, folderName: String) {
        _uiState.update { it.copy(currentFolderId = folderId, currentFolderName = folderName) }
        loadItems()
    }

    fun navigateBack(): Boolean {
        val current = _uiState.value.currentFolderId ?: return false
        viewModelScope.launch {
            try {
                val parent = resourceRepository.getResourceById(current)
                val parentId = parent?.parentFolderId
                val parentName = if (parentId == null) "资料管理" else (resourceRepository.getResourceById(parentId)?.fileName ?: "资料管理")
                _uiState.update { it.copy(currentFolderId = parentId, currentFolderName = parentName) }
                loadItems()
            } catch (_: Exception) { }
        }
        return true
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun addFolder(name: String) {
        viewModelScope.launch {
            try {
                resourceRepository.addFolder(examMode, name, _uiState.value.currentFolderId)
                loadItems()
            } catch (_: Exception) { }
        }
    }

    fun addNote(title: String, content: String) {
        viewModelScope.launch {
            try {
                resourceRepository.addNote(examMode, title, content, _uiState.value.currentFolderId)
                loadItems()
            } catch (_: Exception) { }
        }
    }

    fun importFile(uri: Uri, fileName: String, fileType: String) {
        viewModelScope.launch {
            try {
                resourceRepository.importFile(examMode, uri, fileName, fileType, _uiState.value.currentFolderId)
                loadItems()
            } catch (_: Exception) { }
        }
    }

    fun deleteItem(item: StudyResource) {
        viewModelScope.launch {
            try {
                resourceRepository.deleteResource(item)
                loadItems()
            } catch (_: Exception) { }
        }
    }

    fun moveItem(item: StudyResource, targetFolderId: Long?) {
        viewModelScope.launch {
            try {
                resourceRepository.moveItem(item, targetFolderId)
                loadItems()
            } catch (_: Exception) { }
        }
    }

    fun moveUp(item: StudyResource) {
        viewModelScope.launch {
            try {
                resourceRepository.moveUp(item, _uiState.value.items)
                loadItems()
            } catch (_: Exception) { }
        }
    }

    fun moveDown(item: StudyResource) {
        viewModelScope.launch {
            try {
                resourceRepository.moveDown(item, _uiState.value.items)
                loadItems()
            } catch (_: Exception) { }
        }
    }

    fun updateNoteContent(id: Long, content: String) {
        viewModelScope.launch {
            try {
                resourceRepository.updateNoteContent(id, content)
                loadItems()
            } catch (_: Exception) { }
        }
    }

    suspend fun getResourceById(id: Long): StudyResource? {
        return try {
            resourceRepository.getResourceById(id)
        } catch (_: Exception) {
            null
        }
    }

    fun getResourceRepository() = resourceRepository
    fun getUserRepository() = userRepository
}
