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

class SlateViewModel(
    private val repository: VegetableRepository = VegetableRepositoryImpl()
) : ViewModel() {

    private val _slateVegetables = MutableStateFlow<List<Vegetable>>(emptyList())
    val slateVegetables: StateFlow<List<Vegetable>> = _slateVegetables.asStateFlow()

    init {
        fetchSlateData()
    }

    private fun fetchSlateData() {
        viewModelScope.launch {
            repository.getVegetables().collect { list ->
                _slateVegetables.value = list
            }
        }
    }
}
