package com.ea.eaapp.features.markets.data.response

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class MarketWorkTimeResponseDto(
    val enName: String,
    val arName: String,
    val openTime: String,
    val closeTime: String,
)
