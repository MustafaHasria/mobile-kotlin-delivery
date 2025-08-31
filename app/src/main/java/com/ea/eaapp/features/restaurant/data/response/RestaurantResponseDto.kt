package com.ea.eaapp.features.restaurant.data.response

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class RestaurantResponseDto(
    val id: String,
    val name: String,
    val serviceDesc: String,
    val imageUrl: String?,
    val backgroundImageUrl: String?,
    val lat: Double,
    val lon: Double,
    val isFavorite: Boolean,
    val reviewsCount: Int,
    val priceToDeliver: Int,
    val isOpen: Boolean,
    val noOfOrders: Int,
    val distance: Double,
    val minimumOrderPrice: Int,
    val rating: Double,
    val offerPercentage: Int,
    val currency: String?,
    val duration :String
)

