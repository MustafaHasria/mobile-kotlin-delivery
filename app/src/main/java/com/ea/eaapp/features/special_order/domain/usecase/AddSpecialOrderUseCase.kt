package com.ea.eaapp.features.special_order.domain.usecase

import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.special_order.domain.model.AddSpecialOrder
import com.ea.eaapp.features.special_order.domain.repository.SpecialOrderRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class AddSpecialOrderUseCase @Inject constructor(
    private val repository: SpecialOrderRepository
) : BaseUseCase<AddSpecialOrder, Flow<DataState<String>>> {

    override suspend fun execute(input: AddSpecialOrder): Flow<DataState<String>> {
        return repository.addSpecialOrder(input)
    }
}