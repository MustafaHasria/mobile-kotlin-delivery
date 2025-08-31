package com.ea.eaapp.features.restaurant.domain.usecase

import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.restaurant.domain.model.Filter
import com.ea.eaapp.features.restaurant.domain.repository.RestaurantRepository
import javax.inject.Inject

class GetFilterUseCase @Inject constructor(
    private val repository: RestaurantRepository
) : BaseUseCase<Unit, Filter> {

    override suspend fun execute(input: Unit): Filter {
        return repository.getFilter()
    }
}