package com.ea.eaapp.features.meal.data.request

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class OrderItemRequestDto(
    val productId: String,
    val quantity: Int,
    val note: String
)