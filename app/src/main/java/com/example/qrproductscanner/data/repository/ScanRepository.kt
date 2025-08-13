package com.example.qrproductscanner.data.repository

import androidx.lifecycle.LiveData
import com.example.qrproductscanner.data.local.ScanHistoryDao
import com.example.qrproductscanner.data.model.ProductResponse
import com.example.qrproductscanner.data.model.ScanHistoryItem
import com.example.qrproductscanner.data.remote.ApiService
import retrofit2.Response

class ScanRepository(
    private val apiService: ApiService,
    private val scanHistoryDao: ScanHistoryDao
) {
    
    suspend fun verifyQRCode(
        phoneNumber: String,
        qrCode: String,
        latitude: Double? = null,
        longitude: Double? = null
    ): Response<ProductResponse> {
        return apiService.verifyQRCode(phoneNumber, qrCode, latitude, longitude)
    }
    
    fun getAllScansLiveData(): LiveData<List<ScanHistoryItem>> {
        return scanHistoryDao.getAllScansLiveData()
    }
    
    suspend fun getAllScans(): List<ScanHistoryItem> {
        return scanHistoryDao.getAllScans()
    }
    
    suspend fun insertScan(scanHistoryItem: ScanHistoryItem): Long {
        return scanHistoryDao.insertScan(scanHistoryItem)
    }
    
    suspend fun deleteScan(scanHistoryItem: ScanHistoryItem) {
        scanHistoryDao.deleteScan(scanHistoryItem)
    }
    
    suspend fun deleteAllScans() {
        scanHistoryDao.deleteAllScans()
    }
    
    suspend fun getScanByQrCode(qrCode: String): ScanHistoryItem? {
        return scanHistoryDao.getScanByQrCode(qrCode)
    }
}
