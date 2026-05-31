package com.example.studyassistant.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "mistake_questions")
data class MistakeQuestion(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val examMode: String,                  // 备考模式：考研/考公/自定义
    val subject: String,                   // 科目
    val questionContent: String,           // 题目内容
    val answer: String,                    // 正确答案
    val userAnswer: String? = null,        // 用户答案
    val analysis: String? = null,          // 解析
    val imageUrl: String? = null,          // 题目图片路径
    val createdAt: Long = System.currentTimeMillis(), // 录入时间
    val reviewCount: Int = 0,              // 复习次数
    val nextReviewTime: Long = 0           // 下次复习时间
)
