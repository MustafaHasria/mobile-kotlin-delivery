package com.ea.eaapp.features.restaurant.domain.model

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class RestaurantMeal(
    val categoryId: String,
    val categoryName: String,
    val products: List<RestaurantProduct>,
)