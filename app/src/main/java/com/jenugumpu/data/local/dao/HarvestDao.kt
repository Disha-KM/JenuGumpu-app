package com.jenugumpu.data.local.dao

import androidx.room.*
import com.jenugumpu.data.local.entity.HarvestEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface HarvestDao {
    @Query("SELECT * FROM harvest_log ORDER BY createdAt DESC")
    fun getAllHarvests(): Flow<List<HarvestEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHarvest(harvest: HarvestEntity)

    @Delete
    suspend fun deleteHarvest(harvest: HarvestEntity)

    @Query("SELECT SUM(quantityKg) FROM harvest_log")
    fun getTotalStock(): Flow<Double?>

    @Query("SELECT COUNT(*) FROM harvest_log")
    fun getHarvestCount(): Flow<Int>
}
