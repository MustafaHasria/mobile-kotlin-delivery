package com.ea.eaapp.features.home.data.response

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class AdsResponseDto(
    val id: String,
    val name: String,
    val image: String
)