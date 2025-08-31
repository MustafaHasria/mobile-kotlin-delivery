package com.ea.eaapp.features.combo.domain.model

data class ComboProduct(
    val id: String,
    val name: String,
    val numOfOrders: Int,
    val imageUrl: String,
    val cal: Int,
    val rate: Int,
    val displayType: Int,
    var isSelected: Boolean = false
)