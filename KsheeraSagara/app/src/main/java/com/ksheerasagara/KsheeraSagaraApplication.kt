package com.ksheerasagara

import android.app.Application
import com.ksheerasagara.data.KsheeraSagaraDatabase
import com.ksheerasagara.data.repository.KsheeraSagaraRepository

class KsheeraSagaraApplication : Application() {
    val database by lazy { KsheeraSagaraDatabase.getDatabase(this) }
    val repository by lazy { 
        KsheeraSagaraRepository(
            database.cowDao(),
            database.incomeDao(),
            database.expenseDao()
        ) 
    }
}
