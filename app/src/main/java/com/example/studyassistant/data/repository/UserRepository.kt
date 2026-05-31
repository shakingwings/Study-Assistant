package com.example.studyassistant.data.repository

import com.example.studyassistant.data.local.dao.UserSettingsDao
import com.example.studyassistant.data.local.entity.UserSettings
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepository @Inject constructor(
    private val userSettingsDao: UserSettingsDao
) {
    fun getUserSettings(): Flow<UserSettings?> = userSettingsDao.getUserSettings()

    suspend fun getUserSettingsOnce(): UserSettings? = userSettingsDao.getUserSettingsOnce()

    suspend fun initializeDefaultSettings() {
        val existing = userSettingsDao.getUserSettingsOnce()
        if (existing == null) {
            userSettingsDao.insertUserSettings(UserSettings())
        }
    }

    suspend fun updateExamMode(examMode: String) {
        userSettingsDao.updateExamMode(examMode)
    }

    suspend fun updateCustomExamName(name: String?) {
        userSettingsDao.updateCustomExamName(name)
    }

    suspend fun updateExamDate(examDate: Long) {
        userSettingsDao.updateExamDate(examDate)
    }

    suspend fun updateThemeId(themeId: String) {
        userSettingsDao.updateThemeId(themeId)
    }

    suspend fun updateDarkMode(darkMode: Boolean) {
        userSettingsDao.updateDarkMode(darkMode)
    }

    suspend fun updateDarkModeFollowSystem(followSystem: Boolean) {
        userSettingsDao.updateDarkModeFollowSystem(followSystem)
    }

    suspend fun updateUserSettings(settings: UserSettings) {
        userSettingsDao.updateUserSettings(settings)
    }

    suspend fun updatePomodoroSettings(focus: Int, brk: Int, longBreak: Int, cycles: Int) {
        userSettingsDao.updatePomodoroSettings(focus, brk, longBreak, cycles)
    }
}
