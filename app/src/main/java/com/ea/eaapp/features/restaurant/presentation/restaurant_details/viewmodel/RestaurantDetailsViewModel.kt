package com.ea.eaapp.features.restaurant.presentation.restaurant_details.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.restaurant.domain.model.*
import com.ea.eaapp.features.restaurant.domain.usecase.GetRestaurantCategoriesUseCase
import com.ea.eaapp.features.restaurant.domain.usecase.GetRestaurantDetailsUseCase
import com.ea.eaapp.features.restaurant.domain.usecase.GetRestaurantProductsUseCase
import com.ea.eaapp.features.restaurant.presentation.restaurants.viewmodel.RestaurantsEvent
import com.google.android.gms.maps.model.LatLng
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RestaurantDetailsViewModel @Inject constructor(
    private val getRestaurantByIdUserCase: GetRestaurantDetailsUseCase,
    private val getRestaurantCategoriesUseCase: GetRestaurantCategoriesUseCase,
    private val getRestaurantProductsUseCase: GetRestaurantProductsUseCase,
) : ViewModel() {

    val observeScrollerLazyColumn = MutableLiveData(0)

    private val _restaurantDetailsState = mutableStateOf<DataState<Restaurant>>(DataState.Init)
    val restaurantDetailsState: State<DataState<Restaurant>> = _restaurantDetailsState

    private val _restaurantCategoriesState = mutableStateOf<DataState<List<RestaurantCategory>>>(DataState.Init)
    val restaurantCategoriesState: State<DataState<List<RestaurantCategory>>> = _restaurantCategoriesState

    private val _restaurantProductsState = mutableStateOf<DataState<List<RestaurantMeal>>>(DataState.Init)
    val restaurantProductsState: State<DataState<List<RestaurantMeal>>> = _restaurantProductsState

    var formState by mutableStateOf(RestaurantDetailsState())

    fun onEvent(event: RestaurantDetailsEvent) {
        viewModelScope.launch {
            when (event) {
                is RestaurantDetailsEvent.DataChange -> {
                    formState = formState.copy(latLng = event.latLng)
                }
                is RestaurantDetailsEvent.GetRestaurantDetails -> {
                    getRestaurantDetails(event.restaurantId)
                }
                is RestaurantDetailsEvent.GetRestaurantCategories -> {
                    getRestaurantCategories(event.restaurantId)
                }
                is RestaurantDetailsEvent.GetRestaurantProducts -> {
                    getRestaurantProducts(event.restaurantId)
                }
                is RestaurantDetailsEvent.OpenWorkTimeBottomSheetChange -> {
                    formState = formState.copy(isOpenWorkTimeBottomSheet = event.isOpenWorkTimeBottomSheet)
                }
                is RestaurantDetailsEvent.OpenReviewsBottomSheetChange -> {
                    formState = formState.copy(isOpenReviewsBottomSheet = event.isOpenReviewsBottomSheet)
                }
                is RestaurantDetailsEvent.OpenDrinkBottomSheetChange -> {
                    formState = formState.copy(isOpenDrinkBottomSheet = event.isOpenDrinkBottomSheet)
                }
                is RestaurantDetailsEvent.ModeChanged -> {
                    formState = formState.copy(mode = event.mode)
                }
            }
        }
    }

    private suspend fun getRestaurantDetails(restaurantId: String) {
        getRestaurantByIdUserCase.execute(
            RestaurantRequest(
                restaurantId = restaurantId,
                latLng = formState.latLng
            )
        ).collect {
            _restaurantDetailsState.value = it
        }
    }

    private suspend fun getRestaurantCategories(restaurantId: String) {
        getRestaurantCategoriesUseCase.execute(restaurantId).collect {
            _restaurantCategoriesState.value = it
        }
    }

    private suspend fun getRestaurantProducts(restaurantId: String) {
        getRestaurantProductsUseCase.execute(restaurantId).collect {
            _restaurantProductsState.value = it
        }
    }
}

sealed class RestaurantDetailsEvent {
    data class OpenWorkTimeBottomSheetChange(val isOpenWorkTimeBottomSheet: Boolean): RestaurantDetailsEvent()
    data class OpenReviewsBottomSheetChange(val isOpenReviewsBottomSheet: Boolean): RestaurantDetailsEvent()
    data class OpenDrinkBottomSheetChange(val isOpenDrinkBottomSheet: Boolean): RestaurantDetailsEvent()
    data class GetRestaurantDetails(val restaurantId: String) : RestaurantDetailsEvent()
    data class GetRestaurantCategories(val restaurantId: String) : RestaurantDetailsEvent()
    data class GetRestaurantProducts(val restaurantId: String) : RestaurantDetailsEvent()
    data class DataChange(val latLng: LatLng): RestaurantDetailsEvent()
    object RefreshData : RestaurantDetailsEvent()
    object StopRefresh : RestaurantDetailsEvent()
    data class DisplayWayChange(val displayWay: Int) : RestaurantDetailsEvent()
    data class ModeChanged(val mode: Int) : RestaurantDetailsEvent()

}

data class RestaurantDetailsState(
    val latLng: LatLng = LatLng(0.0,0.0),
    val isRefresh: Boolean = false,
    val displayWay: Int = 0,
    val isOpenWorkTimeBottomSheet: Boolean = false,
    val isOpenReviewsBottomSheet: Boolean = false,
    val isOpenDrinkBottomSheet: Boolean = false,
    val productId: String = "",
    val mode: Int = 0
)
