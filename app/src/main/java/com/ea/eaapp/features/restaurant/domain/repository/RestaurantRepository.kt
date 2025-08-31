package com.ea.eaapp.features.restaurant.domain.repository

import androidx.paging.PagingData
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.markets.domain.model.FavoriteRequest
import com.ea.eaapp.features.restaurant.domain.model.*
import com.google.android.gms.maps.model.LatLng
import kotlinx.coroutines.flow.Flow

interface RestaurantRepository {

    suspend fun getNearRestaurants(latLng: LatLng): Flow<DataState<List<Restaurant>>>

    suspend fun getTopRateRestaurants(latLng: LatLng): Flow<DataState<List<Restaurant>>>

    suspend fun getRestaurants(latLng: LatLng): Flow<PagingData<Restaurant>>

    suspend fun getRestaurantDetails(restaurantRequest: RestaurantRequest): Flow<DataState<Restaurant>>

    suspend fun getRestaurantCategories(restaurantId: String): Flow<DataState<List<RestaurantCategory>>>

    suspend fun getRestaurantProducts(restaurantId: String): Flow<DataState<List<RestaurantMeal>>>

    suspend fun getRestaurantWorkTimes(restaurantId: String): Flow<DataState<List<WorkTime>>>

    suspend fun getRestaurantReviews(restaurantId: String): Flow<PagingData<RestaurantReview>>

    suspend fun getFilter(): Filter
    suspend fun addFavoriteRestaurant (RestaurantId: String): Flow<DataState<Unit>>
    suspend fun deleteFavoriteRestaurant (RestaurantId: String): Flow<DataState<Unit>>
}