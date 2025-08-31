package com.ea.eaapp.features.combo.data.response

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class ComboOfferResponseDto(
    val id: String,
    val expireDate: String,
    val price: Int,
    val imageUrl: String?,
    val productsCount: Int,
    val description: String,
    val rate: Int,
    val noOfOrders: Int,
    val name: String,
    val categories: List<ComboCategoryResponseDto>,
)
