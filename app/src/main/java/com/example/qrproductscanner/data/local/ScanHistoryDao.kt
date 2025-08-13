package com.example.qrproductscanner.data.local

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.qrproductscanner.data.model.ScanHistoryItem

@Dao
interface ScanHistoryDao {
    
    @Query("SELECT * FROM scan_history ORDER BY scanDate DESC")
    fun getAllScansLiveData(): LiveData<List<ScanHistoryItem>>
    
    @Query("SELECT * FROM scan_history ORDER BY scanDate DESC")
    suspend fun getAllScans(): List<ScanHistoryItem>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertScan(scanHistoryItem: ScanHistoryItem): Long
    
    @Delete
    suspend fun deleteScan(scanHistoryItem: ScanHistoryItem)
    
    @Query("DELETE FROM scan_history")
    suspend fun deleteAllScans()
    
    @Query("SELECT * FROM scan_history WHERE qrCode = :qrCode LIMIT 1")
    suspend fun getScanByQrCode(qrCode: String): ScanHistoryItem?
}
