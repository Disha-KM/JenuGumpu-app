package com.jenugumpu.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jenugumpu.data.local.entity.BatchEntity
import com.jenugumpu.data.repository.BatchRepository
import com.jenugumpu.utils.BatchIdGenerator
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BatchViewModel @Inject constructor(
    private val repository: BatchRepository
) : ViewModel() {

    val batches: StateFlow<List<BatchEntity>> = repository.getAllBatches()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun createBatch(harvestDate: String, location: String, quantityKg: Double, grade: String) {
        viewModelScope.launch {
            repository.addBatch(
                BatchEntity(
                    batchId = BatchIdGenerator.generate(),
                    harvestDate = harvestDate,
                    location = location,
                    quantityKg = quantityKg,
                    grade = grade
                )
            )
        }
    }

    fun deleteBatch(batch: BatchEntity) {
        viewModelScope.launch {
            repository.deleteBatch(batch)
        }
    }
}
