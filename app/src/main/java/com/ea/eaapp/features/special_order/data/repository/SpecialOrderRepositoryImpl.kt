package com.ea.eaapp.features.special_order.data.repository

import com.ea.eaapp.core.app.AppPreferences
import com.ea.eaapp.core.app.Constants
import com.ea.eaapp.core.network.CheckInternet
import com.ea.eaapp.core.network.ConstantsErrorHandler
import com.ea.eaapp.core.network.handleError
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.special_order.data.data_source.SpecialOrderRemoteDataSource
import com.ea.eaapp.features.special_order.data.mapper.mapFromDomain
import com.ea.eaapp.features.special_order.domain.model.AddSpecialOrder
import com.ea.eaapp.features.special_order.domain.repository.SpecialOrderRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class SpecialOrderRepositoryImpl @Inject constructor(
    private val specialOrderRemoteDataSource: SpecialOrderRemoteDataSource,
    private val checkInternet: CheckInternet
) : SpecialOrderRepository {

    override suspend fun addSpecialOrder(addSpecialOrder: AddSpecialOrder): Flow<DataState<String>> = flow {
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response =  specialOrderRemoteDataSource.addSpecialOrder(
                    token = AppPreferences.getCurrentToken(),
                    model = addSpecialOrder.mapFromDomain()
                )

                if (response.status == Constants.SUCCESS) {
                    emit(DataState.Success(response.data!!))
                } else {
                    emit(DataState.Failure(response.message))
                }
            } catch (exception: Exception) {
                emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.EXCEPTION_MESSAGE)))
            }
        } else {
            emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.NO_CONNECTION_INTERNET_MESSAGE)))
        }
    }
}