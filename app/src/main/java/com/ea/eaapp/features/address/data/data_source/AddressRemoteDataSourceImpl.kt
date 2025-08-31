package com.ea.eaapp.features.address.data.data_source

import com.ea.eaapp.api.EAApi
import com.ea.eaapp.core.generic.dto.ResponseDto
import com.ea.eaapp.features.address.data.request.AddAddressRequestDto
import com.ea.eaapp.features.address.data.request.UpdateAddressRequestDto
import com.ea.eaapp.features.address.data.response.AddressDetailsResponseDto
import com.ea.eaapp.features.address.data.response.AddressNameResponseDto
import javax.inject.Inject

class AddressRemoteDataSourceImpl @Inject constructor(
    private val api: EAApi
) : AddressRemoteDataSource {

    override suspend fun addAddress(
        token: String,
        model: AddAddressRequestDto
    ): ResponseDto<Unit> {
        return api.addAddress(token = token, model = model)
    }

    override suspend fun updateAddress(
        token: String,
        model: UpdateAddressRequestDto
    ): ResponseDto<Unit> {
        return api.updateAddress(token = token, model = model)
    }

    override suspend fun getUserAddresses(
        token: String,
        role: Int
    ): ResponseDto<List<AddressNameResponseDto>> {
        return api.getUserAddresses(token = token, role = role)
    }

    override suspend fun getAddressDetails(
        token: String,
        addressId: String
    ): ResponseDto<AddressDetailsResponseDto> {
        return api.getAddressDetails(token = token, addressId = addressId)
    }

    override suspend fun deleteAddress(
        token: String,
        addressId: String
    ): ResponseDto<Unit> {
        return api.deleteAddress(token = token, addressId = addressId)
    }
}