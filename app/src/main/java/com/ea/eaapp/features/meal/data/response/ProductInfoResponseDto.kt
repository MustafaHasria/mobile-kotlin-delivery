package com.ea.eaapp.features.meal.data.response

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class ProductInfoResponseDto(
    val id: String,
    val imageUrl: String,
    val name: String,
    val price: Int,
)