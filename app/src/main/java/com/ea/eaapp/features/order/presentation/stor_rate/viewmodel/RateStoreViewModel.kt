package com.ea.eaapp.features.order.presentation.stor_rate.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.order.domain.model.AddRestaurantReview
import com.ea.eaapp.features.order.domain.model.DeliveredOrderDetails
import com.ea.eaapp.features.order.domain.usecase.AddRestaurantReviewUseCase
import com.ea.eaapp.features.order.domain.usecase.GetDeliveredOrderDetailsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RateStoreViewModel @Inject constructor(
    private val getDeliveredOrderDetailsUseCase: GetDeliveredOrderDetailsUseCase,
    private val addRestaurantReviewUseCase: AddRestaurantReviewUseCase
) : ViewModel(){

    private val _orderDetailsState = mutableStateOf<DataState<DeliveredOrderDetails>>(DataState.Init)
    val orderDetailsState : State<DataState<DeliveredOrderDetails>> = _orderDetailsState

    private val _addRestaurantReviewState = mutableStateOf<DataState<Unit>>(DataState.Init)
    val addRestaurantReviewState : State<DataState<Unit>> = _addRestaurantReviewState



    var formState by mutableStateOf(RateStoreState())

    fun onEvent(event: RateStoreEvent) {
        viewModelScope.launch {
            when (event) {
                is RateStoreEvent.StateChanged -> {
                    formState = formState.copy(mode = event.mode)
                }
                is RateStoreEvent.BtnOneChanged -> {
                    formState = formState.copy(btn1 = event.btn1)
                }
                is RateStoreEvent.BtnTwoChanged -> {
                    formState = formState.copy(btn2 = event.btn2)
                }
                is RateStoreEvent.BtnThreeChanged -> {
                    formState = formState.copy(btn3 = event.btn3)
                }
                is RateStoreEvent.BtnFourChanged -> {
                    formState = formState.copy(btn4 = event.btn4)
                }
                is RateStoreEvent.BtnFiveChanged -> {
                    formState = formState.copy(btn5 = event.btn5)
                }
                is RateStoreEvent.BtnSixChanged -> {
                    formState = formState.copy(btn6 = event.btn6)
                }
                is RateStoreEvent.BtnSevenChanged -> {
                    formState = formState.copy(btn7 = event.btn7)
                }
                is RateStoreEvent.BtnEightChanged -> {
                    formState = formState.copy(btn8 = event.btn8)
                }
                is RateStoreEvent.BtnNineChanged -> {
                    formState = formState.copy(btn9 = event.btn9)
                }
                is RateStoreEvent.BtnTenChanged -> {
                    formState = formState.copy(btn10 = event.btn10)
                }
                is RateStoreEvent.GetOrderDetails -> {
                    getOrderDetails(orderId = event.orderId)
                }
                is RateStoreEvent.AddRestaurantReview -> {
                    addRestaurantReview(comment = event.comment,star= event.star, restaurantId = event.restaurantId)
                }
                is RateStoreEvent.SetStoreReview -> {
                    formState.storeReview = formState.storeReview + event.review
                }
            }
        }
    }
    private suspend fun getOrderDetails(orderId: String){
        viewModelScope.launch {
            getDeliveredOrderDetailsUseCase.execute(orderId).collect{
                _orderDetailsState.value = it
            }
        }
    }

    private suspend fun addRestaurantReview(comment: String ,star:Int ,restaurantId: String){
        viewModelScope.launch {
            addRestaurantReviewUseCase.execute(AddRestaurantReview(
                comment = comment,
                starsCount = star,
                resturantId = restaurantId
            )).collect{
                _addRestaurantReviewState.value = it
            }
        }
    }

}


sealed class RateStoreEvent {
    data class StateChanged(val mode: Int) : RateStoreEvent()
    data class BtnOneChanged(val btn1: Boolean) : RateStoreEvent()
    data class BtnTwoChanged(val btn2: Boolean) : RateStoreEvent()
    data class BtnThreeChanged(val btn3: Boolean) : RateStoreEvent()
    data class BtnFourChanged(val btn4: Boolean) : RateStoreEvent()
    data class BtnFiveChanged(val btn5: Boolean) : RateStoreEvent()
    data class BtnSixChanged(val btn6: Boolean) : RateStoreEvent()
    data class BtnSevenChanged(val btn7: Boolean) : RateStoreEvent()
    data class BtnEightChanged(val btn8: Boolean) : RateStoreEvent()
    data class BtnNineChanged(val btn9: Boolean) : RateStoreEvent()
    data class BtnTenChanged(val btn10: Boolean) : RateStoreEvent()
    data class GetOrderDetails(val orderId: String) : RateStoreEvent()
    data class SetStoreReview(val review: String) : RateStoreEvent()
    data class AddRestaurantReview(val comment: String , val star:Int , val restaurantId: String) : RateStoreEvent()
}

data class RateStoreState(
    val mode: Int = 0,
    val btn1 : Boolean = false,
    val btn2 : Boolean = false,
    val btn3 : Boolean = false,
    val btn4 : Boolean = false,
    val btn5 : Boolean = false,
    val btn6 : Boolean = false,
    val btn7 : Boolean = false,
    val btn8 : Boolean = false,
    val btn9 : Boolean = false,
    val btn10 : Boolean = false,
    var storeReview: String = "",
)

