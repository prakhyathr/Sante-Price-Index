package com.example.santepriceindex.data.repository

import com.example.santepriceindex.data.model.Vegetable
import kotlinx.coroutines.flow.Flow

interface VegetableRepository {
    val isOffline: Flow<Boolean>
    val lastUpdated: Flow<String>
    fun getVegetables(): Flow<List<Vegetable>>
}
