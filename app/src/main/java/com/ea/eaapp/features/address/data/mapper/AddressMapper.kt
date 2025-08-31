package com.ea.eaapp.features.address.data.mapper

import com.ea.eaapp.features.address.data.request.AddAddressRequestDto
import com.ea.eaapp.features.address.data.request.UpdateAddressRequestDto
import com.ea.eaapp.features.address.data.response.AddressDetailsResponseDto
import com.ea.eaapp.features.address.data.response.AddressNameResponseDto
import com.ea.eaapp.features.address.data.response.AddressResponseDto
import com.ea.eaapp.features.address.domain.model.*

//region Add Address

fun AddAddressRequestDto.mapFromModel() = AddAddress(
    latitude = this.latitude,
    longitude = this.longitude,
    floor = this.floor,
    building = this.building,
    apartment = this.apartment,
    nearTo = this.nearTo,
    addressPhoneNumber = this.addressPhoneNumber,
    name = this.name,
    role = this.role,
)

fun AddAddress.mapFromDomain() = AddAddressRequestDto(
    latitude = this.latitude,
    longitude = this.longitude,
    floor = this.floor,
    building = this.building,
    apartment = this.apartment,
    nearTo = this.nearTo,
    addressPhoneNumber = this.addressPhoneNumber,
    name = this.name,
    role = this.role,
)

//endregion

//region Update Address

fun UpdateAddressRequestDto.mapFromModel() = UpdateAddress(
    id = this.id,
    latitude = this.latitude,
    longitude = this.longitude,
    floor = this.floor,
    building = this.building,
    apartment = this.apartment,
    nearTo = this.nearTo,
    addressPhoneNumber = this.addressPhoneNumber,
    name = this.name,
    role = this.role,
)

fun UpdateAddress.mapFromDomain() = UpdateAddressRequestDto(
    id = this.id,
    latitude = this.latitude,
    longitude = this.longitude,
    floor = this.floor,
    building = this.building,
    apartment = this.apartment,
    nearTo = this.nearTo,
    addressPhoneNumber = this.addressPhoneNumber,
    name = this.name,
    role = this.role,
)

//endregion

//region Address

fun AddressResponseDto.mapFromModel() = Address(
    latitude = this.latitude,
    longitude = this.longitude,
    floor = this.floor,
    building = this.building,
    apartment = this.apartment,
    nearTo = this.nearTo,
    addressPhoneNumber = this.addressPhoneNumber,
    name = this.name,
)

fun Address.mapFromDomain() = AddressResponseDto(
    latitude = this.latitude,
    longitude = this.longitude,
    floor = this.floor,
    building = this.building,
    apartment = this.apartment,
    nearTo = this.nearTo,
    addressPhoneNumber = this.addressPhoneNumber,
    name = this.name,
)

fun List<AddressResponseDto>.mapFromListModel2(): List<Address> {
    return this.map {
        it.mapFromModel()
    }
}

fun List<Address>.mapFromListDomain2(): List<AddressResponseDto> {
    return this.map {
        it.mapFromDomain()
    }
}

//endregion

//region Address Name

fun AddressNameResponseDto.mapFromModel() = AddressName(
    addressId = this.addressId,
    name = this.name
)

fun AddressName.mapFromDomain() = AddressNameResponseDto(
    addressId = this.addressId,
    name = this.name
)

fun List<AddressNameResponseDto>.mapFromListModel3(): List<AddressName> {
    return this.map {
        it.mapFromModel()
    }
}

fun List<AddressName>.mapFromListDomain3(): List<AddressNameResponseDto> {
    return this.map {
        it.mapFromDomain()
    }
}

//endregion

//region Address Details

fun AddressDetailsResponseDto.mapFromModel() = AddressDetails(
    latitude = this.latitude,
    longitude = this.longitude,
    floor = this.floor,
    building = this.building,
    apartment = this.apartment,
    nearTo = this.nearTo,
    addressPhoneNumber = this.addressPhoneNumber,
    name = this.name,
    phoneConfirmed = this.phoneConfirmed
)

fun AddressDetails.mapFromDomain() = AddressDetailsResponseDto(
    latitude = this.latitude,
    longitude = this.longitude,
    floor = this.floor,
    building = this.building,
    apartment = this.apartment,
    nearTo = this.nearTo,
    addressPhoneNumber = this.addressPhoneNumber,
    name = this.name,
    phoneConfirmed = this.phoneConfirmed
)

//endregion