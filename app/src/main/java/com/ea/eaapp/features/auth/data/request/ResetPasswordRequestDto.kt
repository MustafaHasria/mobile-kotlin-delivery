package com.ea.eaapp.features.auth.data.request

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class ResetPasswordRequestDto(
    val email: String,
    val password: String,
    val role: Int
)