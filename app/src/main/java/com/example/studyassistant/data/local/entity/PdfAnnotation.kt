package com.example.studyassistant.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "pdf_annotations")
data class PdfAnnotation(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val resourceUri: String,               // 关联的资源 URI
    val pageIndex: Int,                    // 页码
    val pathData: String,                  // 路径点数据或文本内容（文本格式: "TEXT:内容"）
    val color: Long,                       // 颜色值 (Color.toArgb().toLong())
    val strokeWidth: Float,                // 线宽
    val annotationType: Int = 0,           // 0=手绘, 1=文本
    val createdAt: Long = System.currentTimeMillis()
)
