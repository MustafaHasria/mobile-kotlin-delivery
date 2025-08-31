package com.ea.eaapp.features.meal.data.request

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class ComboOfferRequestDto(
    val comboOfferCategId: String,
    val productId: String,
    val comboNumber: Int
)