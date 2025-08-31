package com.ea.eaapp.features.address.domain.model

data class UpdateAddress(
    val id: String,
    val latitude: Double,
    val longitude: Double,
    val floor: String,
    val building: String,
    val apartment: String,
    val nearTo: String,
    val addressPhoneNumber: String,
    val name: String,
    val role: Int,
)