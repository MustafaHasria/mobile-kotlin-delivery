package com.ea.eaapp.features.restaurant.presentation.work_time.viewmodel

import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.restaurant.domain.model.WorkTime
import com.ea.eaapp.features.restaurant.domain.usecase.GetRestaurantWorkTimesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WorkTimeViewModel @Inject constructor(
    private val getRestaurantWorkTimesUseCase: GetRestaurantWorkTimesUseCase
) : ViewModel() {

    private val _getRestaurantWorkTimesState = mutableStateOf<DataState<List<WorkTime>>>(DataState.Init)
    val getRestaurantWorkTimesState: State<DataState<List<WorkTime>>> = _getRestaurantWorkTimesState

    var formState by mutableStateOf(WorkTimeState())

    fun onEvent(event: WorkTimeEvent) {
        viewModelScope.launch {
            when (event) {
                is WorkTimeEvent.RestaurantIdChange -> {
                    formState = formState.copy(restaurantId = event.restaurantId)
                }
                is WorkTimeEvent.GetRestaurantWorkTimes -> {
                    getRestaurantWorkTimes()
                }
            }
        }
    }

    private suspend fun getRestaurantWorkTimes() {
        getRestaurantWorkTimesUseCase.execute(formState.restaurantId).onEach {
            _getRestaurantWorkTimesState.value = it
        }.launchIn(viewModelScope)
    }

}

sealed class WorkTimeEvent {
    object GetRestaurantWorkTimes: WorkTimeEvent()
    data class RestaurantIdChange(val restaurantId: String) : WorkTimeEvent()
}

data class WorkTimeState(
    val restaurantId: String = "",
)