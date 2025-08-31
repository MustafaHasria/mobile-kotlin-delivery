package com.ea.eaapp.features.restaurant.domain.usecase

import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.restaurant.domain.model.Restaurant
import com.ea.eaapp.features.restaurant.domain.repository.RestaurantRepository
import com.google.android.gms.maps.model.LatLng
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetTopRateRestaurantsUseCase @Inject constructor(
    private val repository: RestaurantRepository
) : BaseUseCase<LatLng, Flow<DataState<List<Restaurant>>>> {

    override suspend fun execute(input: LatLng): Flow<DataState<List<Restaurant>>> {
        return repository.getTopRateRestaurants(input)
    }
}