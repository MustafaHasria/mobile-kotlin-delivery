package com.ea.eaapp.features.restaurant.data.data_source

import com.ea.eaapp.core.generic.dto.ResponseDto
import com.ea.eaapp.features.restaurant.data.response.*

interface RestaurantRemoteDataSource {

    suspend fun getNearRestaurants(
        pageSize: Int,
        userLat: Double,
        userLon: Double
    ): ResponseDto<List<RestaurantResponseDto>>

    suspend fun getTopRateRestaurants(
        pageSize: Int,
        userLat: Double,
        userLon: Double
    ): ResponseDto<List<RestaurantResponseDto>>

    suspend fun getRestaurants(
        pageNumber: Int,
        userLat: Double,
        userLon: Double
    ): ResponseDto<List<RestaurantResponseDto>>

    suspend fun getRestaurantById(
        restaurantId: String,
        userLat: Double,
        userLon: Double
    ): ResponseDto<RestaurantResponseDto>

    suspend fun getRestaurantCategories(
        restaurantId: String,
    ): ResponseDto<List<RestaurantCategoryResponseDto>>

    suspend fun getProductsByRestaurantId(
        restaurantId: String
    ): ResponseDto<List<RestaurantMealResponseDto>>

    suspend fun getRestaurantWorkTimes(restaurantId: String): ResponseDto<List<WorkTimeResponseDto>>

    suspend fun getRestaurantReviews(pageNumber: Int, restaurantId: String): ResponseDto<List<RestaurantReviewResponseDto>>

    suspend fun getRestaurantsFilter(): FilterResponseDto

    suspend fun addFavoriteRestaurant(
        token: String,
        RestaurantId: String,
    ): ResponseDto<Unit>

    suspend fun deleteFavoriteRestaurant(
        token: String,
        RestaurantId: String,
    ): ResponseDto<Unit>

}

