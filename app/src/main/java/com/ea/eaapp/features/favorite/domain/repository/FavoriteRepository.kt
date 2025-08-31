package com.ea.eaapp.features.favorite.domain.repository

import androidx.paging.PagingData
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.favorite.domain.model.FavoriteMarket
import com.ea.eaapp.features.favorite.domain.model.Restaurant
import kotlinx.coroutines.flow.Flow

interface FavoriteRepository{
    suspend fun getFavoriteRestaurants() : Flow<PagingData<Restaurant>>
    suspend fun getFavoriteMarkets() : Flow<PagingData<FavoriteMarket>>
    suspend fun addRestaurant (RestaurantId: String): Flow<DataState<Unit>>
    suspend fun deleteRestaurant (RestaurantId: String): Flow<DataState<Unit>>
}