package com.ksheerasagara.ui.component

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

data class PieChartData(
    val label: String,
    val value: Double,
    val color: Color
)

@Composable
fun SimplePieChart(
    data: List<PieChartData>,
    modifier: Modifier = Modifier
) {
    val total = data.sumOf { it.value }
    if (total <= 0) {
        Box(modifier = modifier, contentAlignment = Alignment.Center) {
            Text("No Data Available")
        }
        return
    }
    
    Row(
        modifier = modifier.padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Canvas(modifier = Modifier.size(120.dp)) {
            var startAngle = -90f
            data.forEach { item ->
                val sweepAngle = (item.value / total).toFloat() * 360f
                drawArc(
                    color = item.color,
                    startAngle = startAngle,
                    sweepAngle = sweepAngle,
                    useCenter = true,
                    size = Size(size.width, size.height)
                )
                startAngle += sweepAngle
            }
        }
        
        Spacer(modifier = Modifier.width(16.dp))
        
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            data.forEach { item ->
                LegendItem(item)
            }
        }
    }
}

@Composable
fun LegendItem(item: PieChartData) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(10.dp)
                .background(item.color, CircleShape)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = "${item.label}: ₹${"%.0f".format(item.value)}",
            style = MaterialTheme.typography.labelSmall
        )
    }
}
