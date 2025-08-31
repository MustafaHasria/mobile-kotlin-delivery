package com.ea.eaapp.features.order.domain.model

data class CanceledProduct(
    val id: String,
    val name:String,
    val imageUrl: String,
    val quantity: Int,
    val total: Int
)
