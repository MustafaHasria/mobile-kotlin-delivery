package com.ea.eaapp.features.restaurant.data.response

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class RestaurantCategoryResponseDto(
    val id: String,
    val name: String,
//    val secondName: String,
)