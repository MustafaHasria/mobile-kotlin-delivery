package com.ea.eaapp.features.favorite.presentation.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.favorite.domain.model.FavoriteMarket
import com.ea.eaapp.features.favorite.domain.usecase.GetFavoriteRestaurantUseCase
import com.ea.eaapp.features.favorite.domain.model.Restaurant
import com.ea.eaapp.features.favorite.domain.usecase.AddRestaurantUseCase
import com.ea.eaapp.features.favorite.domain.usecase.DeleteRestaurantUseCase
import com.ea.eaapp.features.favorite.domain.usecase.GetFavoriteMarketUseCase
import com.ea.eaapp.features.markets.domain.model.FavoriteRequest
import com.ea.eaapp.features.markets.domain.usecase.AddFavoriteMarketUseCase
import com.ea.eaapp.features.markets.domain.usecase.DeleteFavoriteMarketUseCase
import com.ea.eaapp.features.restaurant.domain.usecase.AddFavoriteRestaurantUseCase
import com.ea.eaapp.features.restaurant.domain.usecase.DeleteFavoriteRestaurantUseCase
import com.ea.eaapp.features.restaurant.presentation.restaurants.viewmodel.RestaurantsEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FavoriteViewModel @Inject constructor(
    private val getFavoriteRestaurantUseCase: GetFavoriteRestaurantUseCase,
    private val getFavoriteMarketUseCase: GetFavoriteMarketUseCase,
    private val addFavoriteMarketUseCase: AddFavoriteMarketUseCase,
    private val deleteFavoriteMarketUseCase: DeleteFavoriteMarketUseCase,
    private val addFavoriteRestaurantUseCase: AddRestaurantUseCase,
    private val deleteFavoriteRestaurantUseCase: DeleteRestaurantUseCase,
) : ViewModel() {
    val toggleButton = mutableStateOf(0)

    private val _favoriteRestaurantsState: MutableStateFlow<PagingData<Restaurant>> =
        MutableStateFlow(value = PagingData.empty())
    val favoriteRestaurantsState: StateFlow<PagingData<Restaurant>> get() = _favoriteRestaurantsState

    private val _favoriteMarketsState: MutableStateFlow<PagingData<FavoriteMarket>> =
        MutableStateFlow(value = PagingData.empty())
    val favoriteMarketsState: StateFlow<PagingData<FavoriteMarket>> get() = _favoriteMarketsState

    private val _addFavoriteMarketState = mutableStateOf<DataState<Unit>>(DataState.Init)
    val addFavoriteMarketState: State<DataState<Unit>> = _addFavoriteMarketState

    private val _deleteFavoriteMarketState = mutableStateOf<DataState<Unit>>(DataState.Init)
    val deleteFavoriteMarketState: State<DataState<Unit>> = _deleteFavoriteMarketState

    private val _addFavoriteRestaurantState = mutableStateOf<DataState<Unit>>(DataState.Init)
    val addFavoriteRestaurantState: State<DataState<Unit>> = _addFavoriteRestaurantState

    private val _deleteFavoriteRestaurantState = mutableStateOf<DataState<Unit>>(DataState.Init)
    val deleteFavoriteRestaurantState: State<DataState<Unit>> = _deleteFavoriteRestaurantState

    var formState by mutableStateOf(FavoriteState())

    init {
        getFavoriteRestaurants()
    }

    fun onEvent(event: FavoriteEvent) {
        viewModelScope.launch {
            when (event) {
                is FavoriteEvent.ModeChanged -> {
                    formState = formState.copy(mode = event.mode)
                }
                is FavoriteEvent.RefreshData -> {
                    formState = formState.copy(isRefresh = true)
                }
                is FavoriteEvent.StopRefresh -> {
                    formState = formState.copy(isRefresh = false)
                }
                is FavoriteEvent.GetMarket ->{
                    getFavoriteMarkets()
                }
                is FavoriteEvent.GetRestaurant->{
                    getFavoriteRestaurants()
                }
                is FavoriteEvent.AddFavoriteMarket -> {
                    addFavoriteMarket(marketId = event.marketId)
                }
                is FavoriteEvent.DeleteFavoriteMarket -> {
                    deleteFavoriteMarket(marketId = event.marketId)
                }
                is FavoriteEvent.AddFavoriteRestaurant -> {
                    addFavoriteRestaurant(restaurantId = event.restaurantId)
                }
                is FavoriteEvent.DeleteFavoriteRestaurant -> {
                    deleteFavoriteRestaurant(restaurantId = event.restaurantId)
                }
            }
        }
    }

    private fun getFavoriteRestaurants() {
        viewModelScope.launch {
            getFavoriteRestaurantUseCase.execute(Unit)
                .distinctUntilChanged()
                .cachedIn(viewModelScope)
                .collect {
                    _favoriteRestaurantsState.value = it
                }
        }
    }

    private fun getFavoriteMarkets() {
        viewModelScope.launch {
            getFavoriteMarketUseCase.execute(Unit)
                .distinctUntilChanged()
                .cachedIn(viewModelScope)
                .collect {
                    _favoriteMarketsState.value = it
                }
        }
    }

    private fun addFavoriteMarket(marketId: String){
        viewModelScope.launch {
            addFavoriteMarketUseCase.execute(
                FavoriteRequest(
                MarketId = marketId
            )
            ).collect{
                _addFavoriteMarketState.value = it
            }
        }
    }
    private fun deleteFavoriteMarket(marketId: String){
        viewModelScope.launch {
            deleteFavoriteMarketUseCase.execute(
                FavoriteRequest(
                MarketId = marketId
            )
            ).collect{
                _deleteFavoriteMarketState.value = it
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

sealed class FavoriteEvent {
    data class ModeChanged(val mode: Int) : FavoriteEvent()
    data class AddFavoriteMarket(val marketId: String) : FavoriteEvent()
    data class DeleteFavoriteMarket(val marketId: String) : FavoriteEvent()
    data class AddFavoriteRestaurant(val restaurantId: String) : FavoriteEvent()
    data class DeleteFavoriteRestaurant(val restaurantId: String) : FavoriteEvent()
    object RefreshData : FavoriteEvent()
    object StopRefresh : FavoriteEvent()
    object GetRestaurant : FavoriteEvent()
    object GetMarket : FavoriteEvent()
}


data class FavoriteState(
    val mode: Int = 0,
    val isRefresh: Boolean = false
)