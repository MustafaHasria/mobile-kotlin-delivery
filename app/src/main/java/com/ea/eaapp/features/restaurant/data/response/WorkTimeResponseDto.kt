package com.ea.eaapp.features.restaurant.data.response

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class WorkTimeResponseDto(
    val enName: String,
    val arName: String,
    val openTime: String,
    val closeTime: String,
)