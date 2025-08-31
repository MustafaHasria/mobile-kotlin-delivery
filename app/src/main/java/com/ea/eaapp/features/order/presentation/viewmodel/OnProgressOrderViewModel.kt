package com.ea.eaapp.features.order.presentation.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.markets.presentation.market_details.viewmodel.MarketDetailsEvent
import com.ea.eaapp.features.markets.presentation.market_details.viewmodel.MarketDetailsState
import com.ea.eaapp.features.order.domain.model.OnProgressOrderDetails
import com.ea.eaapp.features.order.domain.usecase.GetOnProgressOrderUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OnProgressOrderViewModel @Inject constructor(
    private val getOnProgressOrderUseCase: GetOnProgressOrderUseCase
):ViewModel() {

    private val _onProgressOrderDetailsState = mutableStateOf<DataState<OnProgressOrderDetails>>(DataState.Init)
    val onProgressOrderDetailsState : State<DataState<OnProgressOrderDetails>> = _onProgressOrderDetailsState

    var formState by mutableStateOf(OnProgressOrderState())

    fun onEvent(event : OnProgressOrderOnEvent) {
        viewModelScope.launch {
            when (event) {
                is OnProgressOrderOnEvent.GetOnProgressOrderDetails ->{
                    getOnProgressOrderDetails(event.orderId)
                }
                is OnProgressOrderOnEvent.QRCodeBottomSheetChange -> {
                    formState = formState.copy(isQRCodeBottomSheet = event.isQRCodeBottomSheet)
                }
                is OnProgressOrderOnEvent.SetOrderNumber -> {
                    formState = formState.copy(orderNumber = event.orderNumber)
                }
            }
        }
    }

    private suspend fun getOnProgressOrderDetails(orderId: String){
        viewModelScope.launch {
            getOnProgressOrderUseCase.execute(orderId).collect{
                _onProgressOrderDetailsState.value = it
            }
        }
    }


}


sealed class OnProgressOrderOnEvent{

    data class GetOnProgressOrderDetails(val orderId: String) : OnProgressOrderOnEvent()

    data class SetOrderNumber(val orderNumber: String) : OnProgressOrderOnEvent()

    data class QRCodeBottomSheetChange(val isQRCodeBottomSheet: Boolean): OnProgressOrderOnEvent()

}

data class OnProgressOrderState(
    val isQRCodeBottomSheet: Boolean = false,
    val orderNumber : String = "",
)