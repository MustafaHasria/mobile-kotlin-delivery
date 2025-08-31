package com.ea.eaapp.features.combo.data.response

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class ComboProductResponseDto(
    val id: String,
    val name: String,
    val numOfOrders: Int,
    val imageUrl: String,
    val cal: Int,
    val rate: Int,
    val displayType: Int
)
