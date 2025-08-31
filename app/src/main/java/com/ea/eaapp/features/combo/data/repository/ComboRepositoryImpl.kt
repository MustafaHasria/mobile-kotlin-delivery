package com.ea.eaapp.features.combo.data.repository

import com.ea.eaapp.core.app.AppPreferences
import com.ea.eaapp.core.app.Constants
import com.ea.eaapp.core.network.CheckInternet
import com.ea.eaapp.core.network.ConstantsErrorHandler
import com.ea.eaapp.core.network.handleError
import com.ea.eaapp.features.combo.data.data_source.ComboRemoteDataSource
import com.ea.eaapp.features.combo.data.mapper.mapFromModel
import com.ea.eaapp.features.combo.domain.model.ComboOffer
import com.ea.eaapp.features.combo.domain.repository.ComboRepository
import com.ea.eaapp.features.common.state_render.DataState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class ComboRepositoryImpl @Inject constructor(
    private val comboRemoteDataSource: ComboRemoteDataSource,
    private val checkInternet: CheckInternet,
) : ComboRepository {

    override suspend fun getComboOfferById(comboId: String): Flow<DataState<ComboOffer>>  = flow {
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = comboRemoteDataSource.getComboOfferById(
                    comboOfferId = comboId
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
}
