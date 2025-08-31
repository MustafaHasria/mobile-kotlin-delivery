package com.ea.eaapp.features.markets.data.data_source

import com.ea.eaapp.core.generic.dto.ResponseDto
import com.ea.eaapp.features.markets.data.request.FavoriteRequestDto
import com.ea.eaapp.features.markets.data.response.*

interface MarketRemoteDataSource {

    suspend fun getMarkets(
        pageNumber: Int,
        userLat: Double,
        userLon: Double
    ): ResponseDto<List<MarketResponseDto>>

    suspend fun getMarketDetails(
        marketId: String,
        userLat: Double,
        userLon: Double
    ): ResponseDto<MarketDetailsResponseDto>

    suspend fun getMarketCategoryByMarketId(
        marketId: String
    ): ResponseDto<List<MarketCategoryResponseDto>>

    suspend fun getMarketSubCategoryByMarketId(
        marketId: String,
        categoryId: Int
    ): ResponseDto<List<MarketSubCategoryResponseDto>>

    suspend fun getMarketSubCategoryWithProduct(
        marketId: String,
        categoryId: Int
    ): ResponseDto<List<MarketProductPartResponseDto>>

    suspend fun getMarketReview(
        marketId: String,
        pageNumber: Int
    ): ResponseDto<List<MarketReviewResponseDto>>

    suspend fun getMarketProductDetails(
        productId: String,
    ): ResponseDto<MarketProductResponseDto>

    suspend fun addFavoriteMarket(
        token: String,
        model: FavoriteRequestDto,
    ): ResponseDto<Unit>

    suspend fun deleteFavoriteMarket(
        token: String,
        model: FavoriteRequestDto,
    ): ResponseDto<Unit>



}