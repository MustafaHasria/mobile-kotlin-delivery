package com.ea.eaapp.features.profile.data.request

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class UpdateEmailRequestDto(
    val oldEmail: String,
    val newEmail: String,
    val password: String,
)