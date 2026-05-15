package com.ksheerasagara.ui.screen.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.TrendingDown
import androidx.compose.material.icons.automirrored.rounded.TrendingUp
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ksheerasagara.ui.theme.KsheeraSagaraTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    viewModel: DashboardViewModel,
    onAddIncome: () -> Unit,
    onAddExpense: () -> Unit,
    onViewAnalytics: () -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { 
                    Text(
                        "Ksheera Sagara", 
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold 
                    ) 
                },
                actions = {
                    FilledTonalIconButton(onClick = onViewAnalytics) {
                        Icon(Icons.Rounded.BarChart, contentDescription = "Analytics")
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    titleContentColor = MaterialTheme.colorScheme.onSurface
                )
            )
        },
        floatingActionButton = {
            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Small + button (Expense)
                ExtendedFloatingActionButton(
                    text = { Text("Add Expense") },
                    icon = { Icon(Icons.Rounded.Add, contentDescription = null) },
                    onClick = onAddExpense,
                    containerColor = MaterialTheme.colorScheme.secondaryContainer,
                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                    expanded = true
                )

                // Big + button (Income)
                ExtendedFloatingActionButton(
                    text = { Text("Add Income", fontSize = 18.sp) },
                    icon = { Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(28.dp)) },
                    onClick = onAddIncome,
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary,
                    expanded = true
                )
            }
        },
        modifier = modifier
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            item {
                ProfitOverviewCard(uiState)
            }
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(), 
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    StatCard(
                        title = "Income",
                        amount = uiState.totalIncome,
                        icon = Icons.AutoMirrored.Rounded.TrendingUp,
                        color = Color(0xFF4CAF50),
                        modifier = Modifier.weight(1f)
                    )
                    StatCard(
                        title = "Expense",
                        amount = uiState.totalExpense,
                        icon = Icons.AutoMirrored.Rounded.TrendingDown,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
            item {
                SecondaryMetricsCard(uiState)
            }
        }
    }
}

@Composable
fun ProfitOverviewCard(uiState: DashboardUiState) {
    val isProfit = uiState.netProfit >= 0
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.extraLarge,
        colors = CardDefaults.elevatedCardColors(
            containerColor = if (isProfit) 
                MaterialTheme.colorScheme.primaryContainer 
            else 
                MaterialTheme.colorScheme.errorContainer
        )
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            Icon(
                imageVector = if (isProfit) Icons.Rounded.AccountBalanceWallet else Icons.Rounded.Warning,
                contentDescription = null,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(24.dp)
                    .size(48.dp)
                    .alpha(0.2f),
                tint = if (isProfit) Color(0xFF1B5E20) else Color(0xFFB71C1C)
            )
            
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.Start
            ) {
                Text(
                    text = if (isProfit) "Your Net Profit" else "Financial Alert",
                    style = MaterialTheme.typography.titleMedium,
                    color = if (isProfit) Color(0xFF1B5E20) else Color(0xFFB71C1C)
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "₹${"%,.2f".format(uiState.netProfit)}",
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.Black,
                    color = if (isProfit) Color(0xFF1B5E20) else Color(0xFFB71C1C)
                )
                if (isProfit && uiState.totalIncome > 0) {
                    Text(
                        text = "Great job! Your farm is in profit.",
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(top = 8.dp),
                        color = Color(0xFF2E7D32).copy(alpha = 0.8f)
                    )
                }
            }
        }
    }
}

@Composable
fun StatCard(
    title: String,
    amount: Double,
    icon: ImageVector,
    color: Color,
    modifier: Modifier = Modifier
) {
    ElevatedCard(
        modifier = modifier,
        shape = MaterialTheme.shapes.large
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Surface(
                shape = MaterialTheme.shapes.small,
                color = color.copy(alpha = 0.1f),
                modifier = Modifier.size(32.dp)
            ) {
                Icon(
                    icon, 
                    contentDescription = null, 
                    tint = color,
                    modifier = Modifier.padding(6.dp).size(20.dp)
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = title, 
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = "₹${"%,.0f".format(amount)}",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
fun SecondaryMetricsCard(uiState: DashboardUiState) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium
    ) {
        Row(
            modifier = Modifier
                .padding(20.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            MetricItem(
                label = "Total Milk", 
                value = "${"%,.1f".format(uiState.totalLiters)} L",
                icon = Icons.Rounded.Opacity
            )
            VerticalDivider(modifier = Modifier.height(40.dp), color = MaterialTheme.colorScheme.outlineVariant)
            MetricItem(
                label = "Profit/Liter", 
                value = "₹${"%.2f".format(uiState.profitPerLiter)}",
                icon = Icons.Rounded.Analytics
            )
        }
    }
}

@Composable
fun MetricItem(label: String, value: String, icon: ImageVector) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            icon, 
            contentDescription = null, 
            modifier = Modifier.size(24.dp),
            tint = MaterialTheme.colorScheme.secondary
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column {
            Text(text = label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(text = value, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DashboardPreview() {
    KsheeraSagaraTheme {
        val mockState = DashboardUiState(
            totalIncome = 50000.0,
            totalExpense = 20000.0,
            netProfit = 30000.0,
            totalLiters = 1250.5,
            profitPerLiter = 23.99
        )
        // Note: Preview setup skipped for brevity as requested
    }
}
