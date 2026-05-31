package com.example.studyassistant.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "study_resources")
data class StudyResource(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val examMode: String,                  // 备考模式：考研/考公/自定义
    val fileName: String,                  // 文件名
    val filePath: String = "",             // 文件路径（内部存储）
    val fileType: String,                  // 文件类型：folder/pdf/image/doc/note/file
    val categoryId: Long = 0,              // 分类ID（保留兼容）
    val fileSize: Long = 0,                // 文件大小(字节)
    val uri: String = "",                  // 内容 URI（导入文件时保存）
    val content: String = "",              // 笔记内容（type=note 时使用）
    val parentFolderId: Long? = null,      // 父文件夹 ID（null=根目录）
    val sortOrder: Int = 0,                // 排序序号
    val createdAt: Long = System.currentTimeMillis(), // 创建时间
    val isPinned: Boolean = false,         // 是否置顶
    val isFavorite: Boolean = false        // 是否常用
)

@Entity(tableName = "resource_categories")
data class ResourceCategory(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val examMode: String,                  // 备考模式：考研/考公/自定义
    val name: String,                      // 分类名称
    val icon: String? = null,              // 图标
    val sortOrder: Int = 0,                // 排序顺序
    val createdAt: Long = System.currentTimeMillis() // 创建时间
)
