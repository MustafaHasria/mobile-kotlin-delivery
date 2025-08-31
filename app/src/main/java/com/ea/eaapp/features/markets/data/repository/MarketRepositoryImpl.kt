package com.ea.eaapp.features.markets.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.ea.eaapp.core.app.AppPreferences
import com.ea.eaapp.core.app.Constants
import com.ea.eaapp.core.network.CheckInternet
import com.ea.eaapp.core.network.ConstantsErrorHandler
import com.ea.eaapp.core.network.handleError
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.markets.data.data_source.MarketRemoteDataSource
import com.ea.eaapp.features.markets.data.mapper.*
import com.ea.eaapp.features.markets.data.repository.pagging.MarketReviewsPagingSource
import com.ea.eaapp.features.markets.data.repository.pagging.MarketsPagingSource
import com.ea.eaapp.features.markets.domain.model.*
import com.ea.eaapp.features.markets.domain.repository.MarketRepository
import com.google.android.gms.maps.model.LatLng
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class MarketRepositoryImpl @Inject constructor(
    private val marketRemoteDataSource: MarketRemoteDataSource,
    private val checkInternet: CheckInternet
) : MarketRepository{
    val lat1 = 32.56234875
    val lon1 = 30.56234875

    override suspend fun getMarkets(latLng: LatLng): Flow<PagingData<Market>> {
        return Pager(
            config = PagingConfig(pageSize = Constants.MAX_PAGE_SIZE),
            pagingSourceFactory = {
                MarketsPagingSource(
                    marketRemoteDataSource
                )
            }
        ).flow
    }

    override suspend fun getMarketDetails(marketRequest: MarketRequest): Flow<DataState<MarketDetails>> =flow {
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = marketRemoteDataSource.getMarketDetails(
                    marketId = marketRequest.marketId,
                    userLat = lat1,
                    userLon = lon1
                )
                if (response.status == Constants.SUCCESS) {
                    emit(DataState.Success(response.data!!.mapFromModel()))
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

    override suspend fun getMarketCategoryByMarketId(marketId: String): Flow<DataState<List<MarketCategory>>> =flow {
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = marketRemoteDataSource.getMarketCategoryByMarketId(
                    marketId = marketId,
                )
                if (response.status == Constants.SUCCESS) {
                    emit(DataState.Success(response.data!!.mapFromListModel45()))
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

    override suspend fun getMarketSubCategoryByMarketId(marketCategoryRequest: MarketCategoryRequest): Flow<DataState<List<MarketSubCategory>>> =flow{
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = marketRemoteDataSource.getMarketSubCategoryByMarketId(
                    marketId = marketCategoryRequest.marketId,
                    categoryId = marketCategoryRequest.categoryId
                )
                if (response.status == Constants.SUCCESS) {
                    emit(DataState.Success(response.data!!.mapFromListModel4()))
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

    override suspend fun getMarketSubCategoryWithProduct(marketCategoryRequest: MarketCategoryRequest): Flow<DataState<List<MarketProductPart>>> =flow{
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = marketRemoteDataSource.getMarketSubCategoryWithProduct(
                    marketId = marketCategoryRequest.marketId,
                    categoryId = marketCategoryRequest.categoryId
                )
                if (response.status == Constants.SUCCESS) {
                    emit(DataState.Success(response.data!!.mapFromListModel7()))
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

    override suspend fun getMarketReview(marketId: String): Flow<PagingData<MarketReview>> {
        return Pager(
            config = PagingConfig(pageSize = Constants.MAX_PAGE_SIZE),
            pagingSourceFactory = {
                MarketReviewsPagingSource(
                    marketId = marketId,
                    marketRemoteDataSource
                )
            }
        ).flow
    }

    override suspend fun getMarketProductDetails(productId: String): Flow<DataState<MarketProduct>> =flow{
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = marketRemoteDataSource.getMarketProductDetails(
                    productId = productId,
                )
                if (response.status == Constants.SUCCESS) {
                    emit(DataState.Success(response.data!!.mapFromModel10()))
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

    override suspend fun addFavoriteMarket(model: FavoriteRequest): Flow<DataState<Unit>> =flow {
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = marketRemoteDataSource.addFavoriteMarket(
                    token = AppPreferences.getCurrentToken(),
                    model = model.mapFromDomain11()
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

    override suspend fun deleteFavoriteMarket(model: FavoriteRequest): Flow<DataState<Unit>> = flow {
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = marketRemoteDataSource.addFavoriteMarket(
                    token = AppPreferences.getCurrentToken(),
                    model = model.mapFromDomain11()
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