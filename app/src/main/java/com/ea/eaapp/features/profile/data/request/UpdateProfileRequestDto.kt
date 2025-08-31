package com.ea.eaapp.features.profile.data.request

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class UpdateProfileRequestDto(
    val firstName: String,
    val lastName: String,
    val phoneNumber: String,
    val email: String,
    val gender: Int,
    val dateOfBirth: String
)