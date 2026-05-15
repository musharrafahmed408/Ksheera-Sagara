package com.ksheerasagara.ui.screen.income

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ksheerasagara.data.entity.Cow
import com.ksheerasagara.data.entity.Income
import com.ksheerasagara.data.repository.KsheeraSagaraRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class IncomeViewModel(
    private val repository: KsheeraSagaraRepository
) : ViewModel() {

    val cows: StateFlow<List<Cow>> = repository.allCows
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    var liters by mutableStateOf("")
    var fat by mutableStateOf("")
    var snf by mutableStateOf("")
    var rate by mutableStateOf("")
    var selectedCowId by mutableStateOf<Int?>(null)

    val totalAmount: Double
        get() {
            val l = liters.toDoubleOrNull() ?: 0.0
            val r = rate.toDoubleOrNull() ?: 0.0
            return l * r
        }

    fun saveIncome(onSuccess: () -> Unit) {
        val cowId = selectedCowId ?: return
        val l = liters.toDoubleOrNull() ?: return
        val f = fat.toDoubleOrNull() ?: 0.0
        val s = snf.toDoubleOrNull() ?: 0.0
        val r = rate.toDoubleOrNull() ?: return

        viewModelScope.launch {
            repository.insertIncome(
                Income(
                    cowId = cowId,
                    liters = l,
                    fat = f,
                    snf = s,
                    ratePerLiter = r,
                    totalAmount = l * r,
                    date = System.currentTimeMillis()
                )
            )
            onSuccess()
        }
    }
}
