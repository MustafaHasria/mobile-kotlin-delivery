package com.ea.eaapp.features.auth.domain.model

data class ResetPassword(
    val email: String,
    val password: String,
    val role: Int
)