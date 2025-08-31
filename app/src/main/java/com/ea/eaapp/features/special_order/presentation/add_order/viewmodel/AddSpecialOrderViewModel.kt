package com.ea.eaapp.features.special_order.presentation.add_order.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ea.eaapp.core.app.UiText
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.special_order.domain.model.AddSpecialOrder
import com.ea.eaapp.features.special_order.domain.usecase.AddSpecialOrderUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddSpecialOrderViewModel @Inject constructor(
    private val addSpecialOrderUseCase: AddSpecialOrderUseCase
) : ViewModel() {

    private val _addSpecialOrderState = mutableStateOf<DataState<String>>(DataState.Init)
    val addSpecialOrderState: State<DataState<String>> = _addSpecialOrderState

    var formState by mutableStateOf(AddSpecialOrderState())

    fun onEvent(event: AddSpecialOrderEvent) {
        viewModelScope.launch {
            when (event) {
                is AddSpecialOrderEvent.ToggleChange -> {
                    formState = formState.copy(toggleState = event.toggleState)
                }
                is AddSpecialOrderEvent.PaymentTypeChange -> {
                    formState = formState.copy(paymentType = event.paymentType)
                }
                is AddSpecialOrderEvent.SenderLocationChanged -> {
                    formState = formState.copy(senderLocation = event.senderLocation)
                    formState = formState.copy(senderLat = event.lat)
                    formState = formState.copy(senderLon = event.lon)
                }
                is AddSpecialOrderEvent.DeliveryLocationChanged -> {
                    formState = formState.copy(deliveryLocation = event.deliveryLocation)
                    formState = formState.copy(deliveryLat = event.lat)
                    formState = formState.copy(deliveryLon = event.lon)
                }
                is AddSpecialOrderEvent.NoteChange -> {
                    formState = formState.copy(note = event.note)
                }
                is AddSpecialOrderEvent.CouponCodeChange -> {
                    formState = formState.copy(couponCode = event.couponCode)
                }
                is AddSpecialOrderEvent.Submit -> {
                    submit()
                }
            }
        }
    }

    private suspend fun submit() {
        val addSpecialOrder = if (formState.toggleState == 0) {
            AddSpecialOrder(
                isPackage = true,
                shopName = formState.storeName,
                orderDetails = formState.orderDetails,
                paymentType = formState.paymentType,
                note = formState.note,
                receiveLocationLat = formState.deliveryLat,
                receiveLocationLong = formState.deliveryLon,
                destinationLocationLat = formState.senderLat,
                destinationLocationLong = formState.senderLon,
                receiveAddressId = formState.deliveryAddressId,
                destinationAddressId = formState.senderAddressId,
                discountCodeId = formState.couponCode,
            )
        } else {
            AddSpecialOrder(
                isPackage = false,
                shopName = formState.storeName,
                orderDetails = formState.orderDetails,
                paymentType = formState.paymentType,
                note = formState.note,
                receiveLocationLat = formState.deliveryLat,
                receiveLocationLong = formState.deliveryLon,
                destinationLocationLat = formState.senderLat,
                destinationLocationLong = formState.senderLon,
                receiveAddressId = formState.deliveryAddressId,
                destinationAddressId = formState.senderAddressId,
                discountCodeId = formState.couponCode,
            )
        }
        addSpecialOrderUseCase.execute(addSpecialOrder).onEach {
            _addSpecialOrderState.value = it
        }
    }

}

sealed class AddSpecialOrderEvent {
    data class ToggleChange(val toggleState: Int) : AddSpecialOrderEvent()
    data class PaymentTypeChange(val paymentType: Int) : AddSpecialOrderEvent()
    data class SenderLocationChanged(val senderLocation: String = "", val lat: Double = 0.0, val lon: Double = 0.0) : AddSpecialOrderEvent()
    data class DeliveryLocationChanged(val deliveryLocation: String = "", val lat: Double = 0.0, val lon: Double = 0.0) : AddSpecialOrderEvent()
    data class NoteChange(val note: String) : AddSpecialOrderEvent()
    data class CouponCodeChange(val couponCode: String) : AddSpecialOrderEvent()
    object Submit : AddSpecialOrderEvent()
}

data class AddSpecialOrderState(
    val toggleState: Int = 1,
    val paymentType: Int = 0,
    val storeName: String = "",
    val storeNameError: UiText? = null,
    val orderDetails: String = "",
    val orderDetailsError: UiText? = null,
    val senderLocation: String = "",
    val senderAddressId: String = "",
    val senderLocationError: UiText? = null,
    val senderLat: Double = 0.0,
    val senderLon: Double = 0.0,
    val deliveryLocation: String = "",
    val deliveryAddressId: String = "",
    val deliveryLat: Double = 0.0,
    val deliveryLon: Double = 0.0,
    val deliveryLocationError: UiText? = null,
    val note: String = "",
    val noteError: UiText? = null,
    val couponCode: String = "",
)