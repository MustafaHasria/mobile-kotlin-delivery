package com.ea.eaapp.features.meal.data.response

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class ProductResponseDto(
    val id: String,
    val name: String,
    val rate: Int,
    val cal: Int,
    val numberOrdered: Int,
    val descreption: String, // description
    val imageUrl: String,
    val sizes: List<ProductSizeResponseDto>,
    val additions: List<ProductAdditionResponseDto>,
)