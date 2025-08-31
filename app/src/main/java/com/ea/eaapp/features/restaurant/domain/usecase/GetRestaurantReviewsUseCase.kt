package com.ea.eaapp.features.restaurant.domain.usecase

import androidx.paging.PagingData
import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.restaurant.domain.model.RestaurantReview
import com.ea.eaapp.features.restaurant.domain.repository.RestaurantRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetRestaurantReviewsUseCase @Inject constructor(
    private val repository: RestaurantRepository
) : BaseUseCase<String, Flow<PagingData<RestaurantReview>>> {

    override suspend fun execute(input: String): Flow<PagingData<RestaurantReview>> {
        return repository.getRestaurantReviews(input)
    }
}