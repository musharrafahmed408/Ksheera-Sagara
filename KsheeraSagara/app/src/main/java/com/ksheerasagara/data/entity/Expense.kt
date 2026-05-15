package com.ksheerasagara.data.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "expenses",
    foreignKeys = [
        ForeignKey(
            entity = Cow::class,
            parentColumns = ["id"],
            childColumns = ["cowId"],
            onDelete = ForeignKey.SET_NULL
        )
    ],
    indices = [Index(value = ["cowId"])]
)
data class Expense(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val cowId: Int? = null,
    val category: String, // e.g., Feed, Vet, Labor
    val amount: Double,
    val description: String? = null,
    val date: Long
)
