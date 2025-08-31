package com.ea.eaapp.features.auth.domain.model

data class ConfirmByEmail(
    val email: String,
    val verifyCode: String,
    val isEmailUpdated: Boolean
)