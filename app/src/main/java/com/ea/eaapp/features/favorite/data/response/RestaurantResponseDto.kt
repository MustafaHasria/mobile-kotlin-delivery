package com.ea.eaapp.features.favorite.data.response

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class RestaurantResponseDto(
    val id: String,
    val resturantId: String,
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
    val duration: Int,
    val currency: String
)

