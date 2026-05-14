package com.jenugumpu.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "batch_records")
data class BatchEntity(
    @PrimaryKey
    val batchId: String,
    val harvestDate: String,
    val location: String,
    val quantityKg: Double,
    val grade: String,
    val createdAt: Long = System.currentTimeMillis()
)
