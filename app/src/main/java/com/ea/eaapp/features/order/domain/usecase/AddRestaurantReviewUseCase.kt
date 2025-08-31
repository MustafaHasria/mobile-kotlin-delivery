package com.ea.eaapp.features.order.domain.usecase

import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.order.domain.model.AddRestaurantReview
import com.ea.eaapp.features.order.domain.repository.OrderRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class AddRestaurantReviewUseCase @Inject constructor(
    private val repository: OrderRepository
):BaseUseCase<AddRestaurantReview , Flow<DataState<Unit>>> {
    override suspend fun execute(input: AddRestaurantReview): Flow<DataState<Unit>> {
        return repository.AddRestaurantReview(input)
    }
}