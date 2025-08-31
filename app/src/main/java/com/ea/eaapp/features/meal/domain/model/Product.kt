package com.ea.eaapp.features.meal.domain.model


data class Product(
    val id: String,
    val name: String,
    val rate: Int,
    val cal: Int,
    val numberOrdered: Int,
    val descreption: String, // description
    val imageUrl: String,
    val sizes: List<ProductSize>,
    val additions: List<ProductAddition>,
)