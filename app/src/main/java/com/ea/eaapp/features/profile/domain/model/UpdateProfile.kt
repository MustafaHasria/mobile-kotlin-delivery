package com.ea.eaapp.features.profile.domain.model

data class UpdateProfile(
    val firstName: String,
    val lastName: String,
    val phoneNumber: String,
    val email: String,
    val gender: Int,
    val dateOfBirth: String
)