package com.ksheerasagara.ui.screen.analytics

import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Canvas
import android.net.Uri
import android.view.View
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import com.ksheerasagara.ui.component.SimplePieChart
import com.ksheerasagara.ui.theme.KsheeraSagaraTheme
import java.io.File
import java.io.FileOutputStream

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnalyticsScreen(
    viewModel: AnalyticsViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()
    val context = LocalContext.current
    val view = LocalView.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Herd Analysis") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { captureAndShare(context, view) }) {
                        Icon(Icons.Rounded.Share, contentDescription = "Share Summary")
                    }
                }
            )
        },
        modifier = modifier
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Text("Expense Distribution", style = MaterialTheme.typography.titleMedium)
                ElevatedCard(modifier = Modifier.fillMaxWidth()) {
                    SimplePieChart(data = uiState.expenseDistribution)
                }
            }
            
            item {
                Text("Overall Efficiency", style = MaterialTheme.typography.titleMedium)
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Average Profit per Liter", style = MaterialTheme.typography.labelMedium)
                        Text(
                            "₹${"%.2f".format(uiState.overallProfitPerLiter)}",
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            item {
                Text("Cow Performance (Ranked by Profit)", style = MaterialTheme.typography.titleMedium)
            }

            items(uiState.cowAnalytics) { stats ->
                CowPerformanceCard(stats)
            }
        }
    }
}

@Composable
fun CowPerformanceCard(stats: CowAnalytics) {
    OutlinedCard(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = stats.name, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Text(
                    text = "₹${"%.0f".format(stats.netProfit)}",
                    style = MaterialTheme.typography.titleLarge,
                    color = if (stats.netProfit >= 0) Color(0xFF2E7D32) else MaterialTheme.colorScheme.error
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                MetricSmall(label = "Liters", value = "%.1f".format(stats.totalLiters))
                MetricSmall(label = "Inc", value = "₹%.0f".format(stats.totalIncome))
                MetricSmall(label = "Exp", value = "₹%.0f".format(stats.totalExpense))
                MetricSmall(label = "Profit/L", value = "₹%.1f".format(stats.profitPerLiter))
            }
        }
    }
}

@Composable
fun MetricSmall(label: String, value: String) {
    Column {
        Text(text = label, style = MaterialTheme.typography.labelSmall)
        Text(text = value, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold)
    }
}

// Simple capture and share logic
fun captureAndShare(context: Context, view: View) {
    val bitmap = Bitmap.createBitmap(view.width, view.height, Bitmap.Config.ARGB_8888)
    val canvas = Canvas(bitmap)
    view.draw(canvas)

    val cachePath = File(context.cacheDir, "images")
    cachePath.mkdirs()
    val stream = FileOutputStream("$cachePath/summary.png")
    bitmap.compress(Bitmap.CompressFormat.PNG, 100, stream)
    stream.close()

    val imagePath = File(context.cacheDir, "images/summary.png")
    val contentUri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", imagePath)

    if (contentUri != null) {
        val shareIntent = Intent().apply {
            action = Intent.ACTION_SEND
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            setDataAndType(contentUri, context.contentResolver.getType(contentUri))
            putExtra(Intent.EXTRA_STREAM, contentUri)
        }
        context.startActivity(Intent.createChooser(shareIntent, "Share Monthly Summary"))
    }
}
