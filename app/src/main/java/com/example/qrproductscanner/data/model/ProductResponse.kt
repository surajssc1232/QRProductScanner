package com.example.qrproductscanner.data.model

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

data class ProductResponse(
    @SerializedName("success")
    val success: Boolean,
    @SerializedName("message")
    val message: String,
    @SerializedName("data")
    val data: ProductData?
)

@Parcelize
data class ProductData(
    @SerializedName("product_id")
    val productId: String?,
    @SerializedName("product_name")
    val productName: String?,
    @SerializedName("product_description")
    val productDescription: String?,
    @SerializedName("product_image")
    val productImage: String?,
    @SerializedName("brand")
    val brand: String?,
    @SerializedName("category")
    val category: String?,
    @SerializedName("price")
    val price: String?,
    @SerializedName("availability")
    val availability: String?,
    @SerializedName("verified")
    val verified: Boolean?
) : Parcelable
