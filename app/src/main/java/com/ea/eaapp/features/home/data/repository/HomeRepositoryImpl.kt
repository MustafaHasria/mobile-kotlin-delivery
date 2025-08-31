package com.ea.eaapp.features.home.data.repository

import com.ea.eaapp.core.network.CheckInternet
import com.ea.eaapp.core.network.ConstantsErrorHandler
import com.ea.eaapp.core.network.handleError
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.home.data.data_source.HomeRemoteDataSource
import com.ea.eaapp.features.home.domain.model.Ads
import com.ea.eaapp.features.home.domain.model.LiveVideo
import com.ea.eaapp.features.home.domain.repository.HomeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class HomeRepositoryImpl @Inject constructor(
    private val homeRemoteDataSource: HomeRemoteDataSource,
    private val checkInternet: CheckInternet
) : HomeRepository {

    override suspend fun getAds(): Flow<DataState<List<Ads>>> = flow {
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                // todo edit this
                val ads = listOf<Ads>(
                    Ads("1", "mohammad", "https://images.pexels.com/photos/1640777/pexels-photo-1640777.jpeg?cs=srgb&dl=pexels-ella-olsson-1640777.jpg&fm=jpg"),
                    Ads("2", "mohammad", "https://images.pexels.com/photos/1640777/pexels-photo-1640777.jpeg?cs=srgb&dl=pexels-ella-olsson-1640777.jpg&fm=jpg"),
                    Ads("3", "mohammad", "https://images.pexels.com/photos/1640777/pexels-photo-1640777.jpeg?cs=srgb&dl=pexels-ella-olsson-1640777.jpg&fm=jpg")
                )
                emit(DataState.Success(ads))
//                val response = homeRemoteDataSource.getAds(language = AppPreferences.getLocale())
//
//                if (response.status == Constants.SUCCESS) {
//                    emit(DataState.Success(response.data!!.mapFromListModel()))
//                } else {
//                    emit(DataState.Failure(response.message))
//                }
            } catch (exception: Exception) {
                emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.EXCEPTION_MESSAGE)))
            }
        } else {
            emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.NO_CONNECTION_INTERNET_MESSAGE)))
        }
    }

    override suspend fun getLiveVideos(): Flow<DataState<List<LiveVideo>>> = flow {
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                //region todo edit this
                val videos = listOf(
                    LiveVideo(
                        id = 1,
                        name = "Mohammad",
                        image = "https://stylesatlife.com/wp-content/uploads/2021/06/Punit-Beniwal.jpg",
                        location = "Dubi",
                        gender = 0,
                        watches = "100k"
                    ),
                    LiveVideo(
                        id = 2,
                        name = "Leen",
                        image = "https://thumbs.dreamstime.com/b/beautiful-girl-11450274.jpg",
                        location = "Aleppo",
                        gender = 1,
                        watches = "50k"
                    ),
                    LiveVideo(
                        id = 3,
                        name = "Ahmad",
                        image = "https://img.freepik.com/free-photo/stylish-black-american-male-dressed-suit-grey-background_613910-1548.jpg",
                        location = "Madrid",
                        gender = 0,
                        watches = "10k"
                    ),
                    LiveVideo(
                        id = 4,
                        name = "Roha",
                        image = "https://thumbs.dreamstime.com/b/beauty-black-skin-woman-african-ethnic-female-face-young-african-american-model-long-afro-hair-smiling-model-isolated-163819588.jpg",
                        location = "Berlin",
                        gender = 1,
                        watches = "2k"
                    ),
                )
                //endregion
                emit(DataState.Success(videos))
//                val response = homeRemoteDataSource.getAds(language = AppPreferences.getLocale())
//
//                if (response.status == Constants.SUCCESS) {
//                    emit(DataState.Success(response.data!!.mapFromListModel()))
//                } else {
//                    emit(DataState.Failure(response.message))
//                }
            } catch (exception: Exception) {
                emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.EXCEPTION_MESSAGE)))
            }
        } else {
            emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.NO_CONNECTION_INTERNET_MESSAGE)))
        }
    }
}
