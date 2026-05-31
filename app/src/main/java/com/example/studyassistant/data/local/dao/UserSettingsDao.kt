package com.example.studyassistant.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.studyassistant.data.local.entity.UserSettings
import kotlinx.coroutines.flow.Flow

@Dao
interface UserSettingsDao {
    @Query("SELECT * FROM user_settings WHERE id = 1")
    fun getUserSettings(): Flow<UserSettings?>

    @Query("SELECT * FROM user_settings WHERE id = 1")
    suspend fun getUserSettingsOnce(): UserSettings?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUserSettings(settings: UserSettings)

    @Update
    suspend fun updateUserSettings(settings: UserSettings)

    @Query("UPDATE user_settings SET examMode = :examMode WHERE id = 1")
    suspend fun updateExamMode(examMode: String)

    @Query("UPDATE user_settings SET customExamName = :name WHERE id = 1")
    suspend fun updateCustomExamName(name: String?)

    @Query("UPDATE user_settings SET examDate = :examDate WHERE id = 1")
    suspend fun updateExamDate(examDate: Long)

    @Query("UPDATE user_settings SET themeId = :themeId WHERE id = 1")
    suspend fun updateThemeId(themeId: String)

    @Query("UPDATE user_settings SET darkMode = :darkMode WHERE id = 1")
    suspend fun updateDarkMode(darkMode: Boolean)

    @Query("UPDATE user_settings SET darkModeFollowSystem = :followSystem WHERE id = 1")
    suspend fun updateDarkModeFollowSystem(followSystem: Boolean)

    @Query("UPDATE user_settings SET pomodoroFocusDuration = :focus, pomodoroBreakDuration = :brk, pomodoroLongBreakDuration = :longBreak, pomodoroCycles = :cycles WHERE id = 1")
    suspend fun updatePomodoroSettings(focus: Int, brk: Int, longBreak: Int, cycles: Int)
}
