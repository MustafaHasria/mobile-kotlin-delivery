package com.ea.eaapp.features.address.data.request

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class AddAddressRequestDto(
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