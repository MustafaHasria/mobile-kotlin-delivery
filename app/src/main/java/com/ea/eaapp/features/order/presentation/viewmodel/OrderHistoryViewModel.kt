package com.ea.eaapp.features.order.presentation.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.favorite.presentation.viewmodel.FavoriteEvent
import com.ea.eaapp.features.order.domain.model.ListOrderHistory
import com.ea.eaapp.features.order.domain.model.OrderHistory
import com.ea.eaapp.features.order.domain.usecase.OrderHistoryUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OrderHistoryViewModel @Inject constructor(
    private val orderHistoryUseCase: OrderHistoryUseCase
):ViewModel(){
/*
* 0 -> All
* 1 -> InProgress
* 2 -> Delivered
* 3 -> Canceled
*/

    private val _orderHistoryState = mutableStateOf<DataState<List<OrderHistory>>>(DataState.Init)
    val orderHistoryState : State<DataState<List<OrderHistory>>> = _orderHistoryState

    var formState by mutableStateOf(OrderHistoryState())

    init {
        getOrderHistory(formState.mode)
    }

    fun onEvent(event : OrderHistoryOnEvent){
        viewModelScope.launch {
            when(event){
                is OrderHistoryOnEvent.ModeChanged -> {
                    formState = formState.copy(mode = event.mode)
                    getOrderHistory(event.mode)
                }
                is OrderHistoryOnEvent.getOrderHistory ->{
                    getOrderHistory(formState.mode)
                }
                is OrderHistoryOnEvent.RefreshData ->{
                    formState = formState.copy(isRefresh = true)
                    getOrderHistory(formState.mode)
                }
                is OrderHistoryOnEvent.StopRefresh ->{
                    formState = formState.copy(isRefresh = false)
                }
                is OrderHistoryOnEvent.QRCodeBottomSheetChange -> {
                    formState = formState.copy(isQRCodeBottomSheet = event.isQRCodeBottomSheet)
                }
                is OrderHistoryOnEvent.SetOrderNumber -> {
                    formState = formState.copy(orderNumber = event.orderNumber)
                }
                is OrderHistoryOnEvent.SetOrderId -> {
                    formState = formState.copy(orderId = event.orderId)
                }
            }
        }
    }

    private fun getOrderHistory(status : Int) {
        viewModelScope.launch {
            orderHistoryUseCase.execute(status = status).onEach {
                _orderHistoryState.value = it
            }.launchIn(viewModelScope)
        }
    }
}

sealed class OrderHistoryOnEvent{

    data class ModeChanged(val mode: Int) : OrderHistoryOnEvent()
    object RefreshData :OrderHistoryOnEvent()
    object StopRefresh :OrderHistoryOnEvent()
    object getOrderHistory : OrderHistoryOnEvent()
    data class QRCodeBottomSheetChange(val isQRCodeBottomSheet: Boolean): OrderHistoryOnEvent()
    data class SetOrderNumber(val orderNumber: String) : OrderHistoryOnEvent()
    data class SetOrderId(val orderId: String) : OrderHistoryOnEvent()


}


data class OrderHistoryState(
    val mode: Int = 0,
    val isRefresh: Boolean = false,
    val isQRCodeBottomSheet: Boolean = false,
    val orderId : String = "",
    val orderNumber : String = "",
)