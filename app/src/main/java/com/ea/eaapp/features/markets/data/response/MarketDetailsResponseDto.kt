package com.ea.eaapp.features.markets.data.response

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class MarketDetailsResponseDto(
    val imageUrl:String?,
    val backgroundImageUrl:String,
    val name:String,
    val reviewsCount:Int,
    val rate:Int,
    val isOpen: Boolean,
    val cityName:String,
    val minimumOrderPrice:Int,
    val deliveryCost:Int,

)