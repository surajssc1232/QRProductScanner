package com.example.qrproductscanner.ui.history

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.qrproductscanner.data.model.ScanHistoryItem
import com.example.qrproductscanner.data.repository.ScanRepository
import kotlinx.coroutines.launch

class HistoryViewModel(private val repository: ScanRepository) : ViewModel() {

    val scanHistory: LiveData<List<ScanHistoryItem>> = repository.getAllScansLiveData()

    fun deleteAllHistory() {
        viewModelScope.launch {
            repository.deleteAllScans()
        }
    }

    fun deleteScan(scanHistoryItem: ScanHistoryItem) {
        viewModelScope.launch {
            repository.deleteScan(scanHistoryItem)
        }
    }
}
