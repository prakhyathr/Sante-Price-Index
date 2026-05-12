package com.example.santepriceindex.data.model

data class Vegetable(
    val id: String = "",
    val name: String = "",
    val emoji: String = "",
    val price: Int = 0, // The screenshot uses integer prices
    val trend: String = "STABLE", // "UP", "DOWN", or "STABLE"
    val percentChange: Int = 0, // e.g. 12 for 12%
    val category: String = "vegetable", // "vegetable" or "fruit"
    val imageUrl: String = "" // URL to real image
)
