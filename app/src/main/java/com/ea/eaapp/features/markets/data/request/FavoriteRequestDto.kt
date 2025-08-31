package com.ea.eaapp.features.markets.data.request

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class FavoriteRequestDto(
    val MarketId : String
)
