package com.jenugumpu.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "harvest_log")
data class HarvestEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val date: String,
    val location: String,
    val quantityKg: Double,
    val createdAt: Long = System.currentTimeMillis()
)
