package com.jenugumpu.data.repository

import com.jenugumpu.data.local.dao.BatchDao
import com.jenugumpu.data.local.entity.BatchEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class BatchRepository @Inject constructor(
    private val batchDao: BatchDao
) {
    fun getAllBatches(): Flow<List<BatchEntity>> = batchDao.getAllBatches()

    suspend fun addBatch(batch: BatchEntity) = batchDao.insertBatch(batch)

    suspend fun deleteBatch(batch: BatchEntity) = batchDao.deleteBatch(batch)

    fun getBatchCount(): Flow<Int> = batchDao.getBatchCount()
}
