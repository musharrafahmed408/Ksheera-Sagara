package com.ksheerasagara.ui.screen.expense

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ksheerasagara.data.entity.Cow
import com.ksheerasagara.data.entity.Expense
import com.ksheerasagara.data.repository.KsheeraSagaraRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ExpenseViewModel(
    private val repository: KsheeraSagaraRepository
) : ViewModel() {

    val cows: StateFlow<List<Cow>> = repository.allCows
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    var category by mutableStateOf("Feed")
    var amount by mutableStateOf("")
    var description by mutableStateOf("")
    var selectedCowId by mutableStateOf<Int?>(null)

    val categories = listOf("Feed", "Vet", "Labor", "Medicine", "Other")

    fun saveExpense(onSuccess: () -> Unit) {
        val amt = amount.toDoubleOrNull() ?: return

        viewModelScope.launch {
            repository.insertExpense(
                Expense(
                    cowId = selectedCowId,
                    category = category,
                    amount = amt,
                    description = description.ifEmpty { null },
                    date = System.currentTimeMillis()
                )
            )
            onSuccess()
        }
    }
}
