package com.example.studyassistant.data.repository

import com.example.studyassistant.data.local.dao.MemoDao
import com.example.studyassistant.data.local.entity.Memo
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MemoRepository @Inject constructor(
    private val memoDao: MemoDao
) {
    fun getAllMemos(examMode: String): Flow<List<Memo>> =
        memoDao.getAllMemos(examMode)

    suspend fun getMemoById(id: Long): Memo? = memoDao.getMemoById(id)

    fun getMemoCount(examMode: String): Flow<Int> = memoDao.getMemoCount(examMode)

    suspend fun insertMemo(memo: Memo): Long = memoDao.insertMemo(memo)

    suspend fun updateMemo(memo: Memo) = memoDao.updateMemo(memo.copy(updatedAt = System.currentTimeMillis()))

    suspend fun deleteMemo(memo: Memo) = memoDao.deleteMemo(memo)

    suspend fun togglePin(id: Long, isPinned: Boolean) = memoDao.updatePinStatus(id, isPinned)
}
