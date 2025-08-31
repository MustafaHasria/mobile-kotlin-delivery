package com.ea.eaapp.features.meal.domain.usecase

import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.meal.domain.model.AddOrder
import com.ea.eaapp.features.meal.domain.model.Product
import com.ea.eaapp.features.meal.domain.repository.MealRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class AddOrderUseCase @Inject constructor(
    private val repository: MealRepository
) : BaseUseCase<AddOrder, Flow<DataState<String>>> {
    override suspend fun execute(input: AddOrder): Flow<DataState<String>> {
        return repository.addOrder(input)
    }
}