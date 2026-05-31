package com.example.studyassistant

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class StudyAssistantApp : Application() {

    companion object {
        const val POMODORO_CHANNEL_ID = "pomodoro_channel"
        const val REMINDER_CHANNEL_ID = "reminder_channel"
        const val WHITE_NOISE_CHANNEL_ID = "white_noise_channel"
    }

    override fun onCreate() {
        super.onCreate()
        createNotificationChannels()
    }

    private fun createNotificationChannels() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val notificationManager = getSystemService(NotificationManager::class.java)

            // 番茄钟通知渠道
            val pomodoroChannel = NotificationChannel(
                POMODORO_CHANNEL_ID,
                "番茄钟",
                NotificationManager.IMPORTANCE_LOW
            ).apply {
                description = "番茄钟计时通知"
                setShowBadge(false)
            }

            // 提醒通知渠道
            val reminderChannel = NotificationChannel(
                REMINDER_CHANNEL_ID,
                "学习提醒",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "学习任务和复习提醒"
                enableVibration(true)
            }

            // 白噪音通知渠道
            val whiteNoiseChannel = NotificationChannel(
                WHITE_NOISE_CHANNEL_ID,
                "白噪音",
                NotificationManager.IMPORTANCE_LOW
            ).apply {
                description = "白噪音播放通知"
                setShowBadge(false)
            }

            notificationManager.createNotificationChannels(
                listOf(pomodoroChannel, reminderChannel, whiteNoiseChannel)
            )
        }
    }
}
