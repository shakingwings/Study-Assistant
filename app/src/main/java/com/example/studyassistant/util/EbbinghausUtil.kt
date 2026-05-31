package com.example.studyassistant.util

import java.util.Calendar

object EbbinghausUtil {
    // 遗忘曲线时间间隔(毫秒)
    private val INTERVALS = listOf(
        1 * 24 * 60 * 60 * 1000L,   // 1天后
        2 * 24 * 60 * 60 * 1000L,   // 2天后
        4 * 24 * 60 * 60 * 1000L,   // 4天后
        7 * 24 * 60 * 60 * 1000L,   // 7天后
        15 * 24 * 60 * 60 * 1000L,  // 15天后
        30 * 24 * 60 * 60 * 1000L   // 30天后
    )

    /**
     * 计算下次复习时间
     * @param learnTime 学习时间戳
     * @param reviewCount 已复习次数
     * @return 下次复习时间戳
     */
    fun getNextReviewTime(learnTime: Long, reviewCount: Int): Long {
        val intervalIndex = minOf(reviewCount, INTERVALS.size - 1)
        return learnTime + INTERVALS[intervalIndex]
    }

    /**
     * 检查是否需要复习
     * @param nextReviewTime 下次复习时间
     * @return 是否需要今日复习
     */
    fun needsReview(nextReviewTime: Long): Boolean {
        val todayEnd = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, 23)
            set(Calendar.MINUTE, 59)
            set(Calendar.SECOND, 59)
            set(Calendar.MILLISECOND, 999)
        }.timeInMillis
        return nextReviewTime <= todayEnd
    }

    /**
     * 获取复习间隔描述
     * @param reviewCount 已复习次数
     * @return 间隔描述
     */
    fun getIntervalDescription(reviewCount: Int): String {
        return when (minOf(reviewCount, INTERVALS.size - 1)) {
            0 -> "1天后"
            1 -> "2天后"
            2 -> "4天后"
            3 -> "7天后"
            4 -> "15天后"
            5 -> "30天后"
            else -> "已掌握"
        }
    }
}
