package com.ea.eaapp.features.markets.data.response

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class MarketResponseDto(
    val id: String,
    val name: String,
    val imageUrl: String,
    val backgoroundImageUrl: String?,
    val lat: Double,
    val lon: Double,
    val isFavorite: Boolean,
    val isOpen: Boolean,
    val noOfOrders: Int,
    val distance: Double,
    val duration: Int,
    val priceToDeliver: Int,
    val minimumOrderPrice: Int,
    val rating: Double,
    val offerPercentage: Double,
    val currency: String,
    val type : Int
)

