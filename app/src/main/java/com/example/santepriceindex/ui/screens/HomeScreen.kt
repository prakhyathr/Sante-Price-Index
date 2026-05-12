package com.example.santepriceindex.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingDown
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.santepriceindex.viewmodel.HomeViewModel
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: HomeViewModel = viewModel()
) {
    val rising by viewModel.risingCount.collectAsState()
    val falling by viewModel.fallingCount.collectAsState()
    val stable by viewModel.stableCount.collectAsState()
    val total by viewModel.totalItems.collectAsState()
    val isOffline by viewModel.isOffline.collectAsState()
    val lastUpdated by viewModel.lastUpdated.collectAsState()

    val backgroundColor = Color(0xFFF8F9FA)

    Scaffold(
        containerColor = backgroundColor
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            // Dark Green Header
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = Color(0xFF2E7D32),
                        shape = RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp)
                    )
                    .padding(24.dp)
            ) {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Wifi, contentDescription = null, tint = Color(0xFFC8E6C9), modifier = Modifier.size(14.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("LIVE DATA", color = Color(0xFFC8E6C9), fontSize = 10.sp, fontWeight = FontWeight.Bold)
                        }
                        Row {
                            IconButton(
                                onClick = { },
                                modifier = Modifier.background(Color(0x33FFFFFF), CircleShape).size(36.dp)
                            ) {
                                Icon(Icons.Default.Notifications, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            IconButton(
                                onClick = { },
                                modifier = Modifier.background(Color(0x33FFFFFF), CircleShape).size(36.dp)
                            ) {
                                Icon(Icons.Default.Settings, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
                            }
                        }
                    }
                    
                    Text(
                        text = "Sante-Price Index",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White,
                        modifier = Modifier.padding(top = 8.dp, bottom = 24.dp)
                    )
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text("TODAY", color = Color(0xFFC8E6C9), fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            val currentDate = SimpleDateFormat("EEE, d MMM yyyy", Locale.getDefault()).format(Date())
                            Text(currentDate, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text("UPDATED", color = Color(0xFFC8E6C9), fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            Text(lastUpdated, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
            
            if (isOffline) {
                Box(
                    modifier = Modifier.fillMaxWidth().background(Color(0xFFFF9800)).padding(8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Offline Mode - Showing Cached Prices", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }
            
            // Stat row
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 24.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                StatBox(Color(0xFFFDE8E8), Color(0xFFD32F2F), Icons.AutoMirrored.Filled.TrendingUp, rising.toString(), "Rising")
                StatBox(Color(0xFFE8F5E9), Color(0xFF388E3C), Icons.AutoMirrored.Filled.TrendingDown, falling.toString(), "Falling")
                StatBox(Color(0xFFFFF3E0), Color(0xFFF57C00), Icons.Default.Remove, stable.toString(), "Stable")
                StatBox(Color(0xFFE3F2FD), Color(0xFF1976D2), Icons.Default.LocalOffer, total.toString(), "Items")
            }
            
            Text(
                text = "QUICK ACCESS",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Gray,
                modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 12.dp)
            )
            
            // Price Watch Card
            Card(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp).clickable { navController.navigate("price_watch") },
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier.size(56.dp).background(Color(0xFF4CAF50), RoundedCornerShape(16.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.LocalOffer, contentDescription = null, tint = Color.White)
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Price Watch", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                        Text("$total items • Live mandi rates", fontSize = 12.sp, color = Color.Gray)
                    }
                    Box(
                        modifier = Modifier.background(Color(0xFFE8F5E9), RoundedCornerShape(8.dp)).padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text("LIVE", color = Color(0xFF388E3C), fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            // Calculator Card
            Card(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp).clickable { navController.navigate("calculator") },
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE65100)) // Deep orange
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier.size(56.dp).background(Color(0x33FFFFFF), RoundedCornerShape(16.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Calculate, contentDescription = null, tint = Color.White)
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Profit Calculator", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White)
                        Text("Set margin & costs", fontSize = 12.sp, color = Color(0xFFFFCC80))
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            
            // Price Board
            Card(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp).clickable { navController.navigate("slate") },
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF121212)) // Almost black
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier.size(56.dp).background(Color.Transparent, RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.DesktopWindows, contentDescription = null, tint = Color(0xFFFFD700), modifier = Modifier.size(32.dp))
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Price Board", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFFFFD700))
                        Text("Slate mode • Large display for customers", fontSize = 12.sp, color = Color.Gray)
                    }
                    Box(
                        modifier = Modifier.background(Color(0xFF333333), CircleShape).padding(8.dp)
                    ) {
                        Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFFFD700), modifier = Modifier.size(16.dp))
                    }
                }
            }
        }
    }
}

@Composable
fun StatBox(bgColor: Color, contentColor: Color, icon: ImageVector, number: String, label: String) {
    Box(
        modifier = Modifier
            .background(bgColor, RoundedCornerShape(12.dp))
            .padding(12.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(icon, contentDescription = null, tint = contentColor, modifier = Modifier.size(16.dp))
            Text(number, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = contentColor, modifier = Modifier.padding(vertical = 4.dp))
            Text(label, fontSize = 10.sp, color = Color.DarkGray)
        }
    }
}
