package com.example.studyassistant.service

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationCompat
import com.example.studyassistant.MainActivity
import com.example.studyassistant.R
import com.example.studyassistant.StudyAssistantApp
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class PomodoroService : Service() {

    companion object {
        const val ACTION_START = "com.example.studyassistant.START_POMODORO"
        const val ACTION_PAUSE = "com.example.studyassistant.PAUSE_POMODORO"
        const val ACTION_RESUME = "com.example.studyassistant.RESUME_POMODORO"
        const val ACTION_STOP = "com.example.studyassistant.STOP_POMODORO"
        const val EXTRA_DURATION = "duration"
        const val NOTIFICATION_ID = 1001

        fun startService(context: Context, duration: Int) {
            val intent = Intent(context, PomodoroService::class.java).apply {
                action = ACTION_START
                putExtra(EXTRA_DURATION, duration)
            }
            context.startForegroundService(intent)
        }

        fun pauseService(context: Context) {
            val intent = Intent(context, PomodoroService::class.java).apply {
                action = ACTION_PAUSE
            }
            context.startService(intent)
        }

        fun resumeService(context: Context) {
            val intent = Intent(context, PomodoroService::class.java).apply {
                action = ACTION_RESUME
            }
            context.startService(intent)
        }

        fun stopService(context: Context) {
            val intent = Intent(context, PomodoroService::class.java).apply {
                action = ACTION_STOP
            }
            context.startService(intent)
        }
    }

    private var isPaused = false

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_START -> {
                val duration = intent.getIntExtra(EXTRA_DURATION, 25)
                startForeground(NOTIFICATION_ID, createNotification("专注中 - ${duration}分钟"))
            }
            ACTION_PAUSE -> {
                isPaused = true
                updateNotification("已暂停")
            }
            ACTION_RESUME -> {
                isPaused = false
                updateNotification("专注中")
            }
            ACTION_STOP -> {
                stopForeground(STOP_FOREGROUND_REMOVE)
                stopSelf()
            }
        }
        return START_STICKY
    }

    private fun createNotification(content: String): Notification {
        createNotificationChannel()

        val pendingIntent = PendingIntent.getActivity(
            this,
            0,
            Intent(this, MainActivity::class.java),
            PendingIntent.FLAG_IMMUTABLE
        )

        return NotificationCompat.Builder(this, StudyAssistantApp.POMODORO_CHANNEL_ID)
            .setContentTitle("番茄钟")
            .setContentText(content)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentIntent(pendingIntent)
            .setOngoing(true)
            .build()
    }

    private fun updateNotification(content: String) {
        val notification = createNotification(content)
        val notificationManager = getSystemService(NotificationManager::class.java)
        notificationManager.notify(NOTIFICATION_ID, notification)
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                StudyAssistantApp.POMODORO_CHANNEL_ID,
                "番茄钟",
                NotificationManager.IMPORTANCE_LOW
            )
            val notificationManager = getSystemService(NotificationManager::class.java)
            notificationManager.createNotificationChannel(channel)
        }
    }
}
