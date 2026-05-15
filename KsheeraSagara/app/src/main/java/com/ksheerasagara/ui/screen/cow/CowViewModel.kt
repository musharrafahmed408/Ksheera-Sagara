package com.ksheerasagara.ui.screen.cow

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ksheerasagara.data.entity.Cow
import com.ksheerasagara.data.repository.KsheeraSagaraRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CowViewModel(
    private val repository: KsheeraSagaraRepository
) : ViewModel() {

    val cows: StateFlow<List<Cow>> = repository.allCows
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    var name by mutableStateOf("")
    var breed by mutableStateOf("")

    fun saveCow(onSuccess: () -> Unit) {
        if (name.isBlank()) return

        viewModelScope.launch {
            repository.insertCow(
                Cow(
                    name = name,
                    breed = breed.ifBlank { null },
                    purchaseDate = System.currentTimeMillis()
                )
            )
            onSuccess()
        }
    }
}
