package com.ea.eaapp.features.profile.data.response

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class ComplaintResponseDto(
    val id: String,
    val status: Int,
    val creationDate: String,
    val description: String,
    val number: String
)