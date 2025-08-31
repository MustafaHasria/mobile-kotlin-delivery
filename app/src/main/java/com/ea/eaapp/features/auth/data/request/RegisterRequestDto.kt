package com.ea.eaapp.features.auth.data.request

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class RegisterRequestDto(
    val firstName: String,
    val lastName: String,
    val phoneNumber: String,
    val gender: Int,
    val email: String,
    val password: String,
    val dateOfBirth: String,
    val profilePicture: String?,
)