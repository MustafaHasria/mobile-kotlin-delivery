package com.ea.eaapp.features.markets.data.response

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class MarketReviewResponseDto(
    val comment: String,
    val starsCount: Double,
    val userName: String,
    val profilePictureUrl: String?
)
