package com.ksheerasagara.ui.navigation

import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.ui.NavDisplay
import com.ksheerasagara.KsheeraSagaraApplication
import com.ksheerasagara.ui.screen.dashboard.DashboardScreen
import com.ksheerasagara.ui.screen.dashboard.DashboardViewModel
import com.ksheerasagara.ui.screen.income.AddIncomeScreen
import com.ksheerasagara.ui.screen.income.IncomeViewModel
import com.ksheerasagara.ui.screen.expense.AddExpenseScreen
import com.ksheerasagara.ui.screen.expense.ExpenseViewModel
import com.ksheerasagara.ui.screen.cow.AddCowScreen
import com.ksheerasagara.ui.screen.cow.CowViewModel
import com.ksheerasagara.ui.screen.analytics.AnalyticsScreen
import com.ksheerasagara.ui.screen.analytics.AnalyticsViewModel

@Composable
fun KsheeraSagaraNavGraph(
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val app = context.applicationContext as KsheeraSagaraApplication
    val repository = app.repository

    val backStack = remember { mutableStateListOf<Destination>(Destination.Dashboard) }

    NavDisplay(
        backStack = backStack,
        onBack = { if (backStack.size > 1) backStack.removeLastOrNull() },
        modifier = modifier,
        entryProvider = { destination ->
            when (destination) {
                Destination.Dashboard -> {
                    NavEntry(destination) {
                        val viewModel: DashboardViewModel = viewModel { DashboardViewModel(repository) }
                        DashboardScreen(
                            viewModel = viewModel,
                            onAddIncome = { backStack.add(Destination.AddIncome()) },
                            onAddExpense = { backStack.add(Destination.AddExpense()) },
                            onViewAnalytics = { backStack.add(Destination.Analytics) }
                        )
                    }
                }
                is Destination.Analytics -> {
                    NavEntry(destination) {
                        val viewModel: AnalyticsViewModel = viewModel { AnalyticsViewModel(repository) }
                        AnalyticsScreen(
                            viewModel = viewModel,
                            onBack = { backStack.removeLastOrNull() }
                        )
                    }
                }
                is Destination.AddIncome -> {
                    NavEntry(destination) {
                        val viewModel: IncomeViewModel = viewModel { IncomeViewModel(repository) }
                        AddIncomeScreen(
                            viewModel = viewModel,
                            onBack = { backStack.removeLastOrNull() }
                        )
                    }
                }
                is Destination.AddExpense -> {
                    NavEntry(destination) {
                        val viewModel: ExpenseViewModel = viewModel { ExpenseViewModel(repository) }
                        AddExpenseScreen(
                            viewModel = viewModel,
                            onBack = { backStack.removeLastOrNull() }
                        )
                    }
                }
                Destination.AddCow -> {
                    NavEntry(destination) {
                        val viewModel: CowViewModel = viewModel { CowViewModel(repository) }
                        AddCowScreen(
                            viewModel = viewModel,
                            onBack = { backStack.removeLastOrNull() }
                        )
                    }
                }
                else -> {
                    NavEntry(destination) {
                        // Fallback
                    }
                }
            }
        }
    )
}
