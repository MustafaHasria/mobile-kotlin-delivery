package com.ea.eaapp.features.meal.domain.usecase

import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.meal.domain.model.ProductInfo
import com.ea.eaapp.features.meal.domain.repository.MealRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetProductInfoUseCase @Inject constructor(
    private val repository: MealRepository
) : BaseUseCase<List<String>, Flow<DataState<List<ProductInfo>>>> {
    override suspend fun execute(input: List<String>): Flow<DataState<List<ProductInfo>>> {
        return repository.getProductInfo(input)
    }
}