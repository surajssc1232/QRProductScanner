package com.example.qrproductscanner.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "scan_history")
data class ScanHistoryItem(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val qrCode: String,
    val phoneNumber: String,
    val productName: String?,
    val productImage: String?,
    val scanDate: Date = Date(),
    val latitude: Double?,
    val longitude: Double?,
    val isSuccessful: Boolean
)
