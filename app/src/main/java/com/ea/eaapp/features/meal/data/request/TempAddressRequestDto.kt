package com.ea.eaapp.features.meal.data.request

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class TempAddressRequestDto(
    val latitude: Double,
    val longitude: Double,
    val floor: String,
    val building: String,
    val apartment: String,
    val nearTo: String,
    val addressPhoneNumber: String,
)