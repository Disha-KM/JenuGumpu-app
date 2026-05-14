package com.jenugumpu.data.repository

import com.jenugumpu.data.local.dao.HarvestDao
import com.jenugumpu.data.local.entity.HarvestEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class HarvestRepository @Inject constructor(
    private val harvestDao: HarvestDao
) {
    fun getAllHarvests(): Flow<List<HarvestEntity>> = harvestDao.getAllHarvests()

    suspend fun addHarvest(harvest: HarvestEntity) = harvestDao.insertHarvest(harvest)

    suspend fun deleteHarvest(harvest: HarvestEntity) = harvestDao.deleteHarvest(harvest)

    fun getTotalStock(): Flow<Double?> = harvestDao.getTotalStock()

    fun getHarvestCount(): Flow<Int> = harvestDao.getHarvestCount()
}
