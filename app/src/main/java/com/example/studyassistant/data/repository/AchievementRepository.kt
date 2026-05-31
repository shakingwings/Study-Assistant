package com.example.studyassistant.data.repository

import com.example.studyassistant.data.local.dao.AchievementDao
import com.example.studyassistant.data.local.dao.CheckInDao
import com.example.studyassistant.data.local.dao.PomodoroDao
import com.example.studyassistant.data.local.dao.WordDao
import com.example.studyassistant.data.local.entity.Achievement
import com.example.studyassistant.data.local.entity.UserStats
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AchievementRepository @Inject constructor(
    private val achievementDao: AchievementDao,
    private val checkInDao: CheckInDao,
    private val wordDao: WordDao,
    private val pomodoroDao: PomodoroDao
) {
    fun getAllAchievements(): Flow<List<Achievement>> = achievementDao.getAllAchievements()

    fun getUnlockedAchievements(): Flow<List<Achievement>> = achievementDao.getUnlockedAchievements()

    fun getUnlockedCount(): Flow<Int> = achievementDao.getUnlockedCount()

    fun getTotalCount(): Flow<Int> = achievementDao.getTotalCount()

    suspend fun checkAndUnlockAchievements(examMode: String): List<Achievement> {
        val stats = getUserStats(examMode)
        val newlyUnlocked = mutableListOf<Achievement>()

        val achievements = listOf(
            Achievement(
                id = "beginner",
                name = "初学者",
                description = "完成首次打卡",
                iconResId = 0,
                isUnlocked = stats.totalCheckIns >= 1
            ),
            Achievement(
                id = "streak_7",
                name = "坚持达人",
                description = "连续打卡7天",
                iconResId = 0,
                isUnlocked = stats.maxConsecutiveDays >= 7
            ),
            Achievement(
                id = "word_master",
                name = "单词王者",
                description = "背诵1000个单词",
                iconResId = 0,
                isUnlocked = stats.totalWordsLearned >= 1000
            ),
            Achievement(
                id = "pomodoro_master",
                name = "专注大师",
                description = "完成100个番茄钟",
                iconResId = 0,
                isUnlocked = stats.totalPomodoros >= 100
            )
        )

        achievements.forEach { achievement ->
            val existing = achievementDao.getAchievementById(achievement.id)
            if (achievement.isUnlocked && (existing == null || !existing.isUnlocked)) {
                achievementDao.unlockAchievement(achievement.id)
                newlyUnlocked.add(achievement)
            }
        }

        return newlyUnlocked
    }

    private suspend fun getUserStats(examMode: String): UserStats {
        // 这里简化处理，实际应该从各个DAO获取数据
        return UserStats()
    }
}
