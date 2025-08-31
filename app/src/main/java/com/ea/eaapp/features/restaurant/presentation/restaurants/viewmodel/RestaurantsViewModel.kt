package com.ea.eaapp.features.restaurant.presentation.restaurants.viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.restaurant.domain.model.Restaurant
import com.ea.eaapp.features.restaurant.domain.usecase.AddFavoriteRestaurantUseCase
import com.ea.eaapp.features.restaurant.domain.usecase.DeleteFavoriteRestaurantUseCase
import com.ea.eaapp.features.restaurant.domain.usecase.GetRestaurantsUseCase
import com.google.android.gms.maps.model.LatLng
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RestaurantsViewModel @Inject constructor(
    private val getRestaurantsUseCase: GetRestaurantsUseCase,
    private val addFavoriteRestaurantUseCase: AddFavoriteRestaurantUseCase,
    private val deleteFavoriteRestaurantUseCase: DeleteFavoriteRestaurantUseCase,
) : ViewModel() {

    private val _restaurantsState: MutableStateFlow<PagingData<Restaurant>> =
        MutableStateFlow(value = PagingData.empty())
    val restaurantsState: StateFlow<PagingData<Restaurant>> get() = _restaurantsState

    private val _addFavoriteRestaurantState = mutableStateOf<DataState<Unit>>(DataState.Init)
    val addFavoriteRestaurantState: State<DataState<Unit>> = _addFavoriteRestaurantState

    private val _deleteFavoriteRestaurantState = mutableStateOf<DataState<Unit>>(DataState.Init)
    val deleteFavoriteRestaurantState: State<DataState<Unit>> = _deleteFavoriteRestaurantState


    var formState by mutableStateOf(RestaurantsState())
    fun onEvent(event: RestaurantsEvent) {
        viewModelScope.launch {
            when (event) {
                is RestaurantsEvent.ModeChanged -> {
                    formState = formState.copy(mode = event.mode)
                }
                is RestaurantsEvent.RefreshData -> {
                    formState = formState.copy(isRefresh = true)
                    getRestaurants()
                }
                is RestaurantsEvent.StopRefresh -> {
                    formState = formState.copy(isRefresh = false)
                }
                is RestaurantsEvent.OpenBottomSheetChange -> {
                    formState = formState.copy(isOpenBottomSheet = event.isOpenBottomSheet)
                }
                is RestaurantsEvent.AddFavoriteRestaurant -> {
                    addFavoriteRestaurant(restaurantId = event.restaurantId)
                }
                is RestaurantsEvent.DeleteFavoriteRestaurant -> {
                    deleteFavoriteRestaurant(restaurantId = event.restaurantId)
                }
            }
        }
    }

    init {
        getRestaurants()
    }

    private fun getRestaurants() {
        viewModelScope.launch {
            getRestaurantsUseCase.execute(LatLng(0.0,0.0))
                .distinctUntilChanged()
                .cachedIn(viewModelScope)
                .collect {
                    _restaurantsState.value = it
                }
        }
    }
    private fun addFavoriteRestaurant(restaurantId: String){
        viewModelScope.launch {
            addFavoriteRestaurantUseCase.execute(
                input =  restaurantId

            ).collect{
                _addFavoriteRestaurantState.value = it
            }
        }
    }
    private fun deleteFavoriteRestaurant(restaurantId: String){
        viewModelScope.launch {
            deleteFavoriteRestaurantUseCase.execute(
                input =  restaurantId

            ).collect{
                _deleteFavoriteRestaurantState.value = it
            }
        }
    }
}

sealed class RestaurantsEvent {
    data class ModeChanged(val mode: Int) : RestaurantsEvent()
    data class OpenBottomSheetChange(val isOpenBottomSheet: Boolean): RestaurantsEvent()
    data class AddFavoriteRestaurant(val restaurantId: String) : RestaurantsEvent()
    data class DeleteFavoriteRestaurant(val restaurantId: String) : RestaurantsEvent()
    object RefreshData : RestaurantsEvent()
    object StopRefresh : RestaurantsEvent()
}

data class RestaurantsState(
    val mode: Int = 0,
    val isRefresh: Boolean = false,
    val isOpenBottomSheet: Boolean = false,
    val  restaurantList:ArrayList<Restaurant> = ArrayList()
)

data class RestaurantListState(
    val id: String = "",
    val name: String = "",
    val serviceDesc: String = "",
    val imageUrl: String = "",
    val backgroundImageUrl: String = "",
    val lat: Double = 0.0,
    val lon: Double = 0.0,
    var isFavorite: Boolean = false,
    val reviewsCount: Int = 0,
    val priceToDeliver: Int = 0,
    val isOpen: Boolean = false,
    val noOfOrders: Int = 0,
    val distance: Double = 0.0,
    val minimumOrderPrice: Int = 0,
    val rating: Double = 0.0,
    val offerPercentage: Int = 0,
    val currency: String = "",
    val duration :String = "",

    val isOpenBottomSheet: Boolean = false,
    var t: ArrayList<Restaurant> = ArrayList()
)
