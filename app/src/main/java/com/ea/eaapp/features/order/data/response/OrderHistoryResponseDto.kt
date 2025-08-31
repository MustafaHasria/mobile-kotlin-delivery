package com.ea.eaapp.features.order.data.response

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class OrderHistoryResponseDto(
    val status: Int,
    val productsCount: Int,
    val facilityName: String?,
    val facilityImageUrl: String?,
    val date: String,
    val deliveryCost: Int,
    val orderNumber: String,
    val isRated: Boolean,
    val orderId : String
)