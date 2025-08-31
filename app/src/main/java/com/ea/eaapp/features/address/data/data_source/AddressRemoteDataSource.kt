package com.ea.eaapp.features.address.data.data_source

import com.ea.eaapp.core.generic.dto.ResponseDto
import com.ea.eaapp.features.address.data.request.AddAddressRequestDto
import com.ea.eaapp.features.address.data.request.UpdateAddressRequestDto
import com.ea.eaapp.features.address.data.response.AddressDetailsResponseDto
import com.ea.eaapp.features.address.data.response.AddressNameResponseDto
import com.ea.eaapp.features.address.data.response.AddressResponseDto


interface AddressRemoteDataSource {

    suspend fun addAddress(
        token: String,
        model: AddAddressRequestDto
    ): ResponseDto<Unit>

    suspend fun updateAddress(
        token: String,
        model: UpdateAddressRequestDto
    ): ResponseDto<Unit>

    suspend fun getUserAddresses(
        token: String,
        role: Int
    ): ResponseDto<List<AddressNameResponseDto>>

    suspend fun getAddressDetails(
        token: String,
        addressId: String
    ): ResponseDto<AddressDetailsResponseDto>

    suspend fun deleteAddress(token: String, addressId: String): ResponseDto<Unit>
}
