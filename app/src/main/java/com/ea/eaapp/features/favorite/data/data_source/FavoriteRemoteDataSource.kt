package com.ea.eaapp.features.favorite.data.data_source

import com.ea.eaapp.core.generic.dto.ResponseDto
import com.ea.eaapp.features.favorite.data.response.MarketResponseDto
import com.ea.eaapp.features.favorite.data.response.RestaurantResponseDto

interface FavoriteRemoteDataSource {

    suspend fun getFavoriteRestaurant(
        token : String,
        pageNumber : Int
    ) : ResponseDto<List<RestaurantResponseDto>>

    suspend fun getFavoriteMarket(
        token : String,
        pageNumber : Int
    ) : ResponseDto<List<MarketResponseDto>>

    suspend fun addRestaurant(
        token: String,
        RestaurantId: String,
    ): ResponseDto<Unit>

    suspend fun deleteRestaurant(
        token: String,
        RestaurantId: String,
    ): ResponseDto<Unit>

}