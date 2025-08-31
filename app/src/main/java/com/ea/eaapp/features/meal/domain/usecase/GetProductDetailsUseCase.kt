package com.ea.eaapp.features.meal.domain.usecase

import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.meal.domain.model.Product
import com.ea.eaapp.features.meal.domain.repository.MealRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetProductDetailsUseCase @Inject constructor(
    private val repository: MealRepository
) : BaseUseCase<String, Flow<DataState<Product>>> {
    override suspend fun execute(input: String): Flow<DataState<Product>> {
        return repository.getProductDetails(input)
    }
}