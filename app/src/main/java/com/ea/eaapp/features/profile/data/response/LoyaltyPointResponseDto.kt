package com.ea.eaapp.features.profile.data.response

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class LoyaltyPointResponseDto(
    val points: Int,
    val loyalityProcessForUser: List<LoyaltyPointProcessResponseDto>
)
