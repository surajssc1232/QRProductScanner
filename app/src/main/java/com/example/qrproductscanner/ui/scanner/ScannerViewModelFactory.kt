package com.example.qrproductscanner.ui.scanner

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.qrproductscanner.data.repository.ScanRepository
import com.example.qrproductscanner.utils.LocationHelper

class ScannerViewModelFactory(
    private val repository: ScanRepository,
    private val locationHelper: LocationHelper
) : ViewModelProvider.Factory {
    
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ScannerViewModel::class.java)) {
            return ScannerViewModel(repository, locationHelper) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
