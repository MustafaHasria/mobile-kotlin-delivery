package com.ea.eaapp.features.meal.domain.model

import com.ea.eaapp.features.address.data.request.AddAddressRequestDto

data class AddOrder(
    val address: TempAddress?,
    val addressId: String?,
    val notes: String,
    val orderItems: List<OrderItem>,
    val comboOffers: List<ComboOffer>
)