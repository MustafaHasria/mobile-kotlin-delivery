package com.ea.eaapp.features.profile.domain.model

data class Policy(
    val description: String,
    val title: String,
    val role: Int,
    val applicationType: Int,
    val id: String
)