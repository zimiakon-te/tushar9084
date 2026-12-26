package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "dues")
data class DueEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val personName: String,
    val phoneNumber: String,
    val amount: Double,
    val type: String, // "RECEIVABLE" (আমি পাবো), "PAYABLE" (আমি দেবো)
    val date: Long = System.currentTimeMillis(),
    val note: String = "",
    val isSettled: Boolean = false
)
