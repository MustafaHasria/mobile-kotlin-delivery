package com.ea.eaapp.features.restaurant.domain.usecase

import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.restaurant.domain.model.Restaurant
import com.ea.eaapp.features.restaurant.domain.model.RestaurantRequest
import com.ea.eaapp.features.restaurant.domain.repository.RestaurantRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject


class GetRestaurantDetailsUseCase @Inject constructor(
    private val repository: RestaurantRepository
) : BaseUseCase<RestaurantRequest, Flow<DataState<Restaurant>>> {
    override suspend fun execute(input: RestaurantRequest): Flow<DataState<Restaurant>> {
        return repository.getRestaurantDetails(input)
    }

}