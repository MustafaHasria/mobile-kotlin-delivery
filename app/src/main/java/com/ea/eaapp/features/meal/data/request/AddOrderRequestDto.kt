package com.ea.eaapp.features.meal.data.request

import com.ea.eaapp.features.address.data.request.AddAddressRequestDto
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class AddOrderRequestDto(
    val address: TempAddressRequestDto?,
    val addressId: String?,
    val notes: String,
    val orderItems: List<OrderItemRequestDto>,
    val comboOffers: List<ComboOfferRequestDto>
)