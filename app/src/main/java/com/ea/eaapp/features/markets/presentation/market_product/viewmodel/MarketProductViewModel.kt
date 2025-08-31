package com.ea.eaapp.features.markets.presentation.market_product.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.markets.domain.model.MarketProduct
import com.ea.eaapp.features.markets.domain.usecase.GetMarketProductDetailsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class MarketProductViewModel @Inject constructor(
    private val getMarketProductDetailsUseCase: GetMarketProductDetailsUseCase
):ViewModel() {

    private val _marketProductDetailsState = mutableStateOf<DataState<MarketProduct>>(DataState.Init)
    val marketProductDetailsState: State<DataState<MarketProduct>>  = _marketProductDetailsState

    var formState by mutableStateOf(MarketProductDetailsState())

    fun onEvent(event: MarketProductDetailsEvent) {
        viewModelScope.launch {
            when(event) {
                is MarketProductDetailsEvent.GetMarketProductDetails -> {
                    getMarketProductDetails(event.productId)
                }
            }
        }
    }

    private suspend fun getMarketProductDetails(productId: String) {
        viewModelScope.launch {
            getMarketProductDetailsUseCase.execute(productId)
                .collect {
                    _marketProductDetailsState.value = it
                }
        }
    }
}


sealed class MarketProductDetailsEvent {

    data class GetMarketProductDetails(val productId: String) : MarketProductDetailsEvent()

}

data class MarketProductDetailsState(
    val productId: String = "a8251671-9076-4d56-fe08-08db2de60188"
)
