package com.ea.eaapp.features.order.data.response

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class CanceledProductResponseDto(
    val id: String,
    val name:String,
    val imageUrl: String,
    val quantity: Int,
    val total: Int
)
