package com.example.studyassistant.ui.plan

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.studyassistant.data.local.entity.Memo
import com.example.studyassistant.data.repository.MemoRepository
import com.example.studyassistant.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class MemoUiState(
    val examMode: String = "考研",
    val memos: List<Memo> = emptyList(),
    val currentMemo: Memo? = null
)

@HiltViewModel
class MemoViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val memoRepository: MemoRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(MemoUiState())
    val uiState: StateFlow<MemoUiState> = _uiState.asStateFlow()

    private var modeDataJob: Job? = null

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            try {
                userRepository.getUserSettings().collect { settings ->
                    val examMode = settings?.examMode ?: "考研"
                    _uiState.update { state ->
                        state.copy(examMode = examMode)
                    }
                    loadModeData(examMode)
                }
            } catch (e: Exception) {
                loadModeData("考研")
            }
        }
    }

    private fun loadModeData(examMode: String) {
        modeDataJob?.cancel()
        modeDataJob = viewModelScope.launch {
            launch {
                try {
                    memoRepository.getAllMemos(examMode).collect { memos ->
                        _uiState.update { state ->
                            state.copy(memos = memos)
                        }
                    }
                } catch (_: Exception) { }
            }
        }
    }

    fun loadMemo(id: Long) {
        viewModelScope.launch {
            try {
                val memo = memoRepository.getMemoById(id)
                _uiState.update { state -> state.copy(currentMemo = memo) }
            } catch (_: Exception) { }
        }
    }

    fun addMemo(title: String, content: String) {
        viewModelScope.launch {
            try {
                val memo = Memo(
                    examMode = _uiState.value.examMode,
                    title = title,
                    content = content
                )
                memoRepository.insertMemo(memo)
            } catch (_: Exception) { }
        }
    }

    fun updateMemo(memo: Memo) {
        viewModelScope.launch {
            try {
                memoRepository.updateMemo(memo)
                _uiState.update { state -> state.copy(currentMemo = memo) }
            } catch (_: Exception) { }
        }
    }

    fun deleteMemo(memo: Memo) {
        viewModelScope.launch {
            try {
                memoRepository.deleteMemo(memo)
                if (_uiState.value.currentMemo?.id == memo.id) {
                    _uiState.update { state -> state.copy(currentMemo = null) }
                }
            } catch (_: Exception) { }
        }
    }

    fun togglePin(memo: Memo) {
        viewModelScope.launch {
            try {
                memoRepository.togglePin(memo.id, !memo.isPinned)
            } catch (_: Exception) { }
        }
    }
}
