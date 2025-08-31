package com.ea.eaapp.features.auth.domain.model

data class User(
    val id: String,
    val token: String,
    val firstName: String,
    val lastName: String,
    val email: String,
    val phoneNumber: String,
    val profilePictureUrl: String
)