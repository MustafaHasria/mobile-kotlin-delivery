package com.ea.eaapp.features.restaurant.data.response

data class FilterResponseDto(
    val categories: List<CategoryResponseDto>,
    val popular: List<CategoryResponseDto>,
    val sortBy: List<CategoryResponseDto>,
)

data class CategoryResponseDto(
    val id: Int,
    val name: String,
    val isSelected: Boolean
)