package com.ea.eaapp.features.auth.domain.model

data class Register(
    val firstName: String,
    val lastName: String,
    val phoneNumber: String,
    val gender: Int,
    val email: String,
    val password: String,
    val dateOfBirth: String,
    val profilePicture: String?,
)