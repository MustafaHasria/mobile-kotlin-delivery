package com.ea.eaapp.features.special_order.data.mapper

import com.ea.eaapp.core.functions.orEmpty
import com.ea.eaapp.core.functions.orZero
import com.ea.eaapp.features.search.data.response.SearchResponseDto
import com.ea.eaapp.features.search.domain.model.Search
import com.ea.eaapp.features.special_order.data.request.AddSpecialOrderRequestDto
import com.ea.eaapp.features.special_order.domain.model.AddSpecialOrder

//region AddSpecial Order

fun AddSpecialOrderRequestDto.mapFromModel() = AddSpecialOrder(
    isPackage = this.isPackage,
    shopName = this.shopName,
    orderDetails = this.orderDetails,
    paymentType = this.paymentType,
    note = this.note.orEmpty(),
    receiveLocationLat = this.receiveLocationLat.orZero(),
    receiveLocationLong = this.receiveLocationLong.orZero(),
    destinationLocationLat = this.destinationLocationLat.orZero(),
    destinationLocationLong = this.destinationLocationLong.orZero(),
    receiveAddressId = this.receiveAddressId.orEmpty(),
    destinationAddressId = this.destinationAddressId.orEmpty(),
    discountCodeId = this.dsicountCodeId.orEmpty(),
)

fun AddSpecialOrder.mapFromDomain() = AddSpecialOrderRequestDto(
    isPackage = this.isPackage,
    shopName = this.shopName,
    orderDetails = this.orderDetails,
    paymentType = this.paymentType,
    note = this.note,
    receiveLocationLat = this.receiveLocationLat,
    receiveLocationLong = this.receiveLocationLong,
    destinationLocationLat = this.destinationLocationLat,
    destinationLocationLong = this.destinationLocationLong,
    receiveAddressId = this.receiveAddressId,
    destinationAddressId = this.destinationAddressId,
    dsicountCodeId = this.discountCodeId,
)

fun List<AddSpecialOrderRequestDto>.mapFromListModel(): List<AddSpecialOrder> {
    return this.map {
        it.mapFromModel()
    }
}

fun List<AddSpecialOrder>.mapFromListDomain(): List<AddSpecialOrderRequestDto> {
    return this.map {
        it.mapFromDomain()
    }
}

//endregion