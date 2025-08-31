package com.ea.eaapp.features.address.domain.usecase

import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.address.domain.model.UpdateAddress
import com.ea.eaapp.features.address.domain.repository.AddressRepository
import com.ea.eaapp.features.common.state_render.DataState
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UpdateAddressUseCase @Inject constructor(
    private val addressRepository: AddressRepository
) : BaseUseCase<UpdateAddress, Flow<DataState<Unit>>> {

    override suspend fun execute(input: UpdateAddress): Flow<DataState<Unit>> {
        return addressRepository.updateAddress(input)
    }
}