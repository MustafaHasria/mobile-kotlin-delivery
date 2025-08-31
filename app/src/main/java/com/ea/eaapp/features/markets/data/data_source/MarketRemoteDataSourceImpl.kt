package com.ea.eaapp.features.markets.data.data_source

import com.ea.eaapp.api.EAApi
import com.ea.eaapp.core.generic.dto.ResponseDto
import com.ea.eaapp.features.markets.data.request.FavoriteRequestDto
import com.ea.eaapp.features.markets.data.response.*
import javax.inject.Inject

class MarketRemoteDataSourceImpl @Inject constructor(
    private val api: EAApi
) :MarketRemoteDataSource {
    override suspend fun getMarkets(
        pageNumber: Int,
        userLat: Double,
        userLon: Double,
    ): ResponseDto<List<MarketResponseDto>> {
        return api.getMarkets(
            pageNumber = pageNumber,
            userLat = userLat,
            userLon = userLon
        )
    }

    override suspend fun getMarketDetails(
        marketId: String,
        userLat: Double,
        userLon: Double,
    ): ResponseDto<MarketDetailsResponseDto> {
        return api.getMarketById(
            marketId = marketId,
            userLat = userLat,
            userLon = userLon
        )
    }

    override suspend fun getMarketCategoryByMarketId(
        marketId: String,
    ): ResponseDto<List<MarketCategoryResponseDto>> {
        return api.getMarketCategoryByMarketId(
            marketId = marketId
        )
    }

    override suspend fun getMarketSubCategoryByMarketId(
        marketId: String,
        categoryId: Int,
    ): ResponseDto<List<MarketSubCategoryResponseDto>> {
        return api.getMarketSubCategoryByMarketId(
            marketId = marketId,
            categoryId = categoryId
        )
    }

    override suspend fun getMarketSubCategoryWithProduct(
        marketId: String,
        categoryId: Int,
    ): ResponseDto<List<MarketProductPartResponseDto>> {
        return api.getMarketSubCategoryWithProduct(
            marketId = marketId,
            categoryId = categoryId
        )
    }

    override suspend fun getMarketReview(
        marketId: String,
        pageNumber: Int,
    ): ResponseDto<List<MarketReviewResponseDto>> {
        return api.getMarketReview(
            marketId = marketId,
            pageNumber = pageNumber
        )
    }

    override suspend fun getMarketProductDetails(
        productId: String,
    ): ResponseDto<MarketProductResponseDto> {
        return api.getMarketProductDetails(
            productId= productId
        )
    }

    override suspend fun addFavoriteMarket(
        token: String,
        model: FavoriteRequestDto,
    ): ResponseDto<Unit> {
        return api.addFavoriteMarket(
            token = token,
            model = model.MarketId
        )
    }

    override suspend fun deleteFavoriteMarket(
        token: String,
        model: FavoriteRequestDto,
    ): ResponseDto<Unit> {
        return api.deleteFavoriteMarket(
            token = token,
            model = model.MarketId
        )
    }


}

