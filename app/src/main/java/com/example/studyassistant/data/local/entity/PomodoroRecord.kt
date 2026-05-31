package com.example.studyassistant.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "pomodoro_records")
data class PomodoroRecord(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val examMode: String,                  // 备考模式：考研/考公/自定义
    val date: String,                      // 日期 yyyy-MM-dd
    val startTime: Long,                   // 开始时间
    val duration: Int,                     // 专注时长(分钟)
    val isCompleted: Boolean = false,      // 是否完成
    val breakDuration: Int = 5             // 休息时长(分钟)
)
