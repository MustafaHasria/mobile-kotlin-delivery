package com.ea.eaapp.features.meal.domain.model

data class OrderItem(
    val productId: String,
    val quantity: Int,
    val note: String
)