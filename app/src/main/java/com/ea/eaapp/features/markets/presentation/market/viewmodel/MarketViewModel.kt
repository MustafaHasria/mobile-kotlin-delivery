package com.ea.eaapp.features.markets.presentation.market.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.markets.domain.model.FavoriteRequest
import com.ea.eaapp.features.markets.domain.model.Market
import com.ea.eaapp.features.markets.domain.usecase.AddFavoriteMarketUseCase
import com.ea.eaapp.features.markets.domain.usecase.DeleteFavoriteMarketUseCase
import com.ea.eaapp.features.markets.domain.usecase.GetMarketUseCase
import com.google.android.gms.maps.model.LatLng
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MarketViewModel @Inject constructor(
    private val getMarketUseCase: GetMarketUseCase,
    private val addFavoriteMarketUseCase: AddFavoriteMarketUseCase,
    private val deleteFavoriteMarketUseCase: DeleteFavoriteMarketUseCase
) : ViewModel() {
    val displayWay = mutableStateOf(0)

    private val _marketsState: MutableStateFlow<PagingData<Market>> =
        MutableStateFlow(value = PagingData.empty())
    val marketsState: StateFlow<PagingData<Market>> get() = _marketsState

    private val _addFavoriteMarketState = mutableStateOf<DataState<Unit>>(DataState.Init)
    val addFavoriteMarketState: State<DataState<Unit>> = _addFavoriteMarketState

    private val _deleteFavoriteMarketState = mutableStateOf<DataState<Unit>>(DataState.Init)
    val deleteFavoriteMarketState: State<DataState<Unit>> = _deleteFavoriteMarketState

    var formState by mutableStateOf(MarketsState())

    fun onEvent(event: MarketsEvent) {
        viewModelScope.launch {
            when (event) {
                is MarketsEvent.ModeChanged -> {
                    formState = formState.copy(mode = event.mode)
                }
                is MarketsEvent.RefreshData -> {
                    formState = formState.copy(isRefresh = true)
                    getMarkets()
                }
                is MarketsEvent.StopRefresh -> {
                    formState = formState.copy(isRefresh = false)
                }
                is MarketsEvent.AddFavoriteMarket -> {
                    addFavoriteMarket(marketId = event.marketId)
                }
                is MarketsEvent.DeleteFavoriteMarket -> {
                    deleteFavoriteMarket(marketId = event.marketId)
                }
            }
        }
    }
    init {
        getMarkets()
    }

    private fun getMarkets() {
        viewModelScope.launch {
            getMarketUseCase.execute(LatLng(0.0,0.0))
                .distinctUntilChanged()
                .cachedIn(viewModelScope)
                .collect {
                    _marketsState.value = it
                }
        }
    }

    private fun addFavoriteMarket(marketId: String){
        viewModelScope.launch {
            addFavoriteMarketUseCase.execute(FavoriteRequest(
                MarketId = marketId
            )).collect{
                _addFavoriteMarketState.value = it
            }
        }
    }
    private fun deleteFavoriteMarket(marketId: String){
        viewModelScope.launch {
            deleteFavoriteMarketUseCase.execute(FavoriteRequest(
                MarketId = marketId
            )).collect{
                _deleteFavoriteMarketState.value = it
            }
        }
    }

}


sealed class MarketsEvent {
    data class ModeChanged(val mode: Int) : MarketsEvent()
    data class AddFavoriteMarket(val marketId: String) : MarketsEvent()
    data class DeleteFavoriteMarket(val marketId: String) : MarketsEvent()
    object RefreshData : MarketsEvent()
    object StopRefresh : MarketsEvent()
}

data class MarketsState(
    val mode: Int = 0,
    val isRefresh: Boolean = false
)
