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

class CalculatorViewModel(
    private val repository: VegetableRepository = VegetableRepositoryImpl()
) : ViewModel() {

    private val _vegetables = MutableStateFlow<List<Vegetable>>(emptyList())
    val vegetables: StateFlow<List<Vegetable>> = _vegetables.asStateFlow()

    private val _selectedVegetable = MutableStateFlow<Vegetable?>(null)
    val selectedVegetable: StateFlow<Vegetable?> = _selectedVegetable.asStateFlow()

    private val _transportCost = MutableStateFlow("2") // Default to 2
    val transportCost: StateFlow<String> = _transportCost.asStateFlow()

    private val _margin = MutableStateFlow(0.20f) // 20% default
    val margin: StateFlow<Float> = _margin.asStateFlow()

    private val _rrp = MutableStateFlow("₹ 0")
    val rrp: StateFlow<String> = _rrp.asStateFlow()

    init {
        viewModelScope.launch {
            repository.getVegetables().collect { list ->
                _vegetables.value = list
                
                if (list.isNotEmpty()) {
                    if (_selectedVegetable.value == null) {
                        // Set initial selection
                        _selectedVegetable.value = list.first()
                        calculateRrp()
                    } else {
                        // If Firebase updates, make sure we update the selected vegetable's price
                        val updatedVeg = list.find { it.id == _selectedVegetable.value?.id }
                        if (updatedVeg != null) {
                            _selectedVegetable.value = updatedVeg
                            calculateRrp()
                        }
                    }
                }
            }
        }
    }

    fun onVegetableSelected(vegetable: Vegetable) {
        _selectedVegetable.value = vegetable
        calculateRrp()
    }

    fun onTransportCostChanged(cost: String) {
        _transportCost.value = cost
        calculateRrp()
    }

    fun onMarginChanged(marginValue: Float) {
        _margin.value = marginValue
        calculateRrp()
    }

    private fun calculateRrp() {
        val mandi = _selectedVegetable.value?.price?.toDouble() ?: 0.0
        val transport = _transportCost.value.toDoubleOrNull() ?: 0.0
        val marginPercentage = _margin.value

        if (marginPercentage >= 1.0f) {
            _rrp.value = "Error"
            return
        }
        
        val rrpValue = (mandi + transport) / (1.0 - marginPercentage)
        if (rrpValue.isNaN() || rrpValue.isInfinite()) {
            _rrp.value = "₹ 0"
        } else {
            // Display as rounded integer like in Figma
            _rrp.value = "₹${kotlin.math.round(rrpValue).toInt()}"
        }
    }
}
