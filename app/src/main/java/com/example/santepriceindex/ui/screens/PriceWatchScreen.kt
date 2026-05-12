package com.example.santepriceindex.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.foundation.clickable
import androidx.compose.foundation.lazy.LazyRow
import com.example.santepriceindex.ui.components.VegetableItem
import com.example.santepriceindex.ui.components.VegetableItemShimmer
import com.example.santepriceindex.viewmodel.PriceWatchViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PriceWatchScreen(
    navController: NavController,
    viewModel: PriceWatchViewModel = viewModel()
) {
    val vegetables by viewModel.vegetables.collectAsState()
    val isOffline by viewModel.isOffline.collectAsState()
    val lastUpdated by viewModel.lastUpdated.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val isRefreshing by viewModel.isRefreshing.collectAsState()
    
    var searchQuery by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableStateOf("All") }
    
    // Background color based on Figma
    val backgroundColor = Color(0xFFF8F9FA)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(top = 16.dp, start = 16.dp, end = 16.dp)
    ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = { navController.popBackStack() },
                    modifier = Modifier
                        .background(color = Color(0xFFEEEEEE), shape = CircleShape)
                        .size(48.dp)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack, 
                        contentDescription = "Back",
                        tint = Color.Black
                    )
                }
                
                Spacer(modifier = Modifier.width(16.dp))
                
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Price Watch",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.Black
                    )
                    Text(
                        text = "Mandi wholesale rates today",
                        fontSize = 14.sp,
                        color = Color.Gray
                    )
                }
                
                // Time badge
                Row(
                    modifier = Modifier
                        .background(color = Color(0xFFE8F5E9), shape = RoundedCornerShape(12.dp))
                        .padding(horizontal = 8.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Schedule,
                        contentDescription = "Time",
                        tint = Color(0xFF388E3C),
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = lastUpdated,
                        color = Color(0xFF388E3C),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            
            if (isOffline) {
                Spacer(modifier = Modifier.height(8.dp))
                Box(
                    modifier = Modifier.fillMaxWidth().background(Color(0xFFFF9800), RoundedCornerShape(8.dp)).padding(8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Offline Mode - Showing Cached Prices", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Search Bar
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = { Text("Search vegetable...", color = Color.Gray) },
                leadingIcon = { 
                    Icon(Icons.Default.Search, contentDescription = "Search", tint = Color.Gray) 
                },
                keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(
                    imeAction = androidx.compose.ui.text.input.ImeAction.Search
                ),
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFFF0F0F0),
                    unfocusedContainerColor = Color(0xFFF0F0F0),
                    disabledContainerColor = Color(0xFFF0F0F0),
                    focusedBorderColor = Color.Transparent,
                    unfocusedBorderColor = Color.Transparent,
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black,
                    cursorColor = Color.Black
                )
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Filter Chips
            val filters = listOf("All", "Vegetables", "Fruits", "Rising ↑", "Falling ↓", "Stable")
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(filters) { filter ->
                    val isSelected = selectedFilter == filter
                    FilterChipCustom(
                        text = filter,
                        isSelected = isSelected,
                        bgColor = if (isSelected) Color(0xFF2E7D32) else Color(0xFFF0F0F0),
                        textColor = if (isSelected) Color.White else Color.DarkGray,
                        onClick = { selectedFilter = filter }
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Vegetable List
            val filteredVegetables = vegetables.filter { 
                val matchesSearch = it.name.contains(searchQuery, ignoreCase = true)
                val matchesFilter = when (selectedFilter) {
                    "Vegetables" -> it.category == "vegetable"
                    "Fruits" -> it.category == "fruit"
                    "Rising ↑" -> it.trend == "UP"
                    "Falling ↓" -> it.trend == "DOWN"
                    "Stable" -> it.trend == "STABLE"
                    else -> true // "All"
                }
                matchesSearch && matchesFilter
            }
            
            PullToRefreshBox(
                isRefreshing = isRefreshing,
                onRefresh = { viewModel.refresh() },
                modifier = Modifier.weight(1f)
            ) {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(bottom = 16.dp)
                ) {
                    if (isLoading) {
                        items(8) {
                            VegetableItemShimmer()
                        }
                    } else {
                        items(filteredVegetables) { vegetable ->
                            VegetableItem(vegetable = vegetable)
                        }
                    }
                }
            }
        }
}

@Composable
fun FilterChipCustom(text: String, isSelected: Boolean, bgColor: Color, textColor: Color, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .background(color = bgColor, shape = RoundedCornerShape(16.dp))
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text(
            text = text,
            color = textColor,
            fontSize = 14.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
        )
    }
}
