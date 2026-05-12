package com.example.santepriceindex.data.repository

import android.util.Log
import com.example.santepriceindex.data.model.Vegetable
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.MetadataChanges
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class VegetableRepositoryImpl : VegetableRepository {
    
    private val firestore = FirebaseFirestore.getInstance()
    private val collectionName = "vegetables"

    private val _isOffline = MutableStateFlow(false)
    override val isOffline: Flow<Boolean> = _isOffline.asStateFlow()

    private val _lastUpdated = MutableStateFlow("Fetching...")
    override val lastUpdated: Flow<String> = _lastUpdated.asStateFlow()

    init {
        seedDatabaseIfNeeded()
    }

    override fun getVegetables(): Flow<List<Vegetable>> = callbackFlow {
        val subscription = firestore.collection(collectionName)
            .addSnapshotListener(MetadataChanges.INCLUDE) { snapshot, error ->
                if (error != null) {
                    Log.e("VegetableRepository", "Listen failed.", error)
                    trySend(emptyList())
                    return@addSnapshotListener
                }

                if (snapshot != null) {
                    val isCache = snapshot.metadata.isFromCache
                    _isOffline.value = isCache
                    
                    if (!isCache) {
                        _lastUpdated.value = SimpleDateFormat("h:mm a", Locale.getDefault()).format(Date())
                    } else if (_lastUpdated.value == "Fetching...") {
                        _lastUpdated.value = "Offline Cache"
                    }

                    val items = snapshot.documents.mapNotNull { it.toObject(Vegetable::class.java) }
                    
                    // Maintain stable sorting, sort by id numerically
                    val sortedItems = items.sortedBy { it.id.toIntOrNull() ?: 999 }
                    trySend(sortedItems)
                } else {
                    trySend(emptyList())
                }
            }

        awaitClose { subscription.remove() }
    }

    private fun seedDatabaseIfNeeded() {
        firestore.collection(collectionName).limit(1).get().addOnSuccessListener { snapshot ->
            if (snapshot.isEmpty) {
                Log.d("VegetableRepository", "Database is empty. Seeding 30+ items...")
                seedInitialData()
            }
        }.addOnFailureListener {
            Log.e("VegetableRepository", "Failed to check if seeding is needed", it)
        }
    }

    private fun seedInitialData() {
        val initialData = listOf(
            Vegetable("1", "Tomato", "🍅", 18, "UP", 12, "vegetable", "https://placehold.co/150x150/FDE8E8/D32F2F?text=Tomato"),
            Vegetable("2", "Potato", "🥔", 22, "DOWN", 8, "vegetable", "https://placehold.co/150x150/E8F5E9/388E3C?text=Potato"),
            Vegetable("3", "Onion", "🧅", 35, "UP", 15, "vegetable", "https://placehold.co/150x150/FFF3E0/F57C00?text=Onion"),
            Vegetable("4", "Brinjal", "🍆", 25, "STABLE", 0, "vegetable", "https://placehold.co/150x150/F3E5F5/7B1FA2?text=Brinjal"),
            Vegetable("5", "Carrot", "🥕", 40, "UP", 5, "vegetable", "https://placehold.co/150x150/FFF3E0/F57C00?text=Carrot"),
            Vegetable("6", "Cabbage", "🥬", 30, "DOWN", 3, "vegetable", "https://placehold.co/150x150/E8F5E9/388E3C?text=Cabbage"),
            Vegetable("7", "Cauliflower", "🥦", 45, "UP", 10, "vegetable", "https://placehold.co/150x150/F1F8E9/558B2F?text=Cauliflower"),
            Vegetable("8", "Capsicum", "🫑", 60, "STABLE", 0, "vegetable", "https://placehold.co/150x150/E8F5E9/388E3C?text=Capsicum"),
            Vegetable("9", "Spinach", "🥬", 20, "DOWN", 15, "vegetable", "https://placehold.co/150x150/E8F5E9/388E3C?text=Spinach"),
            Vegetable("10", "Apple", "🍎", 120, "UP", 5, "fruit", "https://placehold.co/150x150/FDE8E8/D32F2F?text=Apple"),
            Vegetable("11", "Banana", "🍌", 40, "STABLE", 0, "fruit", "https://placehold.co/150x150/FFF9C4/FBC02D?text=Banana"),
            Vegetable("12", "Orange", "🍊", 80, "DOWN", 10, "fruit", "https://placehold.co/150x150/FFF3E0/F57C00?text=Orange"),
            Vegetable("13", "Mango", "🥭", 150, "UP", 20, "fruit", "https://placehold.co/150x150/FFF9C4/FBC02D?text=Mango"),
            Vegetable("14", "Grapes", "🍇", 90, "DOWN", 5, "fruit", "https://placehold.co/150x150/F3E5F5/7B1FA2?text=Grapes"),
            Vegetable("15", "Watermelon", "🍉", 30, "STABLE", 0, "fruit", "https://placehold.co/150x150/FDE8E8/D32F2F?text=Watermelon"),
            Vegetable("16", "Green Peas", "🫛", 60, "DOWN", 5, "vegetable", "https://placehold.co/150x150/E8F5E9/388E3C?text=Peas"),
            Vegetable("17", "Lady Finger", "🥒", 45, "UP", 8, "vegetable", "https://placehold.co/150x150/E8F5E9/388E3C?text=Lady+Finger"),
            Vegetable("18", "Bitter Gourd", "🥒", 35, "STABLE", 0, "vegetable", "https://placehold.co/150x150/E8F5E9/388E3C?text=Bitter+Gourd"),
            Vegetable("19", "Bottle Gourd", "🥒", 20, "DOWN", 2, "vegetable", "https://placehold.co/150x150/E8F5E9/388E3C?text=Bottle+Gourd"),
            Vegetable("20", "Radish", "🥕", 25, "STABLE", 0, "vegetable", "https://placehold.co/150x150/ECEFF1/455A64?text=Radish"),
            Vegetable("21", "Cucumber", "🥒", 30, "UP", 5, "vegetable", "https://placehold.co/150x150/E8F5E9/388E3C?text=Cucumber"),
            Vegetable("22", "Pumpkin", "🎃", 25, "DOWN", 3, "vegetable", "https://placehold.co/150x150/FFF3E0/F57C00?text=Pumpkin"),
            Vegetable("23", "Drumstick", "🥖", 50, "UP", 10, "vegetable", "https://placehold.co/150x150/E8F5E9/388E3C?text=Drumstick"),
            Vegetable("24", "Ridge Gourd", "🥒", 40, "STABLE", 0, "vegetable", "https://placehold.co/150x150/E8F5E9/388E3C?text=Ridge+Gourd"),
            Vegetable("25", "Beetroot", "🍠", 35, "UP", 4, "vegetable", "https://placehold.co/150x150/FCE4EC/C2185B?text=Beetroot"),
            Vegetable("26", "Garlic", "🧄", 120, "UP", 15, "vegetable", "https://placehold.co/150x150/ECEFF1/455A64?text=Garlic"),
            Vegetable("27", "Ginger", "🫚", 80, "DOWN", 5, "vegetable", "https://placehold.co/150x150/FFF3E0/F57C00?text=Ginger"),
            Vegetable("28", "Green Chilli", "🌶️", 60, "STABLE", 0, "vegetable", "https://placehold.co/150x150/E8F5E9/388E3C?text=Chilli"),
            Vegetable("29", "Lemon", "🍋", 50, "UP", 12, "vegetable", "https://placehold.co/150x150/FFF9C4/FBC02D?text=Lemon"),
            Vegetable("30", "Papaya", "🍈", 40, "DOWN", 5, "fruit", "https://placehold.co/150x150/FFF3E0/F57C00?text=Papaya"),
            Vegetable("31", "Pomegranate", "🍎", 150, "UP", 20, "fruit", "https://placehold.co/150x150/FDE8E8/D32F2F?text=Pomegranate"),
            Vegetable("32", "Pineapple", "🍍", 60, "STABLE", 0, "fruit", "https://placehold.co/150x150/FFF9C4/FBC02D?text=Pineapple"),
            Vegetable("33", "Guava", "🍏", 50, "UP", 8, "fruit", "https://placehold.co/150x150/F1F8E9/558B2F?text=Guava"),
            Vegetable("34", "Sapota", "🥔", 45, "DOWN", 5, "fruit", "https://placehold.co/150x150/EFEBE9/5D4037?text=Sapota"),
            Vegetable("35", "Sweet Lime", "🍋", 55, "STABLE", 0, "fruit", "https://placehold.co/150x150/F1F8E9/558B2F?text=Sweet+Lime"),
            Vegetable("36", "Custard Apple", "🍏", 80, "UP", 10, "fruit", "https://placehold.co/150x150/F1F8E9/558B2F?text=Custard+Apple"),
            Vegetable("37", "Jackfruit", "🍈", 40, "DOWN", 5, "fruit", "https://placehold.co/150x150/FFF9C4/FBC02D?text=Jackfruit"),
            Vegetable("38", "Strawberries", "🍓", 200, "UP", 30, "fruit", "https://placehold.co/150x150/FDE8E8/D32F2F?text=Strawberries")
        )

        initialData.forEach { item ->
            firestore.collection(collectionName).document(item.id).set(item)
                .addOnSuccessListener {
                    Log.d("VegetableRepository", "Seeded item: ${item.name}")
                }
                .addOnFailureListener { e ->
                    Log.e("VegetableRepository", "Error seeding item: ${item.name}", e)
                }
        }
    }
}
