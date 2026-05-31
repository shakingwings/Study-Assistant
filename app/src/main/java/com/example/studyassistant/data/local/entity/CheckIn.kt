package com.example.studyassistant.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "check_in_records")
data class CheckIn(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val examMode: String,                  // 备考模式：考研/考公/自定义
    val date: String,                      // 日期 yyyy-MM-dd
    val isCheckedIn: Boolean = true,
    val checkInTime: Long = System.currentTimeMillis(), // 打卡时间戳
    val consecutiveDays: Int = 1,          // 连续打卡天数
    val isSupplement: Boolean = false      // 是否补打卡
)
