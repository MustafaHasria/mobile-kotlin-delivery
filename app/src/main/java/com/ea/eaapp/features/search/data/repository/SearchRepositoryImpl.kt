package com.ea.eaapp.features.search.data.repository

import com.ea.eaapp.core.app.AppPreferences
import com.ea.eaapp.core.app.Constants
import com.ea.eaapp.core.network.CheckInternet
import com.ea.eaapp.core.network.ConstantsErrorHandler
import com.ea.eaapp.core.network.handleError
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.search.data.data_source.SearchRemoteDataSource
import com.ea.eaapp.features.search.data.mapper.mapFromListModel
import com.ea.eaapp.features.search.domain.model.Search
import com.ea.eaapp.features.search.domain.repository.SearchRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class SearchRepositoryImpl @Inject constructor(
    private val searchRemoteDataSource: SearchRemoteDataSource,
    private val checkInternet: CheckInternet
) : SearchRepository {
    override suspend fun search(type: Int, value: String): Flow<DataState<List<Search>>> = flow {
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = if (type == 0) {
                    searchRemoteDataSource.searchRestaurants(
                        value = value
                    )
                } else {
                    searchRemoteDataSource.searchMarkets(
                        value = value
                    )
                }
                if (response.status == Constants.SUCCESS) {
                    emit(DataState.Success(response.data!!.mapFromListModel()))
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