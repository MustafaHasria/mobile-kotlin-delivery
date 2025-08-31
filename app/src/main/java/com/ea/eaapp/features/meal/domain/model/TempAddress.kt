package com.ea.eaapp.features.meal.domain.model

data class TempAddress(
    val latitude: Double,
    val longitude: Double,
    val floor: String,
    val building: String,
    val apartment: String,
    val nearTo: String,
    val addressPhoneNumber: String,
)