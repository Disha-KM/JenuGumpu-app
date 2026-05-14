package com.jenugumpu.data.local.dao

import androidx.room.*
import com.jenugumpu.data.local.entity.BatchEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface BatchDao {
    @Query("SELECT * FROM batch_records ORDER BY createdAt DESC")
    fun getAllBatches(): Flow<List<BatchEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBatch(batch: BatchEntity)

    @Delete
    suspend fun deleteBatch(batch: BatchEntity)

    @Query("SELECT COUNT(*) FROM batch_records")
    fun getBatchCount(): Flow<Int>
}
