package com.ea.eaapp.features.order.domain.usecase

import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.order.domain.model.ListOrderHistory
import com.ea.eaapp.features.order.domain.model.OrderHistory
import com.ea.eaapp.features.order.domain.repository.OrderRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class OrderHistoryUseCase @Inject constructor(
    private val orderRepository: OrderRepository
):BaseUseCase<Int,Flow<DataState<List<OrderHistory>>>> {
    override suspend fun execute(status:Int): Flow<DataState<List<OrderHistory>>> {
        return orderRepository.getOrderHistory(status)
    }
}