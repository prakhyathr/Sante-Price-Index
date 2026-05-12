package com.example.santepriceindex.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.santepriceindex.data.model.Vegetable
import com.example.santepriceindex.data.repository.VegetableRepository
import com.example.santepriceindex.data.repository.VegetableRepositoryImpl
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PriceWatchViewModel(
    private val repository: VegetableRepository = VegetableRepositoryImpl() // Defaulting for simplicity
) : ViewModel() {

    private val _vegetables = MutableStateFlow<List<Vegetable>>(emptyList())
    val vegetables: StateFlow<List<Vegetable>> = _vegetables.asStateFlow()

    private val _isOffline = MutableStateFlow(false)
    val isOffline: StateFlow<Boolean> = _isOffline.asStateFlow()

    private val _lastUpdated = MutableStateFlow("Fetching...")
    val lastUpdated: StateFlow<String> = _lastUpdated.asStateFlow()

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing: StateFlow<Boolean> = _isRefreshing.asStateFlow()

    init {
        fetchVegetables()
    }

    fun refresh() {
        viewModelScope.launch {
            _isRefreshing.value = true
            kotlinx.coroutines.delay(800) // Simulate network delay
            _isRefreshing.value = false
        }
    }

    private fun fetchVegetables() {
        viewModelScope.launch {
            repository.getVegetables().collect { list ->
                _vegetables.value = list
                if (list.isNotEmpty()) {
                    _isLoading.value = false
                }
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
