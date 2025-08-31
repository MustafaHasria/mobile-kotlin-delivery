package com.ea.eaapp.features.markets.domain.model

data class Market(
    val id: String,
    val name: String,
    val imageUrl: String,
    val backgoroundImageUrl: String,
    val lat: Double,
    val lon: Double,
    var isFavorite: Boolean,
    val isOpen: Boolean,
    val noOfOrders: Int,
    val distance: Double,
    val duration: Int,
    val priceToDeliver: Int,
    val minimumOrderPrice: Int,
    val rating: Double,
    val offerPercentage: Double,
    val currency: String,
    val type : Int
)

