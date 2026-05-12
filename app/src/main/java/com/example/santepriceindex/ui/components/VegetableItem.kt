package com.example.santepriceindex.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.HorizontalRule
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import coil.compose.AsyncImage
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.santepriceindex.data.model.Vegetable

@Composable
fun VegetableItem(vegetable: Vegetable) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        shape = RoundedCornerShape(20.dp), // More rounded corners like Figma
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Icon Square
            val iconBgColor = when (vegetable.id) {
                "1" -> Color(0xFFFDE8E8) // Tomato pink
                "2" -> Color(0xFFE8F5E9) // Potato green-ish
                "3" -> Color(0xFFFFF3E0) // Onion orange-ish
                "4" -> Color(0xFFF3E5F5) // Brinjal purple-ish
                "5" -> Color(0xFFFFF3E0)
                else -> Color(0xFFF1F8E9)
            }
            
            val emojiFallback = @Composable {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .background(color = iconBgColor, shape = RoundedCornerShape(16.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = vegetable.emoji, fontSize = 28.sp)
                }
            }

            if (vegetable.imageUrl.isNotBlank()) {
                coil.compose.SubcomposeAsyncImage(
                    model = vegetable.imageUrl,
                    contentDescription = vegetable.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(56.dp)
                        .clip(RoundedCornerShape(16.dp)),
                    loading = {
                        Box(modifier = Modifier.fillMaxSize().shimmerEffect())
                    },
                    error = {
                        emojiFallback()
                    }
                )
            } else {
                emojiFallback()
            }
            
            Spacer(modifier = Modifier.width(16.dp))
            
            // Name Column
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = vegetable.name,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF212121)
                )
                Spacer(modifier = Modifier.height(8.dp))
                TrendChart(
                    trend = vegetable.trend,
                    modifier = Modifier.height(24.dp).width(60.dp)
                )
            }
            
            // Price Column
            Column(horizontalAlignment = Alignment.End) {
                Row(verticalAlignment = Alignment.Bottom) {
                    Text(
                        text = "₹${vegetable.price}",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF212121)
                    )
                    Text(
                        text = "/kg",
                        fontSize = 12.sp,
                        color = Color.Gray,
                        modifier = Modifier.padding(bottom = 2.dp)
                    )
                }
                
                Spacer(modifier = Modifier.height(4.dp))
                
                // Trend Pill
                val (pillBgColor, textColor, icon) = when (vegetable.trend) {
                    "UP" -> Triple(Color(0xFFFDE8E8), Color(0xFFD32F2F), Icons.Default.ArrowUpward)
                    "DOWN" -> Triple(Color(0xFFE8F5E9), Color(0xFF388E3C), Icons.Default.ArrowDownward)
                    else -> Triple(Color(0xFFFFF3E0), Color(0xFFF57C00), Icons.Default.HorizontalRule)
                }
                
                val trendText = if (vegetable.trend == "STABLE") "Stable" else "${vegetable.percentChange}%"
                
                Row(
                    modifier = Modifier
                        .background(color = pillBgColor, shape = RoundedCornerShape(12.dp))
                        .padding(horizontal = 8.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = textColor,
                        modifier = Modifier.size(12.dp)
                    )
                    Spacer(modifier = Modifier.width(2.dp))
                    Text(
                        text = trendText,
                        color = textColor,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
