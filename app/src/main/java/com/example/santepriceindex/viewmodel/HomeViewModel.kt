package com.example.santepriceindex.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.santepriceindex.data.repository.VegetableRepository
import com.example.santepriceindex.data.repository.VegetableRepositoryImpl
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeViewModel(
    private val repository: VegetableRepository = VegetableRepositoryImpl()
) : ViewModel() {

    private val _risingCount = MutableStateFlow(0)
    val risingCount: StateFlow<Int> = _risingCount.asStateFlow()

    private val _fallingCount = MutableStateFlow(0)
    val fallingCount: StateFlow<Int> = _fallingCount.asStateFlow()

    private val _stableCount = MutableStateFlow(0)
    val stableCount: StateFlow<Int> = _stableCount.asStateFlow()

    private val _totalItems = MutableStateFlow(0)
    val totalItems: StateFlow<Int> = _totalItems.asStateFlow()

    private val _isOffline = MutableStateFlow(false)
    val isOffline: StateFlow<Boolean> = _isOffline.asStateFlow()

    private val _lastUpdated = MutableStateFlow("Fetching...")
    val lastUpdated: StateFlow<String> = _lastUpdated.asStateFlow()

    init {
        viewModelScope.launch {
            repository.getVegetables().collect { list ->
                _totalItems.value = list.size
                _risingCount.value = list.count { it.trend == "UP" }
                _fallingCount.value = list.count { it.trend == "DOWN" }
                _stableCount.value = list.count { it.trend == "STABLE" }
            }
        }
        
        viewModelScope.launch {
            repository.isOffline.collect { _isOffline.value = it }
        }

        viewModelScope.launch {
            repository.lastUpdated.collect { _lastUpdated.value = it }
        }
    }
}
