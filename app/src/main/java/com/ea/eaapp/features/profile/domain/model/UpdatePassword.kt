package com.ea.eaapp.features.profile.domain.model

data class UpdatePassword(
    val oldPassword: String,
    val newPassword: String,
)