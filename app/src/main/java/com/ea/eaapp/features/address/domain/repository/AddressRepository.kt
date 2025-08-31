package com.ea.eaapp.features.address.domain.repository

import com.ea.eaapp.features.address.domain.model.*
import com.ea.eaapp.features.common.state_render.DataState
import kotlinx.coroutines.flow.Flow

interface AddressRepository {

    suspend fun addAddress(domain: AddAddress): Flow<DataState<Unit>>

    suspend fun updateAddress(domain: UpdateAddress): Flow<DataState<Unit>>

    suspend fun getUserAddresses(): Flow<DataState<List<AddressName>>>

    suspend fun getAddressDetails(addressId: String): Flow<DataState<AddressDetails>>

    suspend fun deleteAddress(addressId: String): Flow<DataState<Unit>>
}