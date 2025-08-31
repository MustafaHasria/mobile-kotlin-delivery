package com.ea.eaapp.features.restaurant.data.response

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class RestaurantProductResponseDto(
    val id: String,
    val name: String,
    val numOfOrders: Int,
    val imageUrl: String?,
    val cal: Int,
    val rate: Double,
    val price: Double,
    val displayType: Int // 0,1,2
)

