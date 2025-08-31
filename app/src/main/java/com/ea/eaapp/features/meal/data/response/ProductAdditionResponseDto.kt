package com.ea.eaapp.features.meal.data.response

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class ProductAdditionResponseDto(
    val id: String,
    val name: String,
    val price: Int
)