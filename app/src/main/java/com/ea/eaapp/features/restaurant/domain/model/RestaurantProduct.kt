package com.ea.eaapp.features.restaurant.domain.model

data class RestaurantProduct(
    val id: String,
    val name: String,
    val numOfOrders: Int,
    val imageUrl: String,
    val cal: Int,
    val rate: Double,
    val price: Double,
    val displayType: Int // 0,1,2
)