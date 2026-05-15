package com.ksheerasagara.ui.screen.analytics

import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ksheerasagara.data.repository.KsheeraSagaraRepository
import com.ksheerasagara.ui.component.PieChartData
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

data class CowAnalytics(
    val cowId: Int,
    val name: String,
    val totalIncome: Double,
    val totalExpense: Double,
    val netProfit: Double,
    val totalLiters: Double,
    val profitPerLiter: Double
)

data class AnalyticsUiState(
    val cowAnalytics: List<CowAnalytics> = emptyList(),
    val expenseDistribution: List<PieChartData> = emptyList(),
    val overallProfitPerLiter: Double = 0.0
)

class AnalyticsViewModel(
    private val repository: KsheeraSagaraRepository
) : ViewModel() {

    val uiState: StateFlow<AnalyticsUiState> = combine(
        repository.allCows,
        repository.allIncome,
        repository.allExpenses
    ) { cows, income, expenses ->
        val cowStats = cows.map { cow ->
            val cowIncome = income.filter { it.cowId == cow.id }
            val cowExpenses = expenses.filter { it.cowId == cow.id }
            
            val totalInc = cowIncome.sumOf { it.totalAmount }
            val totalExp = cowExpenses.sumOf { it.amount }
            val totalLit = cowIncome.sumOf { it.liters }
            
            CowAnalytics(
                cowId = cow.id,
                name = cow.name,
                totalIncome = totalInc,
                totalExpense = totalExp,
                netProfit = totalInc - totalExp,
                totalLiters = totalLit,
                profitPerLiter = if (totalLit > 0) (totalInc - totalExp) / totalLit else 0.0
            )
        }.sortedByDescending { it.netProfit }

        val categoryColors = mapOf(
            "Feed" to Color(0xFFFF9800),
            "Vet" to Color(0xFFE91E63),
            "Labor" to Color(0xFF2196F3),
            "Medicine" to Color(0xFF9C27B0),
            "Other" to Color(0xFF607D8B)
        )

        val expenseDist = expenses.groupBy { it.category }
            .map { (cat, list) ->
                PieChartData(
                    label = cat,
                    value = list.sumOf { it.amount },
                    color = categoryColors[cat] ?: Color.Gray
                )
            }

        val totalLitersOverall = income.sumOf { it.liters }
        val totalProfitOverall = income.sumOf { it.totalAmount } - expenses.sumOf { it.amount }

        AnalyticsUiState(
            cowAnalytics = cowStats,
            expenseDistribution = expenseDist,
            overallProfitPerLiter = if (totalLitersOverall > 0) totalProfitOverall / totalLitersOverall else 0.0
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = AnalyticsUiState()
    )
}
