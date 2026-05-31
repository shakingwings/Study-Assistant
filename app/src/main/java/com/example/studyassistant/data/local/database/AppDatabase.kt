package com.example.studyassistant.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.studyassistant.data.local.dao.*
import com.example.studyassistant.data.local.entity.*

@Database(
    entities = [
        UserSettings::class,
        Word::class,
        Task::class,
        CheckIn::class,
        PomodoroRecord::class,
        MistakeQuestion::class,
        ReciteContent::class,
        Memo::class,
        Countdown::class,
        LearningGoal::class,
        StudyResource::class,
        ResourceCategory::class,
        Achievement::class,
        PdfAnnotation::class
    ],
    version = 4,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserSettingsDao
    abstract fun wordDao(): WordDao
    abstract fun taskDao(): TaskDao
    abstract fun checkInDao(): CheckInDao
    abstract fun pomodoroDao(): PomodoroDao
    abstract fun mistakeDao(): MistakeDao
    abstract fun reciteDao(): ReciteDao
    abstract fun memoDao(): MemoDao
    abstract fun countdownDao(): CountdownDao
    abstract fun goalDao(): GoalDao
    abstract fun resourceDao(): ResourceDao
    abstract fun achievementDao(): AchievementDao
    abstract fun annotationDao(): AnnotationDao
}
