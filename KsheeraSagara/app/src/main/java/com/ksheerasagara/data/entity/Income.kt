package com.ksheerasagara.data.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "income",
    foreignKeys = [
        ForeignKey(
            entity = Cow::class,
            parentColumns = ["id"],
            childColumns = ["cowId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["cowId"])]
)
data class Income(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val cowId: Int,
    val liters: Double,
    val fat: Double,
    val snf: Double,
    val ratePerLiter: Double,
    val totalAmount: Double,
    val date: Long
)
