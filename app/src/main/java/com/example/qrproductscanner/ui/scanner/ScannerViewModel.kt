package com.example.qrproductscanner.ui.scanner

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.qrproductscanner.data.model.ProductData
import com.example.qrproductscanner.data.model.ScanHistoryItem
import com.example.qrproductscanner.data.repository.ScanRepository
import com.example.qrproductscanner.utils.LocationHelper
import kotlinx.coroutines.launch
import java.util.Date

class ScannerViewModel(
    private val repository: ScanRepository,
    private val locationHelper: LocationHelper
) : ViewModel() {

    private val _scanResult = MutableLiveData<ScanResult?>()
    val scanResult: LiveData<ScanResult?> = _scanResult

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    fun verifyQRCode(phoneNumber: String, qrCode: String) {
        viewModelScope.launch {
            _isLoading.value = true
            
            try {
                val location = locationHelper.getCurrentLocation()
                val response = repository.verifyQRCode(
                    phoneNumber = phoneNumber,
                    qrCode = qrCode,
                    latitude = location?.latitude,
                    longitude = location?.longitude
                )

                if (response.isSuccessful) {
                    val productResponse = response.body()
                    if (productResponse?.success == true && productResponse.data != null) {
                        // Save successful scan to history
                        val historyItem = ScanHistoryItem(
                            qrCode = qrCode,
                            phoneNumber = phoneNumber,
                            productName = productResponse.data.productName,
                            productImage = productResponse.data.productImage,
                            scanDate = Date(),
                            latitude = location?.latitude,
                            longitude = location?.longitude,
                            isSuccessful = true
                        )
                        repository.insertScan(historyItem)
                        
                        _scanResult.value = ScanResult(
                            isSuccess = true,
                            message = "QR Code verified successfully",
                            data = productResponse.data
                        )
                    } else {
                        // Save failed scan to history
                        val historyItem = ScanHistoryItem(
                            qrCode = qrCode,
                            phoneNumber = phoneNumber,
                            productName = null,
                            productImage = null,
                            scanDate = Date(),
                            latitude = location?.latitude,
                            longitude = location?.longitude,
                            isSuccessful = false
                        )
                        repository.insertScan(historyItem)
                        
                        _scanResult.value = ScanResult(
                            isSuccess = false,
                            message = productResponse?.message ?: "QR Code verification failed",
                            data = null
                        )
                    }
                } else {
                    // Save failed scan to history
                    val historyItem = ScanHistoryItem(
                        qrCode = qrCode,
                        phoneNumber = phoneNumber,
                        productName = null,
                        productImage = null,
                        scanDate = Date(),
                        latitude = location?.latitude,
                        longitude = location?.longitude,
                        isSuccessful = false
                    )
                    repository.insertScan(historyItem)
                    
                    _scanResult.value = ScanResult(
                        isSuccess = false,
                        message = "Network error: ${response.message()}",
                        data = null
                    )
                }
            } catch (e: Exception) {
                // Save failed scan to history
                val location = locationHelper.getCurrentLocation()
                val historyItem = ScanHistoryItem(
                    qrCode = qrCode,
                    phoneNumber = phoneNumber,
                    productName = null,
                    productImage = null,
                    scanDate = Date(),
                    latitude = location?.latitude,
                    longitude = location?.longitude,
                    isSuccessful = false
                )
                repository.insertScan(historyItem)
                
                _scanResult.value = ScanResult(
                    isSuccess = false,
                    message = "Error: ${e.message}",
                    data = null
                )
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun clearScanResult() {
        _scanResult.value = null
    }

    data class ScanResult(
        val isSuccess: Boolean,
        val message: String,
        val data: ProductData?
    )
}
