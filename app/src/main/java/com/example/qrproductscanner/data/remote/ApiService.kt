package com.example.qrproductscanner.data.remote

import com.example.qrproductscanner.data.model.ProductResponse
import retrofit2.Response
import retrofit2.http.POST
import retrofit2.http.Query

interface ApiService {
    
    @POST("api/v1/consumers/verify_qr_code")
    suspend fun verifyQRCode(
        @Query("phone_number") phoneNumber: String,
        @Query("qr_code") qrCode: String,
        @Query("latitude") latitude: Double? = null,
        @Query("longitude") longitude: Double? = null
    ): Response<ProductResponse>
}
