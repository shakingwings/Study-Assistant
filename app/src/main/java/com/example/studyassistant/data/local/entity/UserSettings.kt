package com.example.studyassistant.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_settings")
data class UserSettings(
    @PrimaryKey val id: Int = 1,
    val examMode: String = "考研",           // 考研/考公/自定义
    val examDate: Long = 0,                  // 考试日期时间戳
    val customExamName: String? = null,      // 自定义考试名称
    val darkMode: Boolean = false,           // 深色模式
    val darkModeFollowSystem: Boolean = true,// 跟随系统
    val fontSize: Int = 1,                   // 字体大小：0小 1中 2大 3特大
    val fontFamily: String = "系统默认",      // 字体家族
    val notificationEnabled: Boolean = true, // 通知开关
    val themeId: String = "default_purple",  // 主题ID
    val customPrimaryColor: Int? = null,     // 自定义主色调
    val customSecondaryColor: Int? = null,   // 自定义强调色
    val cardStyle: String = "ROUNDED",       // 卡片样式
    val buttonStyle: String = "FILLED",      // 按钮样式
    val iconStyle: String = "OUTLINED",      // 图标风格
    val pageTransition: String = "SLIDE",    // 页面切换动画
    val animationEnabled: Boolean = true,    // 交互动画
    val checkInButtonShape: String = "CIRCLE",// 打卡按钮形状
    val progressBarStyle: String = "LINEAR", // 进度条样式
    val pomodoroFocusDuration: Int = 25,     // 番茄钟专注时长(分钟)
    val pomodoroBreakDuration: Int = 5,      // 短休息时长(分钟)
    val pomodoroLongBreakDuration: Int = 15, // 长休息时长(分钟)
    val pomodoroCycles: Int = 4              // 番茄钟循环次数
)
