package com.ea.eaapp.features.profile.data.response

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class TermResponseDto(
    val description: String,
    val title: String,
    val role: Int,
    val applicationType: Int,
    val id: String
)