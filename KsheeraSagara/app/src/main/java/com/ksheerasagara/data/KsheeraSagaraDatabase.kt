package com.ksheerasagara.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.ksheerasagara.data.dao.CowDao
import com.ksheerasagara.data.dao.ExpenseDao
import com.ksheerasagara.data.dao.IncomeDao
import com.ksheerasagara.data.entity.Cow
import com.ksheerasagara.data.entity.Expense
import com.ksheerasagara.data.entity.Income

import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [Cow::class, Income::class, Expense::class],
    version = 1,
    exportSchema = false
)
abstract class KsheeraSagaraDatabase : RoomDatabase() {
    abstract fun cowDao(): CowDao
    abstract fun incomeDao(): IncomeDao
    abstract fun expenseDao(): ExpenseDao

    companion object {
        @Volatile
        private var INSTANCE: KsheeraSagaraDatabase? = null

        fun getDatabase(context: Context): KsheeraSagaraDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    KsheeraSagaraDatabase::class.java,
                    "ksheera_sagara_database"
                )
                    .fallbackToDestructiveMigration(true)
                    .addCallback(DatabaseCallback(context))
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }

    private class DatabaseCallback(
        private val context: Context
    ) : RoomDatabase.Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            INSTANCE?.let { database ->
                CoroutineScope(Dispatchers.IO).launch {
                    populateDatabase(database.cowDao(), database.incomeDao(), database.expenseDao())
                }
            }
        }

        suspend fun populateDatabase(cowDao: CowDao, incomeDao: IncomeDao, expenseDao: ExpenseDao) {
            // Sample Cows
            val cow1 = Cow(name = "Ganga", breed = "Gir")
            val cow2 = Cow(name = "Yamuna", breed = "Jersey")
            cowDao.insertCow(cow1)
            cowDao.insertCow(cow2)

            // We need the IDs. Since it's onCreate, we can assume they are 1 and 2
            val cow1Id = 1
            val cow2Id = 2

            // Sample Income
            incomeDao.insertIncome(
                Income(
                    cowId = cow1Id,
                    liters = 12.5,
                    fat = 4.2,
                    snf = 8.5,
                    ratePerLiter = 45.0,
                    totalAmount = 12.5 * 45.0,
                    date = System.currentTimeMillis() - 86400000 // Yesterday
                )
            )
            incomeDao.insertIncome(
                Income(
                    cowId = cow2Id,
                    liters = 10.0,
                    fat = 3.8,
                    snf = 8.2,
                    ratePerLiter = 42.0,
                    totalAmount = 10.0 * 42.0,
                    date = System.currentTimeMillis()
                )
            )

            // Sample Expenses
            expenseDao.insertExpense(
                Expense(
                    cowId = cow1Id,
                    category = "Feed",
                    amount = 500.0,
                    description = "Cattle Feed Bag",
                    date = System.currentTimeMillis() - 172800000
                )
            )
            expenseDao.insertExpense(
                Expense(
                    category = "Vet",
                    amount = 200.0,
                    description = "Routine Checkup",
                    date = System.currentTimeMillis()
                )
            )
        }
    }
}
