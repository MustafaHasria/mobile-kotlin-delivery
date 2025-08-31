package com.ea.eaapp.features.profile.data.response

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
class ComplaintDetailsResponseDto(
    val status: Int,
    val creationDate: String,
    val description: String,
    val reply: String,
    val number: String
)