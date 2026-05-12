package com.example.santepriceindex.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import kotlin.random.Random

@Composable
fun TrendChart(
    trend: String,
    modifier: Modifier = Modifier
) {
    val points = remember(trend) {
        val random = Random(trend.hashCode())
        val basePoints = FloatArray(7) { random.nextFloat() * 10f }
        
        when (trend) {
            "UP" -> {
                for (i in 0..6) basePoints[i] += i * 2f
            }
            "DOWN" -> {
                for (i in 0..6) basePoints[i] += (6 - i) * 2f
            }
            else -> {
                for (i in 0..6) basePoints[i] = 5f + (random.nextFloat() * 2f - 1f)
            }
        }
        basePoints
    }

    val lineColor = when (trend) {
        "UP" -> Color(0xFFD32F2F)
        "DOWN" -> Color(0xFF388E3C)
        else -> Color(0xFFF57C00)
    }

    Canvas(modifier = modifier) {
        val width = size.width
        val height = size.height
        
        val maxPoint = points.maxOrNull() ?: 10f
        val minPoint = points.minOrNull() ?: 0f
        val range = (maxPoint - minPoint).coerceAtLeast(1f)
        
        val xStep = width / 6f
        
        val path = Path()
        
        points.forEachIndexed { index, point ->
            val normalizedY = 1f - ((point - minPoint) / range)
            val x = index * xStep
            val y = normalizedY * height * 0.8f + height * 0.1f
            
            if (index == 0) {
                path.moveTo(x, y)
            } else {
                path.lineTo(x, y)
            }
        }
        
        drawPath(
            path = path,
            color = lineColor,
            style = Stroke(
                width = 2.dp.toPx(),
                cap = StrokeCap.Round,
                join = StrokeJoin.Round
            )
        )
    }
}
