package com.ea.eaapp.features.meal.data.response

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class ProductOfferResponseDto(
    val name: String
)