package com.ea.eaapp.features.meal.domain.model

data class ProductAddition(
    val id: String,
    val name: String,
    val price: Int,
    var isSelected: Boolean = false
)