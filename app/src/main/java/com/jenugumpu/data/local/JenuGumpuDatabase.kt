package com.jenugumpu.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.jenugumpu.data.local.dao.BatchDao
import com.jenugumpu.data.local.dao.HarvestDao
import com.jenugumpu.data.local.entity.BatchEntity
import com.jenugumpu.data.local.entity.HarvestEntity

@Database(
    entities = [HarvestEntity::class, BatchEntity::class],
    version = 1,
    exportSchema = false
)
abstract class JenuGumpuDatabase : RoomDatabase() {
    abstract fun harvestDao(): HarvestDao
    abstract fun batchDao(): BatchDao
}
