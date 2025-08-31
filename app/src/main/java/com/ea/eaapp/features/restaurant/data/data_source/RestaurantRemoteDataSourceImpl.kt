package com.ea.eaapp.features.restaurant.data.data_source

import com.ea.eaapp.api.EAApi
import com.ea.eaapp.core.generic.dto.ResponseDto
import com.ea.eaapp.features.restaurant.data.response.*
import javax.inject.Inject

class RestaurantRemoteDataSourceImpl @Inject constructor(
    private val api: EAApi
) : RestaurantRemoteDataSource {

    override suspend fun getNearRestaurants(
        pageSize: Int,
        userLat: Double,
        userLon: Double
    ): ResponseDto<List<RestaurantResponseDto>> {
        return api.getNearRestaurants(
            pageSize = pageSize,
            userLat = userLat,
            userLon = userLon
        )
    }

    override suspend fun getTopRateRestaurants(
        pageSize: Int,
        userLat: Double,
        userLon: Double
    ): ResponseDto<List<RestaurantResponseDto>> {
        return api.getTopRateRestaurants(
            pageSize = pageSize,
            userLat = userLat,
            userLon = userLon
        )
    }

    override suspend fun getRestaurants(
        pageNumber: Int,
        userLat: Double,
        userLon: Double
    ): ResponseDto<List<RestaurantResponseDto>> {
        return api.getRestaurants(pageNumber, userLat, userLon)
    }

    override suspend fun getRestaurantById(
        restaurantId: String,
        userLat: Double,
        userLon: Double
    ): ResponseDto<RestaurantResponseDto> {
        return api.getRestaurantById(restaurantId, userLat, userLon)
    }

    override suspend fun getRestaurantCategories(
        restaurantId: String,
    ): ResponseDto<List<RestaurantCategoryResponseDto>> {
        return api.getRestaurantCategories(restaurantId)
    }

    override suspend fun getProductsByRestaurantId(
        restaurantId: String
    ): ResponseDto<List<RestaurantMealResponseDto>> {
        return api.getProductByRestaurantId(restaurantId)
    }

    override suspend fun getRestaurantWorkTimes(
        restaurantId: String
    ): ResponseDto<List<WorkTimeResponseDto>> {
        return api.getRestaurantWorkTimes(restaurantId)
    }

    override suspend fun getRestaurantReviews(
        pageNumber: Int,
        restaurantId: String
    ): ResponseDto<List<RestaurantReviewResponseDto>> {
        return api.getRestaurantReviews(
            restaurantId = restaurantId,
            pageNumber = pageNumber
        )
    }

    override suspend fun getRestaurantsFilter(): FilterResponseDto {
        return FilterResponseDto(
            categories = listOf(),
            popular = listOf(),
            sortBy = listOf(),
        )
    }

    override suspend fun addFavoriteRestaurant(
        token: String,
        RestaurantId: String,
    ): ResponseDto<Unit> {
        return api.addFavoriteRestaurant(
            token = token,
            model = RestaurantId
        )
    }

    override suspend fun deleteFavoriteRestaurant(
        token: String,
        RestaurantId: String,
    ): ResponseDto<Unit> {
        return api.deleteFavoriteRestaurant(
            token = token,
            favoriteRestaurantId = RestaurantId
        )
    }

}