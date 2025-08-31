package com.ea.eaapp.features.address.domain.usecase

import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.address.domain.model.AddAddress
import com.ea.eaapp.features.address.domain.repository.AddressRepository
import com.ea.eaapp.features.common.state_render.DataState
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class AddAddressUseCase @Inject constructor(
    private val addressRepository: AddressRepository
) : BaseUseCase<AddAddress, Flow<DataState<Unit>>> {

    override suspend fun execute(input: AddAddress): Flow<DataState<Unit>> {
        return addressRepository.addAddress(input)
    }
}