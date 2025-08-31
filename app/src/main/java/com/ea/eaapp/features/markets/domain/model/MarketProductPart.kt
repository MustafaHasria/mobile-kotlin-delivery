package com.ea.eaapp.features.markets.domain.model


data class MarketProductPart(
    val subCategoryId: Int,
    val name: String,
    val currency: String,
    val productsCount: Int,
    val products: List<MarketCardProductDetails>
)
