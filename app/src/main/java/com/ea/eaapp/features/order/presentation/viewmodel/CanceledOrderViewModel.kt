package com.ea.eaapp.features.order.presentation.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.order.domain.model.CanceledOrderDetails
import com.ea.eaapp.features.order.domain.model.OrderHistory
import com.ea.eaapp.features.order.domain.usecase.GetCanceledOrderDetailsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class CanceledOrderViewModel @Inject constructor(
    private val getCanceledOrderDetailsUseCase: GetCanceledOrderDetailsUseCase
):ViewModel() {

    private val _canceledOrderDetailsState = mutableStateOf<DataState<CanceledOrderDetails>>(DataState.Init)
    val canceledOrderDetailsState : State<DataState<CanceledOrderDetails>> = _canceledOrderDetailsState

    fun onEvent(event : CanceledOrderOnEvent) {
        viewModelScope.launch {
            when (event) {
                is CanceledOrderOnEvent.GetCanceledOrderDetails ->{
                    getCanceledOrderDetails(event.orderId)
                }

            }
        }
    }

    private suspend fun getCanceledOrderDetails(orderId: String){
        viewModelScope.launch {
            getCanceledOrderDetailsUseCase.execute(orderId).collect{
                _canceledOrderDetailsState.value = it
            }
        }
    }


}
sealed class CanceledOrderOnEvent{
    data class GetCanceledOrderDetails(val orderId: String) : CanceledOrderOnEvent()
}

