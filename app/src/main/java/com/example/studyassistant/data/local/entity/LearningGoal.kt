package com.example.studyassistant.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "learning_goals")
data class LearningGoal(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val examMode: String,                  // 备考模式：考研/考公/自定义
    val date: String,                      // 日期 yyyy-MM-dd
    val wordTarget: Int = 0,               // 背词目标
    val wordCompleted: Int = 0,            // 已背数量
    val morningTarget: Int = 0,            // 上午学习时长目标(分钟)
    val morningCompleted: Int = 0,         // 上午已学习时长(分钟)
    val afternoonTarget: Int = 0,          // 下午学习时长目标(分钟)
    val afternoonCompleted: Int = 0,       // 下午已学习时长(分钟)
    val eveningTarget: Int = 0,            // 晚上学习时长目标(分钟)
    val eveningCompleted: Int = 0,         // 晚上已学习时长(分钟)
    val pomodoroTarget: Int = 0,           // 番茄钟目标
    val pomodoroCompleted: Int = 0,        // 已完成番茄钟
    val taskTarget: Int = 0,               // 任务目标数
    val taskCompleted: Int = 0             // 已完成任务数
)
