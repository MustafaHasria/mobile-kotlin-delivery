package com.ea.eaapp.features.favorite.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.ea.eaapp.core.app.AppPreferences
import com.ea.eaapp.core.app.Constants
import com.ea.eaapp.core.network.CheckInternet
import com.ea.eaapp.core.network.ConstantsErrorHandler
import com.ea.eaapp.core.network.handleError
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.favorite.data.data_source.FavoriteRemoteDataSource
import com.ea.eaapp.features.favorite.data.repository.pagging.FavoritePagingSource
import com.ea.eaapp.features.favorite.data.repository.pagging.MarketPagingSource
import com.ea.eaapp.features.favorite.domain.model.FavoriteMarket
import com.ea.eaapp.features.favorite.domain.model.Restaurant
import com.ea.eaapp.features.favorite.domain.repository.FavoriteRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class FavoriteRepositoryImpl @Inject constructor(
    private val favoriteDataSource: FavoriteRemoteDataSource,
    private val checkInternet: CheckInternet
) : FavoriteRepository {
    override suspend fun getFavoriteRestaurants(): Flow<PagingData<Restaurant>> {
        return Pager(
            config = PagingConfig(pageSize = Constants.MAX_PAGE_SIZE),
            pagingSourceFactory = {
                FavoritePagingSource(
                    token = AppPreferences.getCurrentToken(),
                    favoriteDataSource
                )
            }
        ).flow
    }

    override suspend fun getFavoriteMarkets(): Flow<PagingData<FavoriteMarket>> {
        return Pager(
            config = PagingConfig(pageSize = Constants.MAX_PAGE_SIZE),
            pagingSourceFactory = {
                MarketPagingSource(
                    token = AppPreferences.getCurrentToken(),
                    favoriteDataSource
                )
            }
        ).flow
    }

    override suspend fun addRestaurant(RestaurantId: String): Flow<DataState<Unit>> =flow{
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = favoriteDataSource.addRestaurant(
                    token = AppPreferences.getCurrentToken(),
                    RestaurantId = RestaurantId
                )
                if (response.status == Constants.SUCCESS) {
                    emit(DataState.Success(Unit))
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

    override suspend fun deleteRestaurant(RestaurantId: String): Flow<DataState<Unit>> =flow{
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = favoriteDataSource.deleteRestaurant(
//                    language = AppPreferences.getLocale(),
                    token = AppPreferences.getCurrentToken(),
                    RestaurantId = RestaurantId
                )
                if (response.status == Constants.SUCCESS) {
                    emit(DataState.Success(Unit))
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