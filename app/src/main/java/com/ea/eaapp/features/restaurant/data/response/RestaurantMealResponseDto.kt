package com.ea.eaapp.features.restaurant.data.response

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class RestaurantMealResponseDto(
    val categoryId: String,
    val categoryName: String,
    val products: List<RestaurantProductResponseDto>,
)