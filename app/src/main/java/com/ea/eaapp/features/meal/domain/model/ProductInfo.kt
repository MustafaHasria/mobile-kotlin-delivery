package com.ea.eaapp.features.meal.domain.model

data class ProductInfo(
    val id: String,
    val imageUrl: String,
    val name: String,
    val price: Int,
    var count: Int = 0
)