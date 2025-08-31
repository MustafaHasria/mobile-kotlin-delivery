package com.ea.eaapp.features.restaurant.data.repository

import android.util.Log
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.ea.eaapp.core.app.AppPreferences
import com.ea.eaapp.core.app.Constants
import com.ea.eaapp.core.app.Constants.MAX_PAGE_SIZE
import com.ea.eaapp.core.network.CheckInternet
import com.ea.eaapp.core.network.ConstantsErrorHandler
import com.ea.eaapp.core.network.handleError
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.markets.data.mapper.mapFromDomain11
import com.ea.eaapp.features.restaurant.data.data_source.RestaurantRemoteDataSource
import com.ea.eaapp.features.restaurant.data.mapper.*
import com.ea.eaapp.features.restaurant.data.repository.pagging.RestaurantReviewsPagingSource
import com.ea.eaapp.features.restaurant.data.repository.pagging.RestaurantsPagingSource
import com.ea.eaapp.features.restaurant.domain.model.*
import com.ea.eaapp.features.restaurant.domain.repository.RestaurantRepository
import com.google.android.gms.maps.model.LatLng
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class RestaurantRepositoryImpl @Inject constructor(
    private val restaurantRemoteDataSource: RestaurantRemoteDataSource,
    private val checkInternet: CheckInternet
) : RestaurantRepository {
    val lat1 = 32.56234875
    val lon1 = 30.56234875

    override suspend fun getNearRestaurants(latLng: LatLng): Flow<DataState<List<Restaurant>>> = flow {
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = restaurantRemoteDataSource.getNearRestaurants(
                    pageSize = 3,
                    userLat = lat1,
                    userLon = lon1
                )
                if (response.status == Constants.SUCCESS) {
                    emit(DataState.Success(response.data!!.mapFromListModel().take(3)))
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

    override suspend fun getTopRateRestaurants(latLng: LatLng): Flow<DataState<List<Restaurant>>> = flow {
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = restaurantRemoteDataSource.getTopRateRestaurants(
                    pageSize = 3,
                    userLat = lat1,
                    userLon = lon1
                )
                if (response.status == Constants.SUCCESS) {
                    emit(DataState.Success(response.data!!.mapFromListModel().take(3)))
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

    override suspend fun getRestaurants(latLng: LatLng): Flow<PagingData<Restaurant>> {
        return Pager(
            config = PagingConfig(pageSize = MAX_PAGE_SIZE),
            pagingSourceFactory = {
                RestaurantsPagingSource(
                    restaurantRemoteDataSource
                )
            }
        ).flow
    }

    override suspend fun getRestaurantDetails(restaurantRequest: RestaurantRequest): Flow<DataState<Restaurant>>  = flow {
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = restaurantRemoteDataSource.getRestaurantById(
                    restaurantId = restaurantRequest.restaurantId,
                    userLat = lat1,
                    userLon = lon1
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

    override suspend fun getRestaurantCategories(restaurantId: String): Flow<DataState<List<RestaurantCategory>>> = flow {
       emit(DataState.Loading)
       if (checkInternet.isCheck()) {
           try {
               val response = restaurantRemoteDataSource.getRestaurantCategories(
                   restaurantId = restaurantId,
               )
               if (response.status == Constants.SUCCESS) {
                   emit(DataState.Success(response.data!!.mapFromListModel1()))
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

    override suspend fun getRestaurantProducts(restaurantId: String): Flow<DataState<List<RestaurantMeal>>> = flow {
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = restaurantRemoteDataSource.getProductsByRestaurantId(
                    restaurantId = restaurantId,
                )
                if (response.status == Constants.SUCCESS) {
                    emit(DataState.Success(response.data!!.mapFromListModel5()))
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

    override suspend fun getRestaurantWorkTimes(restaurantId: String): Flow<DataState<List<WorkTime>>> = flow {
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = restaurantRemoteDataSource.getRestaurantWorkTimes(
                    restaurantId = restaurantId
                )
                if (response.status == Constants.SUCCESS) {
                    emit(DataState.Success(response.data!!.mapFromListModel3()))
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

    override suspend fun getRestaurantReviews(restaurantId: String): Flow<PagingData<RestaurantReview>> {
        return Pager(
            config = PagingConfig(pageSize = MAX_PAGE_SIZE),
            pagingSourceFactory = {
                RestaurantReviewsPagingSource(
                    restaurantId = restaurantId,
                    restaurantRemoteDataSource = restaurantRemoteDataSource
                )
            }
        ).flow
    }

    override suspend fun getFilter(): Filter {
        return restaurantRemoteDataSource.getRestaurantsFilter().mapFromModel()
    }

    override suspend fun addFavoriteRestaurant(RestaurantId: String): Flow<DataState<Unit>> =flow{
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = restaurantRemoteDataSource.addFavoriteRestaurant(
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

    override suspend fun deleteFavoriteRestaurant(RestaurantId: String): Flow<DataState<Unit>> = flow {
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = restaurantRemoteDataSource.deleteFavoriteRestaurant(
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