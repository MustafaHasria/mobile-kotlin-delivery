package com.ea.eaapp.features.restaurant.domain.usecase

import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.restaurant.domain.model.RestaurantMeal
import com.ea.eaapp.features.restaurant.domain.model.RestaurantProduct
import com.ea.eaapp.features.restaurant.domain.repository.RestaurantRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetRestaurantProductsUseCase @Inject constructor(
    private val repository: RestaurantRepository
) : BaseUseCase<String, Flow<DataState<List<RestaurantMeal>>>> {
    override suspend fun execute(input: String): Flow<DataState<List<RestaurantMeal>>> {
        return repository.getRestaurantProducts(input)
    }

}