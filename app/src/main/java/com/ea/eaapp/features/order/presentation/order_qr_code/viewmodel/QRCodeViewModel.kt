package com.ea.eaapp.features.order.presentation.order_qr_code.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.order.domain.model.QRCodeRequest
import com.ea.eaapp.features.order.domain.usecase.GetUserQrCodeUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class QRCodeViewModel @Inject constructor(
    private val getUserQrCodeUseCase: GetUserQrCodeUseCase,
) : ViewModel() {

    private val _qrCodeState = mutableStateOf<DataState<String>>(DataState.Init)
    val qrCodeState : State<DataState<String>> = _qrCodeState

    fun onEvent(event : QRCodeOnEvent) {
        viewModelScope.launch {
            when (event) {
                is QRCodeOnEvent.GetQRCode -> {
                    getQRCode(event.orderId , event.orderNumber)
                }
            }
        }
    }

    suspend fun getQRCode(orderId: String,orderNumber:String){
        viewModelScope.launch {
            getUserQrCodeUseCase.execute(
                QRCodeRequest(
                    orderId = orderId,
                    orderNumber = orderNumber
                )
            ).collect{
                _qrCodeState.value = it
            }
        }
    }
}

sealed class QRCodeOnEvent{

    data class GetQRCode(val orderId: String , val orderNumber:String) : QRCodeOnEvent()

}
