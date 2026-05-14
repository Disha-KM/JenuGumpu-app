package com.jenugumpu.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jenugumpu.data.local.entity.HarvestEntity
import com.jenugumpu.data.repository.HarvestRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HarvestViewModel @Inject constructor(
    private val repository: HarvestRepository
) : ViewModel() {

    val harvests: StateFlow<List<HarvestEntity>> = repository.getAllHarvests()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val totalStock: StateFlow<Double?> = repository.getTotalStock()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    fun addHarvest(date: String, location: String, quantityKg: Double) {
        viewModelScope.launch {
            repository.addHarvest(
                HarvestEntity(
                    date = date,
                    location = location,
                    quantityKg = quantityKg
                )
            )
        }
    }

    fun deleteHarvest(harvest: HarvestEntity) {
        viewModelScope.launch {
            repository.deleteHarvest(harvest)
        }
    }
}
