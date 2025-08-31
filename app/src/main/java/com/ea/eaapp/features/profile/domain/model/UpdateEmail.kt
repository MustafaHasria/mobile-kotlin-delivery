package com.ea.eaapp.features.profile.domain.model

data class UpdateEmail(
    val oldEmail: String,
    val newEmail: String,
    val password: String,
)