package com.ea.eaapp.features.markets.presentation.market_work_time.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.markets.domain.model.MarketWorkTime
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class MarketWorkTimeViewModel @Inject constructor(
//    private val getMarketWorkTimesUseCase: GetMarketWorkTimesUseCase
) : ViewModel() {

    private val _getMarketWorkTimesState = mutableStateOf<DataState<List<MarketWorkTime>>>(DataState.Init)
    val getMarketWorkTimesState: State<DataState<List<MarketWorkTime>>> = _getMarketWorkTimesState

    var formState by mutableStateOf(WorkTimeState())

    fun onEvent(event: MarketWorkTimeEvent) {
        viewModelScope.launch {
            when (event) {
                is MarketWorkTimeEvent.MarketIdChange -> {
                    formState = formState.copy(marketId = event.marketId)
                }
                is MarketWorkTimeEvent.GetMarketWorkTimes -> {
                    getRestaurantWorkTimes()
                }
            }
        }
    }

    private suspend fun getRestaurantWorkTimes() {
//        getMarketWorkTimesUseCase.execute(formState.restaurantId).onEach {
//            _getMarketWorkTimesState.value = it
//        }.launchIn(viewModelScope)
    }

}

sealed class MarketWorkTimeEvent {

    object GetMarketWorkTimes: MarketWorkTimeEvent()

    data class MarketIdChange(val marketId: String) : MarketWorkTimeEvent()

}

data class WorkTimeState(
    val marketId: String = "",
)