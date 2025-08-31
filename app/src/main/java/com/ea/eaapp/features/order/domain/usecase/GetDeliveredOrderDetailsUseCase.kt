package com.ea.eaapp.features.order.domain.usecase

import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.order.domain.model.DeliveredOrderDetails
import com.ea.eaapp.features.order.domain.repository.OrderRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetDeliveredOrderDetailsUseCase @Inject constructor(
    private val repository: OrderRepository
): BaseUseCase<String , Flow<DataState<DeliveredOrderDetails>>> {
    override suspend fun execute(input: String): Flow<DataState<DeliveredOrderDetails>> {
        return repository.getDeliveredOrderDetails(input)
    }
}