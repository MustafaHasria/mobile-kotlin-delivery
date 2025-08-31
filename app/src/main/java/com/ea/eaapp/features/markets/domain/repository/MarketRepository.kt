package com.ea.eaapp.features.markets.domain.repository

import androidx.paging.PagingData
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.markets.domain.model.*
import com.google.android.gms.maps.model.LatLng
import kotlinx.coroutines.flow.Flow

interface MarketRepository {
    suspend fun getMarkets(latLng: LatLng): Flow<PagingData<Market>>
    suspend fun getMarketDetails(marketRequest : MarketRequest): Flow<DataState<MarketDetails>>
    suspend fun getMarketCategoryByMarketId(marketId: String): Flow<DataState<List<MarketCategory>>>
    suspend fun getMarketSubCategoryByMarketId(marketCategoryRequest: MarketCategoryRequest): Flow<DataState<List<MarketSubCategory>>>
    suspend fun getMarketSubCategoryWithProduct(marketCategoryRequest: MarketCategoryRequest): Flow<DataState<List<MarketProductPart>>>
    suspend fun getMarketReview(market: String): Flow<PagingData<MarketReview>>
    suspend fun getMarketProductDetails(productId: String): Flow<DataState<MarketProduct>>
    suspend fun addFavoriteMarket (model:FavoriteRequest): Flow<DataState<Unit>>
    suspend fun deleteFavoriteMarket (model:FavoriteRequest): Flow<DataState<Unit>>
}