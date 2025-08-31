package com.ea.eaapp.features.favorite.domain.model

data class Restaurant (
    val id: String,
    val resturantId: String,
    val name: String,
    val serviceDesc: String,
    val imageUrl: String?,
    val backgroundImageUrl: String?,
    val lat: Double,
    val lon: Double,
    var isFavorite: Boolean,
    val reviewsCount: Int,
    val priceToDeliver: Int,
    val isOpen: Boolean,
    val noOfOrders: Int,
    val distance: Double,
    val minimumOrderPrice: Int,
    val rating: Double,
    val offerPercentage: Int,
    val duration: Int,
    val currency: String
        )
