package com.example.studyassistant.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "recite_contents")
data class ReciteContent(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val examMode: String,                  // 备考模式：考研/考公/自定义
    val title: String,                     // 标题
    val content: String,                   // 背诵内容
    val category: String,                  // 分类：考点/通用背诵
    val subject: String? = null,           // 科目
    val createdAt: Long = System.currentTimeMillis(), // 创建时间
    val lastReciteTime: Long = 0,          // 上次背诵时间
    val nextReviewTime: Long = 0,          // 下次复习时间
    val reciteCount: Int = 0               // 背诵次数
)
