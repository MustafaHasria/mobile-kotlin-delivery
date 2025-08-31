package com.ea.eaapp.features.home.presentation.home.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ea.eaapp.R
import com.ea.eaapp.core.app.Constants
import com.ea.eaapp.core.app.UiText
import com.ea.eaapp.features.common.Common
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.home.domain.model.Ads
import com.ea.eaapp.features.home.domain.model.LiveVideo
import com.ea.eaapp.features.restaurant.domain.model.Restaurant
import com.ea.eaapp.features.restaurant.domain.usecase.GetNearRestaurantsUseCase
import com.ea.eaapp.features.restaurant.domain.usecase.GetTopRateRestaurantsUseCase
import com.google.android.gms.maps.model.LatLng
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getNearRestaurantsUseCase: GetNearRestaurantsUseCase,
    private val getTopRateRestaurantsUseCase: GetTopRateRestaurantsUseCase,
//    private val getAdsUseCase: GetAdsUseCase,
//    private val getLiveVideosUseCase: GetLiveVideosUseCase,
) : ViewModel() {

    private val _adsState1 = mutableStateOf<DataState<List<Ads>>>(DataState.Init)
    val adsState1: State<DataState<List<Ads>>> = _adsState1

    private val _adsState2 = mutableStateOf<DataState<List<Ads>>>(DataState.Init)
    val adsState2: State<DataState<List<Ads>>> = _adsState2

    private val _liveVideosState = mutableStateOf<DataState<List<LiveVideo>>>(DataState.Init)
    val liveVideosState: State<DataState<List<LiveVideo>>> = _liveVideosState

    private val _restaurantsState = mutableStateOf<DataState<List<Restaurant>>>(DataState.Init)
    val restaurantsState: State<DataState<List<Restaurant>>> = _restaurantsState

    private val _nearRestaurantsState = mutableStateOf<DataState<List<Restaurant>>>(DataState.Init)
    val nearRestaurantsState: State<DataState<List<Restaurant>>> = _nearRestaurantsState

    private val _topRateRestaurantsState = mutableStateOf<DataState<List<Restaurant>>>(DataState.Init)
    val topRateRestaurantsState: State<DataState<List<Restaurant>>> = _topRateRestaurantsState

    var formState by mutableStateOf(HomeState())

    init {
        onEvent(HomeEvent.GetStateTime)
    }

    fun onEvent(event: HomeEvent) {
        viewModelScope.launch {
            when (event) {
                is HomeEvent.PermissionChanged -> {
                    formState = formState.copy(isGranted = event.isGranted)
                }
                is HomeEvent.DisplayWayChanged -> {
                    formState = formState.copy(displayWay = event.type)
                }
                is HomeEvent.GetStateTime -> {
                    formState = if (Common.getCurrentStateTime() == Constants.ANTE_MERIDIEM) {
                        formState.copy(stateTime = UiText.StringResource(resId = R.string.strGoodMorning))
                    } else {
                        formState.copy(stateTime = UiText.StringResource(resId = R.string.strGoodEvening))
                    }
                }
                is HomeEvent.OpenBottomSheetChange -> {
                    formState = formState.copy(isOpenBottomSheet = event.isOpenBottomSheet)
                }
                is HomeEvent.GetCurrentLocation -> {
                    formState = formState.copy(isGetCurrentLocation = event.isGetCurrentLocation)
                }
                is HomeEvent.GetAds1 -> {
                    getAds1()
                }
                is HomeEvent.GetAds2 -> {
                    getAds2()
                }
                is HomeEvent.GetNearRestaurants -> {
                    getNearRestaurants()
                }
                is HomeEvent.GetTopRateRestaurants -> {
                    getTopRateRestaurants()
                }
                is HomeEvent.GetLiveVideos -> {
                    getLiveVideos()
                }
                is HomeEvent.SearchValueChange -> {
                    formState = formState.copy(searchValue = event.value)
                }
            }
        }
    }

    private suspend fun getNearRestaurants() {
        getNearRestaurantsUseCase.execute(formState.currentLocation).onEach {
            _nearRestaurantsState.value = it
        }.launchIn(viewModelScope)
    }

    private suspend fun getTopRateRestaurants() {
        getTopRateRestaurantsUseCase.execute(formState.currentLocation).onEach {
            _topRateRestaurantsState.value = it
        }.launchIn(viewModelScope)
    }

    private suspend fun getAds1() {
        //todo remove this
        _adsState1.value = DataState.Loading
        delay(500)
        val ads = listOf<Ads>(
            Ads("1", "mohammad", "https://images.pexels.com/photos/1640777/pexels-photo-1640777.jpeg?cs=srgb&dl=pexels-ella-olsson-1640777.jpg&fm=jpg"),
            Ads("2", "mohammad", "https://images.pexels.com/photos/1640777/pexels-photo-1640777.jpeg?cs=srgb&dl=pexels-ella-olsson-1640777.jpg&fm=jpg"),
            Ads("3", "mohammad", "https://images.pexels.com/photos/1640777/pexels-photo-1640777.jpeg?cs=srgb&dl=pexels-ella-olsson-1640777.jpg&fm=jpg")
        )
        _adsState1.value = DataState.Success(ads)
//        getAdsUseCase.execute(Unit).onEach {
//            _adsState1.value = it
//        }.launchIn(viewModelScope)
    }

    private suspend fun getAds2() {
        //todo remove this
        _adsState2.value = DataState.Loading
        delay(500)
        val ads = listOf<Ads>(
            Ads("1", "mohammad", "https://images.pexels.com/photos/1640777/pexels-photo-1640777.jpeg?cs=srgb&dl=pexels-ella-olsson-1640777.jpg&fm=jpg"),
            Ads("2", "mohammad", "https://images.pexels.com/photos/1640777/pexels-photo-1640777.jpeg?cs=srgb&dl=pexels-ella-olsson-1640777.jpg&fm=jpg"),
            Ads("3", "mohammad", "https://images.pexels.com/photos/1640777/pexels-photo-1640777.jpeg?cs=srgb&dl=pexels-ella-olsson-1640777.jpg&fm=jpg")
        )
        _adsState2.value = DataState.Success(ads)
//        getAdsUseCase.execute(Unit).onEach {
//            _adsState2.value = it
//        }.launchIn(viewModelScope)
    }

    private suspend fun getLiveVideos() {
        _liveVideosState.value = DataState.Loading
        delay(500)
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
        _liveVideosState.value = DataState.Success(videos)
//        getLiveVideosUseCase.execute(Unit).onEach {
//            _liveVideosState.value = it
//        }.launchIn(viewModelScope)
    }

}

sealed class HomeEvent {
    data class PermissionChanged(val isGranted: Boolean) : HomeEvent()
    data class DisplayWayChanged(val type: Int) : HomeEvent()
    data class OpenBottomSheetChange(val isOpenBottomSheet: Boolean) : HomeEvent()
    object GetStateTime : HomeEvent()
    data class GetCurrentLocation(val isGetCurrentLocation: Boolean) : HomeEvent()
//    object GetHomeRestaurants : HomeEvent()
    object GetNearRestaurants : HomeEvent()
    object GetTopRateRestaurants : HomeEvent()
    object GetAds1 : HomeEvent()
    object GetAds2 : HomeEvent()
    object GetLiveVideos : HomeEvent()
    data class SearchValueChange(val value: String): HomeEvent()
}

data class HomeState(
    val isGranted: Boolean = false,
    val displayWay: Int = 0,
    val stateTime: UiText? = null,
    val isOpenBottomSheet: Boolean = false,
    val isGetCurrentLocation: Boolean = false,
    val currentLocation: LatLng = LatLng(0.0, 0.0),
    val searchValue: String = "",
)