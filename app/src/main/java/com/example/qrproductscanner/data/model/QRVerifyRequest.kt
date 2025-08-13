package com.example.qrproductscanner.data.model

import com.google.gson.annotations.SerializedName

data class QRVerifyRequest(
    @SerializedName("phone_number")
    val phoneNumber: String,
    @SerializedName("qr_code")
    val qrCode: String,
    @SerializedName("latitude")
    val latitude: Double? = null,
    @SerializedName("longitude")
    val longitude: Double? = null
)
