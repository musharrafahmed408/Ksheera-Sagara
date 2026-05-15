package com.ksheerasagara.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface Destination {
    @Serializable
    data object Dashboard : Destination
    
    @Serializable
    data object IncomeLog : Destination
    
    @Serializable
    data object ExpenseLog : Destination
    
    @Serializable
    data object CowManagement : Destination
    
    @Serializable
    data class AddIncome(val cowId: Int? = null) : Destination
    
    @Serializable
    data class AddExpense(val cowId: Int? = null) : Destination
    
    @Serializable
    data object AddCow : Destination

    @Serializable
    data object Analytics : Destination
    
    @Serializable
    data object Test : Destination
}
