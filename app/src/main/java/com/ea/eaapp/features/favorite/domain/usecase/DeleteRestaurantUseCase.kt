package com.ea.eaapp.features.favorite.domain.usecase

import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.favorite.domain.repository.FavoriteRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class DeleteRestaurantUseCase @Inject constructor(
    private val repository: FavoriteRepository
):BaseUseCase<String , Flow<DataState<Unit>>> {
    override suspend fun execute(input: String): Flow<DataState<Unit>> {
        return repository.deleteRestaurant(input)
    }
}