package com.ea.eaapp.features.favorite.data.data_source

import com.ea.eaapp.api.EAApi
import com.ea.eaapp.core.generic.dto.ResponseDto
import com.ea.eaapp.features.favorite.data.response.MarketResponseDto
import com.ea.eaapp.features.favorite.data.response.RestaurantResponseDto
import javax.inject.Inject

class FavoriteRemoteDataSourceImpl @Inject constructor(
    private val api : EAApi
) : FavoriteRemoteDataSource{
    override suspend fun getFavoriteRestaurant(
        token: String,
        pageNumber: Int,
    ): ResponseDto<List<RestaurantResponseDto>> {
        return api.getFavoriteRestaurants(token = token , pageNumber = pageNumber)
    }

    override suspend fun getFavoriteMarket(
        token: String,
        pageNumber: Int,
    ): ResponseDto<List<MarketResponseDto>> {
        return api.getFavoriteMarkets(token = token , pageNumber = pageNumber)
    }

    override suspend fun addRestaurant(
        token: String,
        RestaurantId: String,
    ): ResponseDto<Unit> {
        return api.addFavoriteRestaurant(
            token = token,
            model = RestaurantId
        )
    }

    override suspend fun deleteRestaurant(
        token: String,
        RestaurantId: String,
    ): ResponseDto<Unit> {
        return api.deleteFavoriteRestaurant(
            token = token,
            favoriteRestaurantId = RestaurantId
        )
    }
}