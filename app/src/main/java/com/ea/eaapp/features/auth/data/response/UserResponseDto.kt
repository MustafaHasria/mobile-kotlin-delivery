package com.ea.eaapp.features.auth.data.response

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class UserResponseDto(
    val id: String,
    val token: String,
    val firstName: String,
    val lastName: String,
    val email: String,
    val phoneNumber: String,
    val profilePictureUrl: String?,
)