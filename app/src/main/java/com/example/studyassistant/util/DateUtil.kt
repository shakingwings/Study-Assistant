package com.example.studyassistant.util

import java.text.SimpleDateFormat
import java.util.*

object DateUtil {
    private val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
    private val dateTimeFormat = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
    private val timeFormat = SimpleDateFormat("HH:mm", Locale.getDefault())
    private val monthDayFormat = SimpleDateFormat("MM月dd日", Locale.getDefault())
    private val weekDayFormat = SimpleDateFormat("EEEE", Locale.CHINESE)

    fun formatDate(date: Date): String = dateFormat.format(date)

    fun formatDateTime(date: Date): String = dateTimeFormat.format(date)

    fun formatTime(date: Date): String = timeFormat.format(date)

    fun formatMonthDay(date: Date): String = monthDayFormat.format(date)

    fun formatWeekDay(date: Date): String = weekDayFormat.format(date)

    fun parseDate(dateStr: String): Date? = dateFormat.parse(dateStr)

    fun getToday(): String = dateFormat.format(Date())

    fun getYesterday(): String {
        val calendar = Calendar.getInstance()
        calendar.add(Calendar.DAY_OF_MONTH, -1)
        return dateFormat.format(calendar.time)
    }

    fun getTomorrow(): String {
        val calendar = Calendar.getInstance()
        calendar.add(Calendar.DAY_OF_MONTH, 1)
        return dateFormat.format(calendar.time)
    }

    fun getWeekDates(): List<String> {
        val calendar = Calendar.getInstance()
        calendar.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY)
        val dates = mutableListOf<String>()
        repeat(7) {
            dates.add(dateFormat.format(calendar.time))
            calendar.add(Calendar.DAY_OF_MONTH, 1)
        }
        return dates
    }

    fun getMonthDates(year: Int, month: Int): List<String> {
        val calendar = Calendar.getInstance()
        calendar.set(year, month - 1, 1)
        val dates = mutableListOf<String>()
        val daysInMonth = calendar.getActualMaximum(Calendar.DAY_OF_MONTH)
        repeat(daysInMonth) {
            dates.add(dateFormat.format(calendar.time))
            calendar.add(Calendar.DAY_OF_MONTH, 1)
        }
        return dates
    }

    fun calculateDaysRemaining(targetDate: Long): Int {
        val today = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }.timeInMillis

        return ((targetDate - today) / (24 * 60 * 60 * 1000)).toInt()
    }

    fun getTodayStart(): Long {
        return Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }.timeInMillis
    }

    fun getTodayEnd(): Long {
        return Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, 23)
            set(Calendar.MINUTE, 59)
            set(Calendar.SECOND, 59)
            set(Calendar.MILLISECOND, 999)
        }.timeInMillis
    }

    fun isToday(timestamp: Long): Boolean {
        val todayStart = getTodayStart()
        val todayEnd = getTodayEnd()
        return timestamp in todayStart..todayEnd
    }

    fun getCurrentPeriod(): String {
        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        return when {
            hour < 12 -> "morning"
            hour < 18 -> "afternoon"
            else -> "evening"
        }
    }

    fun formatDuration(minutes: Int): String {
        val hours = minutes / 60
        val mins = minutes % 60
        return if (hours > 0) "${hours}小时${mins}分钟" else "${mins}分钟"
    }
}
