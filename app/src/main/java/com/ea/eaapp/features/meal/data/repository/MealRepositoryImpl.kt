package com.ea.eaapp.features.meal.data.repository

import com.ea.eaapp.core.app.AppPreferences
import com.ea.eaapp.core.app.Constants
import com.ea.eaapp.core.network.CheckInternet
import com.ea.eaapp.core.network.ConstantsErrorHandler
import com.ea.eaapp.core.network.handleError
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.meal.data.data_source.MealRemoteDataSource
import com.ea.eaapp.features.meal.data.mapper.mapFromDomain
import com.ea.eaapp.features.meal.data.mapper.mapFromListModel8
import com.ea.eaapp.features.meal.data.mapper.mapFromModel
import com.ea.eaapp.features.meal.domain.model.AddOrder
import com.ea.eaapp.features.meal.domain.model.Product
import com.ea.eaapp.features.meal.domain.model.ProductInfo
import com.ea.eaapp.features.meal.domain.repository.MealRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class MealRepositoryImpl(
    private val mealRemoteDataSource: MealRemoteDataSource,
    private val checkInternet: CheckInternet
) : MealRepository {
    override suspend fun getProductDetails(productId: String): Flow<DataState<Product>> = flow {
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = mealRemoteDataSource.getProductDetails(
                    productId = productId
                )
                if (response.status == Constants.SUCCESS) {
                    emit(DataState.Success(response.data!!.mapFromModel()))
                } else {
                    emit(DataState.Failure(message = response.message))
                }
            } catch (exception: Exception) {
                emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.EXCEPTION_MESSAGE)))
            }
        } else {
            emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.NO_CONNECTION_INTERNET_MESSAGE)))
        }
    }

    override suspend fun addOrder(domain: AddOrder): Flow<DataState<String>> = flow {
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = mealRemoteDataSource.addOrder(
                    token = AppPreferences.getCurrentToken(),
                    model = domain.mapFromDomain()
                )
                if (response.status == Constants.SUCCESS) {
                    emit(DataState.Success(response.data!!))
                } else {
                    emit(DataState.Failure(message = response.message))
                }
            } catch (exception: Exception) {
                emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.EXCEPTION_MESSAGE)))
            }
        } else {
            emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.NO_CONNECTION_INTERNET_MESSAGE)))
        }
    }

    override suspend fun getProductInfo(ids: List<String>): Flow<DataState<List<ProductInfo>>> = flow {
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = mealRemoteDataSource.getProductInfo(
                    token = AppPreferences.getCurrentToken(),
                    ids = ids
                )
                if (response.status == Constants.SUCCESS) {
                    emit(DataState.Success(response.data!!.mapFromListModel8()))
                } else {
                    emit(DataState.Failure(message = response.message))
                }
            } catch (exception: Exception) {
                emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.EXCEPTION_MESSAGE)))
            }
        } else {
            emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.NO_CONNECTION_INTERNET_MESSAGE)))
        }
    }

}