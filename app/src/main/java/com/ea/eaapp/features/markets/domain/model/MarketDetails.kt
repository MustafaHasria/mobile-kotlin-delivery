package com.ea.eaapp.features.markets.domain.model

data class MarketDetails(
    val imageUrl:String,
    val backgroundImageUrl:String,
    val name:String,
    val reviewsCount:Int,
    val rate:Int,
    val isOpen: Boolean,
    val cityName:String,
    val minimumOrderPrice:Int,
    val deliveryCost:Int,
)

