package com.ea.eaapp.features.order.domain.model

data class QRCodeRequest(
    val orderId: String,
    val orderNumber: String
)
