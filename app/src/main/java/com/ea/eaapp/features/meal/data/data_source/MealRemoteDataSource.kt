package com.ea.eaapp.features.meal.data.data_source

import com.ea.eaapp.core.generic.dto.ResponseDto
import com.ea.eaapp.features.meal.data.request.AddOrderRequestDto
import com.ea.eaapp.features.meal.data.response.ProductInfoResponseDto
import com.ea.eaapp.features.meal.data.response.ProductResponseDto

interface MealRemoteDataSource {
    suspend fun getProductDetails(productId: String): ResponseDto<ProductResponseDto>

    suspend fun addOrder(token: String, model: AddOrderRequestDto): ResponseDto<String>
    suspend fun getProductInfo(token: String, ids: List<String>): ResponseDto<List<ProductInfoResponseDto>>
}

