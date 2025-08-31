package com.ea.eaapp.features.profile.domain.model

data class Complaint(
    val id: String,
    val status: Int,
    val creationDate: String,
    val description: String,
    val number: String
)