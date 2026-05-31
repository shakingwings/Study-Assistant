package com.example.studyassistant.ui.plan

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.studyassistant.data.local.entity.*
import com.example.studyassistant.data.repository.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*
import javax.inject.Inject

data class PlanUiState(
    val examMode: String = "考研",
    val selectedYear: Int = 0,
    val selectedMonth: Int = 0,
    val allTasks: List<Task> = emptyList(),
    val countdowns: List<Countdown> = emptyList(),
    val isLoading: Boolean = false
)

@HiltViewModel
class PlanViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val taskRepository: TaskRepository,
    private val countdownRepository: CountdownRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(PlanUiState())
    val uiState: StateFlow<PlanUiState> = _uiState.asStateFlow()

    private val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

    init {
        val cal = Calendar.getInstance()
        _uiState.update {
            it.copy(
                selectedYear = cal.get(Calendar.YEAR),
                selectedMonth = cal.get(Calendar.MONTH) + 1
            )
        }
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            try {
                userRepository.getUserSettings().collect { settings ->
                    val examMode = settings?.examMode ?: "考研"
                    _uiState.update { it.copy(examMode = examMode) }
                    loadModeData(examMode)
                }
            } catch (e: Exception) {
                loadModeData("考研")
            }
        }
    }

    private fun loadModeData(examMode: String) {
        viewModelScope.launch {
            try {
                taskRepository.getAllTasks(examMode).collect { tasks ->
                    val sorted = tasks.sortedWith(
                        compareBy<Task> { it.isCompleted }
                            .thenByDescending { it.priority }
                            .thenBy { it.createdAt }
                    )
                    _uiState.update { it.copy(allTasks = sorted) }
                }
            } catch (_: Exception) { }
        }

        viewModelScope.launch {
            try {
                countdownRepository.getAllCountdowns().collect { countdowns ->
                    _uiState.update { it.copy(countdowns = countdowns) }
                }
            } catch (_: Exception) { }
        }
    }

    fun switchMonth(year: Int, month: Int) {
        _uiState.update { it.copy(selectedYear = year, selectedMonth = month) }
    }

    fun addTask(title: String, date: String, description: String? = null, priority: Int = 0) {
        viewModelScope.launch {
            try {
                taskRepository.insertTask(
                    Task(
                        examMode = _uiState.value.examMode,
                        title = title,
                        description = description,
                        date = date,
                        priority = priority
                    )
                )
            } catch (_: Exception) { }
        }
    }

    fun updateTask(task: Task) {
        viewModelScope.launch {
            try { taskRepository.updateTask(task) } catch (_: Exception) { }
        }
    }

    fun toggleTaskCompletion(task: Task) {
        viewModelScope.launch {
            try { taskRepository.toggleTaskCompletion(task) } catch (_: Exception) { }
        }
    }

    fun deleteTask(task: Task) {
        viewModelScope.launch {
            try { taskRepository.deleteTask(task) } catch (_: Exception) { }
        }
    }

    fun moveTask(task: Task, direction: Int) {
        val tasks = _uiState.value.allTasks
        val uncompleted = tasks.filter { !it.isCompleted }
        val posInUncompleted = uncompleted.indexOfFirst { it.id == task.id }
        if (posInUncompleted < 0) return

        val newPos = posInUncompleted + direction
        if (newPos < 0 || newPos >= uncompleted.size) return

        val mutable = uncompleted.toMutableList()
        val item = mutable.removeAt(posInUncompleted)
        mutable.add(newPos, item)

        viewModelScope.launch {
            try {
                mutable.forEachIndexed { idx, t ->
                    val newPriority = mutable.size - idx
                    if (t.priority != newPriority) {
                        taskRepository.updateTask(t.copy(priority = newPriority))
                    }
                }
            } catch (_: Exception) { }
        }
    }

    fun deleteCountdown(countdown: Countdown) {
        viewModelScope.launch {
            try { countdownRepository.deleteCountdown(countdown) } catch (_: Exception) { }
        }
    }
}
