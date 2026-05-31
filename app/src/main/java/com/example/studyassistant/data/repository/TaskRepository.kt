package com.example.studyassistant.data.repository

import com.example.studyassistant.data.local.dao.TaskDao
import com.example.studyassistant.data.local.entity.Task
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TaskRepository @Inject constructor(
    private val taskDao: TaskDao
) {
    fun getTasksByDate(examMode: String, date: String): Flow<List<Task>> =
        taskDao.getTasksByDate(examMode, date)

    fun getAllTasks(examMode: String): Flow<List<Task>> =
        taskDao.getAllTasks(examMode)

    suspend fun getTaskById(id: Long): Task? = taskDao.getTaskById(id)

    fun getTaskCountByDate(examMode: String, date: String): Flow<Int> =
        taskDao.getTaskCountByDate(examMode, date)

    fun getCompletedTaskCountByDate(examMode: String, date: String): Flow<Int> =
        taskDao.getCompletedTaskCountByDate(examMode, date)

    suspend fun insertTask(task: Task): Long = taskDao.insertTask(task)

    suspend fun updateTask(task: Task) = taskDao.updateTask(task)

    suspend fun deleteTask(task: Task) = taskDao.deleteTask(task)

    suspend fun toggleTaskCompletion(task: Task) {
        taskDao.updateTask(task.copy(
            isCompleted = !task.isCompleted,
            completedAt = if (task.isCompleted) null else System.currentTimeMillis()
        ))
    }
}
