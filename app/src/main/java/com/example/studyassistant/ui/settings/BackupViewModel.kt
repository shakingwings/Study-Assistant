package com.example.studyassistant.ui.settings

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.studyassistant.data.local.database.AppDatabase
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.text.SimpleDateFormat
import java.util.*
import javax.inject.Inject

data class BackupUiState(
    val lastBackupTime: String = "暂无备份记录",
    val isProcessing: Boolean = false,
    val message: String? = null
)

@HiltViewModel
class BackupViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
    private val database: AppDatabase
) : ViewModel() {

    private val _uiState = MutableStateFlow(BackupUiState())
    val uiState: StateFlow<BackupUiState> = _uiState.asStateFlow()

    private val dateFormat = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
    private val dbName = "study_assistant_db"

    init {
        val backupDir = getBackupDir()
        val mainBackup = File(backupDir, "$dbName")
        if (mainBackup.exists()) {
            _uiState.update { it.copy(lastBackupTime = dateFormat.format(Date(mainBackup.lastModified()))) }
        }
    }

    private fun getBackupDir(): File {
        val dir = File(context.getExternalFilesDir(null), "Backup")
        if (!dir.exists()) dir.mkdirs()
        return dir
    }

    fun backup() {
        viewModelScope.launch {
            _uiState.update { it.copy(isProcessing = true, message = null) }
            try {
                withContext(Dispatchers.IO) {
                    val dbPath = context.getDatabasePath(dbName)
                    val backupDir = getBackupDir()
                    listOf("", "-shm", "-wal").forEach { suffix ->
                        val src = File(dbPath.path + suffix)
                        if (src.exists()) {
                            src.copyTo(File(backupDir, "$dbName$suffix"), overwrite = true)
                        }
                    }
                }
                val now = dateFormat.format(Date())
                _uiState.update { it.copy(isProcessing = false, lastBackupTime = now, message = "backup_success") }
            } catch (e: Exception) {
                _uiState.update { it.copy(isProcessing = false, message = "备份失败: ${e.message}") }
            }
        }
    }

    fun restore() {
        viewModelScope.launch {
            _uiState.update { it.copy(isProcessing = true, message = null) }
            try {
                withContext(Dispatchers.IO) {
                    database.close()
                    val dbPath = context.getDatabasePath(dbName)
                    val backupDir = getBackupDir()
                    listOf("", "-shm", "-wal").forEach { suffix ->
                        val src = File(backupDir, "$dbName$suffix")
                        if (src.exists()) {
                            src.copyTo(File(dbPath.path + suffix), overwrite = true)
                        }
                    }
                }
                _uiState.update { it.copy(isProcessing = false, message = "restore_success") }
            } catch (e: Exception) {
                _uiState.update { it.copy(isProcessing = false, message = "恢复失败: ${e.message}") }
            }
        }
    }

    fun clearMessage() {
        _uiState.update { it.copy(message = null) }
    }
}
