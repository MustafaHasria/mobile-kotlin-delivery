package com.ea.eaapp.features.profile.domain.model

data class Term(
    val id: String,
    val title: String,
    val description: String,
    val role: Int,
    val applicationType: Int,
)