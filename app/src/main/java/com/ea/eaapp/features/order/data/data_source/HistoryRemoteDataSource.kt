package com.ea.eaapp.features.order.data.data_source

import com.ea.eaapp.core.generic.dto.ResponseDto
import com.ea.eaapp.features.order.data.request.AddRestaurantReviewRequestDTo
import com.ea.eaapp.features.order.data.response.*

interface HistoryRemoteDataSource {

    suspend fun getOrderHistory(
        token: String,
        status: Int,
    ): ResponseDto<List<OrderHistoryResponseDto>>

    suspend fun getCanceledOrderDetails(
        token: String,
        orderId: String,
    ): ResponseDto<CanceledOrderDetailsResponseDto>

    suspend fun getDeliveredOrderDetails(
        token: String,
        orderId: String,
    ): ResponseDto<DeliveredOrderDetailsResponseDto>

    suspend fun getOnProgressOrderDetails(
        token: String,
        orderId: String,
    ): ResponseDto<OnProgressOrderDetailsResponseDto>

    suspend fun getOrderQRCode(
        token: String,
        orderId: String,
        orderNumber: String,
    ): ResponseDto<String>

    suspend fun addRestaurantReview(
        token: String,
        model: AddRestaurantReviewRequestDTo
    ): ResponseDto<Unit>


}