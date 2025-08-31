package com.ea.eaapp.features.restaurant.domain.model

data class Filter(
    val categories: List<Category>,
    val popular: List<Category>,
    val sortBy: List<Category>,
)

data class Category(
    val id: Int,
    val name: String,
    var isSelected: Boolean
)