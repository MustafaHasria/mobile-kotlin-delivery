package com.ea.eaapp.features.profile.data.response

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class ProfileResponseDto(
    val firstName: String,
    val lastName: String,
    val phoneNumber: String,
    val profilePictureUrl: String?,
    val dateOfBirth: String,
    val gender: Int,
)