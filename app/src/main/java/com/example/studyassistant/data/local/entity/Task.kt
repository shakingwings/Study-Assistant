package com.example.studyassistant.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tasks")
data class Task(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val examMode: String,                  // 备考模式：考研/考公/自定义
    val title: String,                     // 任务标题
    val description: String? = null,       // 任务描述
    val date: String,                      // 日期 yyyy-MM-dd
    val priority: Int = 0,                 // 优先级：0低 1中 2高
    val isCompleted: Boolean = false,      // 是否完成
    val isSystemGenerated: Boolean = false,// 是否系统生成
    val createdAt: Long = System.currentTimeMillis(), // 创建时间
    val completedAt: Long? = null          // 完成时间
)
