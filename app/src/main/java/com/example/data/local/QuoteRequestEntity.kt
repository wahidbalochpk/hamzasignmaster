package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "quote_requests")
data class QuoteRequestEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val referenceCode: String,
    val customerName: String,
    val customerPhone: String,
    val businessOrSignText: String,
    val categoryTitle: String,
    val lightingFinish: String,
    val widthFeet: Double,
    val heightFeet: Double,
    val estimatedRangePkr: String,
    val notes: String,
    val sentViaWhatsApp: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)
