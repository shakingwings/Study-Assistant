package com.example.studyassistant.util

import android.content.Context
import android.net.Uri
import android.provider.OpenableColumns
import java.io.File
import java.io.FileOutputStream

object FileUtil {
    private const val APP_ROOT_NAME = "StudyAssistant"
    private const val RESOURCES_DIR_NAME = "Resources"
    private const val BACKUP_DIR_NAME = "Backup"
    private const val SOUND_DIR_NAME = "Sounds"
    private const val TEMP_DIR_NAME = "Temp"

    fun getAppRootDir(context: Context): File {
        return File(context.getExternalFilesDir(null), APP_ROOT_NAME).also { it.mkdirs() }
    }

    fun getResourcesDir(context: Context): File {
        return File(getAppRootDir(context), RESOURCES_DIR_NAME).also { it.mkdirs() }
    }

    fun getBackupDir(context: Context): File {
        return File(getAppRootDir(context), BACKUP_DIR_NAME).also { it.mkdirs() }
    }

    fun getSoundDir(context: Context): File {
        return File(getAppRootDir(context), SOUND_DIR_NAME).also { it.mkdirs() }
    }

    fun getTempDir(context: Context): File {
        return File(getAppRootDir(context), TEMP_DIR_NAME).also { it.mkdirs() }
    }

    fun getCategoryDir(context: Context, categoryName: String): File {
        return File(getResourcesDir(context), categoryName).also { it.mkdirs() }
    }

    fun getFileName(context: Context, uri: Uri): String? {
        val cursor = context.contentResolver.query(uri, null, null, null, null)
        return cursor?.use {
            if (it.moveToFirst()) {
                val nameIndex = it.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                if (nameIndex >= 0) it.getString(nameIndex) else null
            } else null
        }
    }

    fun getFileSize(context: Context, uri: Uri): Long {
        val cursor = context.contentResolver.query(uri, null, null, null, null)
        return cursor?.use {
            if (it.moveToFirst()) {
                val sizeIndex = it.getColumnIndex(OpenableColumns.SIZE)
                if (sizeIndex >= 0) it.getLong(sizeIndex) else 0
            } else 0
        } ?: 0
    }

    fun copyFileToApp(context: Context, sourceUri: Uri, targetDir: File, fileName: String): File {
        val targetFile = File(targetDir, fileName)
        context.contentResolver.openInputStream(sourceUri)?.use { input ->
            FileOutputStream(targetFile).use { output ->
                input.copyTo(output)
            }
        }
        return targetFile
    }

    fun getFileType(fileName: String): String {
        val extension = fileName.substringAfterLast('.', "").lowercase()
        return when {
            extension in listOf("pdf") -> "pdf"
            extension in listOf("jpg", "jpeg", "png", "gif", "bmp", "webp") -> "image"
            extension in listOf("doc", "docx", "txt", "md") -> "doc"
            else -> "other"
        }
    }

    fun formatFileSize(size: Long): String {
        return when {
            size < 1024 -> "${size}B"
            size < 1024 * 1024 -> "${size / 1024}KB"
            size < 1024 * 1024 * 1024 -> "${size / (1024 * 1024)}MB"
            else -> "${size / (1024 * 1024 * 1024)}GB"
        }
    }

    fun deleteFile(file: File): Boolean {
        return if (file.isDirectory) {
            file.listFiles()?.forEach { deleteFile(it) }
            file.delete()
        } else {
            file.delete()
        }
    }
}
