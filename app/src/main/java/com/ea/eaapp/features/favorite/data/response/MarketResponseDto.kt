package com.ea.eaapp.features.favorite.data.response

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class MarketResponseDto(
    val id: String,
    val name: String,
    val imageUrl: String?,
    val backgroundImageUrl: String?,
    val reviewsCount: Int,
    val priceToDeliver: Int,
    val isOpen: Boolean,
    val ordersCount: Int,
    val distance: Double,
    val duration:Int,
    val minimumOrderPrice: Int,
    val rating: Double,
    val offerPercentage: Double,
    val marketId:String,
    val latitude:Double,
    val longitude:Double,
    val currency:String,
    val type:Int,
    val isFavorite: Boolean
)
