package com.ea.eaapp.features.markets.data.response

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class MarketProductPartResponseDto(
    val subCategoryId: Int,
    val name: String,
    val currency: String,
    val productsCount: Int,
    val products: List<MarketCardProductDetailsResponseDto>
)

