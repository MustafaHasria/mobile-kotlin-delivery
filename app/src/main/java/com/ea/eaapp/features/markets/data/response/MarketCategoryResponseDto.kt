package com.ea.eaapp.features.markets.data.response

import com.squareup.moshi.JsonClass

@JsonClass (generateAdapter = true)
data class MarketCategoryResponseDto (
    val id: Int,
    val name: String,
    val imageUrl: String?,
)