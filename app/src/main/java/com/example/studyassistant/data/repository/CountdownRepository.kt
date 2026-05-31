package com.example.studyassistant.data.repository

import com.example.studyassistant.data.local.dao.CountdownDao
import com.example.studyassistant.data.local.entity.Countdown
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CountdownRepository @Inject constructor(
    private val countdownDao: CountdownDao
) {
    fun getAllCountdowns(examMode: String): Flow<List<Countdown>> =
        countdownDao.getAllCountdowns(examMode)

    fun getAllCountdowns(): Flow<List<Countdown>> =
        countdownDao.getAllCountdowns()

    fun getExamCountdown(examMode: String): Flow<Countdown?> =
        countdownDao.getExamCountdown(examMode)

    suspend fun getCountdownById(id: Long): Countdown? = countdownDao.getCountdownById(id)

    suspend fun insertCountdown(countdown: Countdown): Long = countdownDao.insertCountdown(countdown)

    suspend fun updateCountdown(countdown: Countdown) = countdownDao.updateCountdown(countdown)

    suspend fun deleteCountdown(countdown: Countdown) = countdownDao.deleteCountdown(countdown)
}
