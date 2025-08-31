package com.ea.eaapp.features.address.domain.usecase

import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.address.domain.model.AddressName
import com.ea.eaapp.features.address.domain.repository.AddressRepository
import com.ea.eaapp.features.common.state_render.DataState
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetUseAddressesUseCase @Inject constructor(
    private val addressRepository: AddressRepository
) : BaseUseCase<Unit, Flow<DataState<List<AddressName>>>> {

    override suspend fun execute(input: Unit): Flow<DataState<List<AddressName>>> {
        return addressRepository.getUserAddresses()
    }
}