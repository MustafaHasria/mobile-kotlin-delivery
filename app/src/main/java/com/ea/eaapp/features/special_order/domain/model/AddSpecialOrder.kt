package com.ea.eaapp.features.special_order.domain.model

data class AddSpecialOrder(
    val isPackage: Boolean,
    val shopName: String,
    val orderDetails: String,
    val paymentType: Int, // if is 0 cash | if is 1 electric payment
    val note: String,
    val receiveLocationLat: Double,
    val receiveLocationLong: Double,
    val destinationLocationLat: Double,
    val destinationLocationLong: Double,
    val receiveAddressId: String,
    val destinationAddressId: String,
    val discountCodeId: String
)