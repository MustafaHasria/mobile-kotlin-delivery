package com.ea.eaapp.features.restaurant.domain.usecase

import androidx.paging.PagingData
import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.restaurant.domain.model.Restaurant
import com.ea.eaapp.features.restaurant.domain.repository.RestaurantRepository
import com.google.android.gms.maps.model.LatLng
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject


class GetRestaurantsUseCase @Inject constructor(
    private val repository: RestaurantRepository
) : BaseUseCase<LatLng, Flow<PagingData<Restaurant>>> {

    override suspend fun execute(input: LatLng): Flow<PagingData<Restaurant>> {
        return repository.getRestaurants(input)
    }
}