package com.ea.eaapp.features.address.data.response

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class AddressNameResponseDto(
    val addressId: String,
    val name: String

)