package com.ea.eaapp.features.markets.data.response

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class MarketCardProductDetailsResponseDto(
    val imageUrl: String?,
    val name: String,
    val price: Int,
    val offerPrice: Int,
    val quantity: String,
    val id: String
)
