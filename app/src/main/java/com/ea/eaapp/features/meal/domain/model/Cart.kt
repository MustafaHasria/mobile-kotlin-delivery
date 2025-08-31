package com.ea.eaapp.features.meal.domain.model

data class Cart(
    val productId: String,
    var quantity: Int,
    var note: String,
    val restaurantId: String,
    val restaurantOrderId: String? = null
)