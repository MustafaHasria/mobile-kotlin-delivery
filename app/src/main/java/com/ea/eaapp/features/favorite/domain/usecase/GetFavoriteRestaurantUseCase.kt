package com.ea.eaapp.features.favorite.domain.usecase

import androidx.paging.PagingData
import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.favorite.domain.model.Restaurant
import com.ea.eaapp.features.favorite.domain.repository.FavoriteRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetFavoriteRestaurantUseCase@Inject constructor(
    private val repository:FavoriteRepository
    ) :BaseUseCase<Unit , Flow<PagingData<Restaurant>>>{
    override suspend fun execute(input: Unit): Flow<PagingData<Restaurant>> {
        return repository.getFavoriteRestaurants()
    }

}