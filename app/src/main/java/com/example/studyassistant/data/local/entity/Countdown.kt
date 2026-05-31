package com.example.studyassistant.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "countdowns")
data class Countdown(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val examMode: String,                  // 备考模式：考研/考公/自定义
    val title: String,                     // 事件名称
    val targetDate: Long,                  // 目标日期时间戳
    val isExamDate: Boolean = false,       // 是否为考试日期
    val color: String = "#FF4081",         // 显示颜色
    val createdAt: Long = System.currentTimeMillis() // 创建时间
)
