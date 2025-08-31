package com.ea.eaapp.features.auth.data.request

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class ConfirmByEmailRequestDto(
    val email: String,
    val verifyCode: String,
    val isEmailUpdated: Boolean
)