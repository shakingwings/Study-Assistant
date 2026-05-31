package com.example.studyassistant.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "words")
data class Word(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val examMode: String,                  // 备考模式：考研/考公/自定义
    val word: String,                      // 英文单词
    val phonetic: String? = null,          // 音标
    val meaning: String,                   // 中文释义
    val example: String? = null,           // 例句
    val bookType: String,                  // 词书类型
    val masteryLevel: Int = 0,             // 掌握程度：0生词 1模糊 2熟记
    val learnCount: Int = 0,               // 学习次数
    val lastLearnTime: Long = 0,           // 上次学习时间
    val nextReviewTime: Long = 0,          // 下次复习时间
    val isCustom: Boolean = false,         // 是否用户自定义
    val createdAt: Long = System.currentTimeMillis() // 创建时间
)
