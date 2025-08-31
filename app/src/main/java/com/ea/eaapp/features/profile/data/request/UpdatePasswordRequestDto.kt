package com.ea.eaapp.features.profile.data.request

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class UpdatePasswordRequestDto(
    val oldPassword: String,
    val newPassword: String,
)