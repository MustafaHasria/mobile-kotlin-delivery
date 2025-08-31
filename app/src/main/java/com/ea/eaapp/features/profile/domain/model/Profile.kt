package com.ea.eaapp.features.profile.domain.model

data class Profile(
    val firstName: String,
    val lastName: String,
    val phoneNumber: String,
    val profilePictureUrl: String,
    val dateOfBirth: String,
    val gender: Int,
)