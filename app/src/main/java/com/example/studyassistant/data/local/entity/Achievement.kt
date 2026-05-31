package com.example.studyassistant.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "achievements")
data class Achievement(
    @PrimaryKey val id: String,            // 成就ID
    val name: String,                      // 成就名称
    val description: String,               // 成就描述
    val iconResId: Int,                    // 图标资源ID
    val isUnlocked: Boolean = false,       // 是否已解锁
    val unlockedAt: Long? = null           // 解锁时间
)

// 用户统计数据
data class UserStats(
    val totalCheckIns: Int = 0,
    val maxConsecutiveDays: Int = 0,
    val totalWordsLearned: Int = 0,
    val totalPomodoros: Int = 0,
    val totalExamPoints: Int = 0,
    val totalStudyHours: Float = 0f
)
