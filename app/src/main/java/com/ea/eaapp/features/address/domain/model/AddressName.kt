package com.ea.eaapp.features.address.domain.model

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class AddressName(
    val addressId: String,
    val name: String,
    var isSelected: Boolean = false
)