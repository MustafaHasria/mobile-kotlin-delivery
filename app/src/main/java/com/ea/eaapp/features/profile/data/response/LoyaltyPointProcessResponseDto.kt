package com.ea.eaapp.features.profile.data.response

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class LoyaltyPointProcessResponseDto(
    val creationDate: String,
    val points: Int,
    val status: Int
)