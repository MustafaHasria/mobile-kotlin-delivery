package com.ea.eaapp.features.order.data.repository

import android.util.Log
import com.ea.eaapp.core.app.AppPreferences
import com.ea.eaapp.core.network.CheckInternet
import com.ea.eaapp.core.network.ConstantsErrorHandler
import com.ea.eaapp.core.network.handleError
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.order.data.data_source.HistoryRemoteDataSource
import com.ea.eaapp.features.order.data.mapper.*
import com.ea.eaapp.features.order.domain.model.*
import com.ea.eaapp.features.order.domain.repository.OrderRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import kotlin.math.log

class OrderRepositoryImpl @Inject constructor(
    private val orderHistoryRemoteDataSource: HistoryRemoteDataSource,
    private val checkInternet: CheckInternet,
    ) : OrderRepository{
    //get all status of order
    val allStatus = 0
    override suspend fun getOrderHistory(status:Int): Flow<DataState<List<OrderHistory>>> = flow {
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = orderHistoryRemoteDataSource.getOrderHistory(
                    token = AppPreferences.getCurrentToken(),
                    status =status
                )
                if (response.status == 200) {
                    emit(DataState.Success(response.data!!.mapFromListModel4()))
                }else {
                    emit(DataState.Failure(message = response.message))
                }
            }
            catch (exception: Exception) {
                emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.EXCEPTION_MESSAGE)))
            }

        }
        else {
            emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.NO_CONNECTION_INTERNET_MESSAGE)))
        }
    }

    override suspend fun getCanceledOrderDetails(orderId:String): Flow<DataState<CanceledOrderDetails>> =flow{
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = orderHistoryRemoteDataSource.getCanceledOrderDetails(
                    token = AppPreferences.getCurrentToken(),
                    orderId =orderId
                )
                if (response.status == 200) {
                    emit(DataState.Success(response.data!!.mapFromModel1()))
                }else {
                    emit(DataState.Failure(message = response.message))
                }
            }
            catch (exception: Exception) {
                emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.EXCEPTION_MESSAGE)))
            }

        }
        else {
            emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.NO_CONNECTION_INTERNET_MESSAGE)))
        }
    }

    override suspend fun getDeliveredOrderDetails(orderId: String): Flow<DataState<DeliveredOrderDetails>> =flow{
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = orderHistoryRemoteDataSource.getDeliveredOrderDetails(
                    token = AppPreferences.getCurrentToken(),
                    orderId =orderId
                )
                if (response.status == 200) {
                    emit(DataState.Success(response.data!!.mapFromModel5()))
                }else {
                    emit(DataState.Failure(message = response.message))
                }
            }
            catch (exception: Exception) {
                emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.EXCEPTION_MESSAGE)))
            }

        }
        else {
            emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.NO_CONNECTION_INTERNET_MESSAGE)))
        }
    }

    override suspend fun getOnProgressOrderDetails(orderId: String): Flow<DataState<OnProgressOrderDetails>> =flow{
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = orderHistoryRemoteDataSource.getOnProgressOrderDetails(
                    token = AppPreferences.getCurrentToken(),
                    orderId =orderId
                )
                if (response.status == 200) {
                    emit(DataState.Success(response.data!!.mapFromModel6()))
                }else {
                    emit(DataState.Failure(message = response.message))
                }
            }
            catch (exception: Exception) {
                emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.EXCEPTION_MESSAGE)))
            }

        }
        else {
            emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.NO_CONNECTION_INTERNET_MESSAGE)))
        }
    }

    override suspend fun getOrderQRCode(qrCodeRequest: QRCodeRequest): Flow<DataState<String>> =flow {
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = orderHistoryRemoteDataSource.getOrderQRCode(
                    token = AppPreferences.getCurrentToken(),
                    orderId =qrCodeRequest.orderId,
                    orderNumber = qrCodeRequest.orderNumber
                )
                if (response.status == 200) {
                    emit(DataState.Success(response.data!!))
                }else {
                    emit(DataState.Failure(message = response.message))
                }
            }
            catch (exception: Exception) {
                emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.EXCEPTION_MESSAGE)))
            }

        }
        else {
            emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.NO_CONNECTION_INTERNET_MESSAGE)))
        }
    }

    override suspend fun AddRestaurantReview(model: AddRestaurantReview): Flow<DataState<Unit>> =flow {
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = orderHistoryRemoteDataSource.addRestaurantReview(
                    token = AppPreferences.getCurrentToken(),
                    model = model.mapFromDomain7()
                )
                Log.d("Tag","exception.message!!")
                if (response.status == 200) {
                    emit(DataState.Success(Unit))
                }else {
                    emit(DataState.Failure(message = response.message))
                }
            }
            catch (exception: Exception) {
                emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.EXCEPTION_MESSAGE)))
            }

        }
        else {
            emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.NO_CONNECTION_INTERNET_MESSAGE)))
        }
    }

}