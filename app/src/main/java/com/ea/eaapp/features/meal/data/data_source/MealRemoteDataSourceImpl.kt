package com.ea.eaapp.features.meal.data.data_source

import com.ea.eaapp.api.EAApi
import com.ea.eaapp.core.generic.dto.ResponseDto
import com.ea.eaapp.features.meal.data.request.AddOrderRequestDto
import com.ea.eaapp.features.meal.data.response.ProductInfoResponseDto
import com.ea.eaapp.features.meal.data.response.ProductResponseDto
import javax.inject.Inject

class MealRemoteDataSourceImpl @Inject constructor(
    private val api: EAApi
) : MealRemoteDataSource {
    override suspend fun getProductDetails(
        productId: String
    ): ResponseDto<ProductResponseDto> {
        return api.getProductDetails(productId = productId)
    }

    override suspend fun addOrder(
        token: String,
        model: AddOrderRequestDto
    ): ResponseDto<String> {
        return api.addOrder(token = token, model = model)
    }

    override suspend fun getProductInfo(
        token: String,
        ids: List<String>
    ): ResponseDto<List<ProductInfoResponseDto>> {
        return api.getProductsInfo(
            token = token,
            ids = ids
        )
    }
}