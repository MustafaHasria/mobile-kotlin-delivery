package com.ea.eaapp.features.markets.domain.model

data class MarketProduct(
    val name: String,
    val description: String,
    val price: Int,
    val imageUrl: String?,
    val isOffered: Boolean,
    val offerPrice: Double,
    val offerStartDate: String,
    val offerEndDate: String,
    val visibility: Boolean,
)
