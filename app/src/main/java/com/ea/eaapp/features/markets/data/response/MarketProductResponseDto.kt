package com.ea.eaapp.features.markets.data.response

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class MarketProductResponseDto(
    val name: String,
    val description: String,
    val price: Int,
    val imageUrl: String?,
    val isOffered: Boolean,
    val offerPrice: Double,
    val offerStartDate: String?,
    val offerEndDate: String?,
    val visibility: Boolean,
)