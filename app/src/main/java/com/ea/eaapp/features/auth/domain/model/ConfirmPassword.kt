package com.ea.eaapp.features.auth.domain.model

data class ConfirmPassword(
    val password: String,
    val repeatPassword: String,
)