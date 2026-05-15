package com.ksheerasagara.data.repository

import com.ksheerasagara.data.dao.CowDao
import com.ksheerasagara.data.dao.ExpenseDao
import com.ksheerasagara.data.dao.IncomeDao
import com.ksheerasagara.data.entity.Cow
import com.ksheerasagara.data.entity.Expense
import com.ksheerasagara.data.entity.Income
import kotlinx.coroutines.flow.Flow

class KsheeraSagaraRepository(
    private val cowDao: CowDao,
    private val incomeDao: IncomeDao,
    private val expenseDao: ExpenseDao
) {
    // Cow operations
    val allCows: Flow<List<Cow>> = cowDao.getAllCows()

    suspend fun getCowById(id: Int): Cow? = cowDao.getCowById(id)

    suspend fun insertCow(cow: Cow) = cowDao.insertCow(cow)

    suspend fun updateCow(cow: Cow) = cowDao.updateCow(cow)

    suspend fun deleteCow(cow: Cow) = cowDao.deleteCow(cow)

    // Income operations
    val allIncome: Flow<List<Income>> = incomeDao.getAllIncome()

    fun getIncomeByCow(cowId: Int): Flow<List<Income>> = incomeDao.getIncomeByCow(cowId)

    suspend fun insertIncome(income: Income) = incomeDao.insertIncome(income)

    suspend fun updateIncome(income: Income) = incomeDao.updateIncome(income)

    suspend fun deleteIncome(income: Income) = incomeDao.deleteIncome(income)

    // Expense operations
    val allExpenses: Flow<List<Expense>> = expenseDao.getAllExpenses()

    fun getExpensesByCow(cowId: Int): Flow<List<Expense>> = expenseDao.getExpensesByCow(cowId)

    suspend fun insertExpense(expense: Expense) = expenseDao.insertExpense(expense)

    suspend fun updateExpense(expense: Expense) = expenseDao.updateExpense(expense)

    suspend fun deleteExpense(expense: Expense) = expenseDao.deleteExpense(expense)
}
