package com.ea.eaapp.features.order.presentation.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.order.domain.model.DeliveredOrderDetails
import com.ea.eaapp.features.order.domain.usecase.GetDeliveredOrderDetailsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DeliveredOrderViewModel @Inject constructor(
    private val getDeliveredOrderDetailsUseCase: GetDeliveredOrderDetailsUseCase
): ViewModel() {

    private val _deliveredOrderDetailsState = mutableStateOf<DataState<DeliveredOrderDetails>>(DataState.Init)
    val deliveredOrderDetailsState : State<DataState<DeliveredOrderDetails>> = _deliveredOrderDetailsState


    fun onEvent(event : DeliveredOrderOnEvent) {
        viewModelScope.launch {
            when (event) {
                is DeliveredOrderOnEvent.GetDeliveredOrderDetails ->{
                    getDeliveredOrderDetails(event.orderId)
                }

            }
        }
    }

    private suspend fun getDeliveredOrderDetails(orderId: String){
        viewModelScope.launch {
            getDeliveredOrderDetailsUseCase.execute(orderId).collect{
                _deliveredOrderDetailsState.value = it
            }
        }
    }


}


sealed class DeliveredOrderOnEvent{

    data class GetDeliveredOrderDetails(val orderId: String) : DeliveredOrderOnEvent()

}