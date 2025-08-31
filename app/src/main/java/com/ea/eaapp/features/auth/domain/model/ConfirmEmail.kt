package com.ea.eaapp.features.auth.domain.model

data class ConfirmEmail(
    val email: String,
    val repeatEmail: String,
)