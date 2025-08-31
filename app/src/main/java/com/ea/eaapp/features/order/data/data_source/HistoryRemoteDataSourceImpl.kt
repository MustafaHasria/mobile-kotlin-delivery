package com.ea.eaapp.features.order.data.data_source

import com.ea.eaapp.api.EAApi
import com.ea.eaapp.core.generic.dto.ResponseDto
import com.ea.eaapp.features.order.data.request.AddRestaurantReviewRequestDTo
import com.ea.eaapp.features.order.data.response.*
import javax.inject.Inject

class HistoryRemoteDataSourceImpl @Inject constructor(
    private val api: EAApi,
) : HistoryRemoteDataSource {
    override suspend fun getOrderHistory(
        token: String,
        status: Int,
    ): ResponseDto<List<OrderHistoryResponseDto>> {
        return api.getOrderHistory(token, status)
    }

    override suspend fun getCanceledOrderDetails(
        token: String,
        orderId: String,
    ): ResponseDto<CanceledOrderDetailsResponseDto> {
        return api.getCanceledOrderDetails(
            token = token,
            orderId = orderId
        )
    }

    override suspend fun getDeliveredOrderDetails(
        token: String,
        orderId: String,
    ): ResponseDto<DeliveredOrderDetailsResponseDto> {
        return api.getDeliveredOrderDetails(
            token = token,
            orderId = orderId
        )
    }

    override suspend fun getOnProgressOrderDetails(
        token: String,
        orderId: String,
    ): ResponseDto<OnProgressOrderDetailsResponseDto> {
        return api.getOnProgressOrderDetails(
            token = token,
            orderId = orderId
        )
    }

    override suspend fun getOrderQRCode(
        token: String,
        orderId: String,
        orderNumber: String,
    ): ResponseDto<String> {
        return api.getOrderQRCode(
            token = token,
            orderId = orderId,
            orderNumber = orderNumber
        )
    }

    override suspend fun addRestaurantReview(
        token: String,
        model: AddRestaurantReviewRequestDTo,
    ): ResponseDto<Unit> {
        return api.addRestaurantReview(
            token = token,
            model = model,
        )
    }
}