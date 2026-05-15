package com.ksheerasagara.ui.screen.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ksheerasagara.data.repository.KsheeraSagaraRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

data class DashboardUiState(
    val totalIncome: Double = 0.0,
    val totalExpense: Double = 0.0,
    val netProfit: Double = 0.0,
    val profitPerLiter: Double = 0.0,
    val totalLiters: Double = 0.0
)

class DashboardViewModel(
    private val repository: KsheeraSagaraRepository
) : ViewModel() {

    val uiState: StateFlow<DashboardUiState> = combine(
        repository.allIncome,
        repository.allExpenses
    ) { incomeList, expenseList ->
        val incomeSum = incomeList.sumOf { it.totalAmount }
        val expenseSum = expenseList.sumOf { it.amount }
        val litersSum = incomeList.sumOf { it.liters }
        
        DashboardUiState(
            totalIncome = incomeSum,
            totalExpense = expenseSum,
            netProfit = incomeSum - expenseSum,
            totalLiters = litersSum,
            profitPerLiter = if (litersSum > 0) (incomeSum - expenseSum) / litersSum else 0.0
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = DashboardUiState()
    )
}
