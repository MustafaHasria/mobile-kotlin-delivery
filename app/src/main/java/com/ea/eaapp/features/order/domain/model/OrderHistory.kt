package com.ea.eaapp.features.order.domain.model

data class OrderHistory(
    val status: Int,
    val productsCount: Int,
    val facilityName: String,
    val facilityImageUrl: String,
    val date: String,
    val deliveryCost: Int,
    val orderNumber: String,
    val isRated: Boolean,
    val orderId : String
)