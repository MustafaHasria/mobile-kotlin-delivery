package com.ea.eaapp.features.order.domain.repository

import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.order.domain.model.*
import kotlinx.coroutines.flow.Flow


interface OrderRepository {
    suspend fun getOrderHistory(status:Int) : Flow<DataState<List<OrderHistory>>>

    suspend fun getCanceledOrderDetails(orderId:String) : Flow<DataState<CanceledOrderDetails>>

    suspend fun getDeliveredOrderDetails(orderId:String) : Flow<DataState<DeliveredOrderDetails>>

    suspend fun getOnProgressOrderDetails(orderId:String) : Flow<DataState<OnProgressOrderDetails>>

    suspend fun getOrderQRCode(qrCodeRequest: QRCodeRequest) : Flow<DataState<String>>

    suspend fun AddRestaurantReview(model: AddRestaurantReview) : Flow<DataState<Unit>>

}