package com.ea.eaapp.features.combo.domain.model

import com.ea.eaapp.features.combo.data.response.ComboCategoryResponseDto

data class ComboOffer(
    val id: String,
    val expireDate: String,
    val price: Int,
    val imageUrl: String?,
    val productsCount: Int,
    val description: String,
    val rate: Int,
    val noOfOrders: Int,
    val name: String,
    val categories: List<ComboCategory>,
    val cal: Int = 125,
    )
