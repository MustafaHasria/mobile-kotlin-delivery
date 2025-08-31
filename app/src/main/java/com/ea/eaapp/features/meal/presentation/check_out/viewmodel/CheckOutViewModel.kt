package com.ea.eaapp.features.meal.presentation.check_out.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.meal.domain.model.ProductInfo
import com.ea.eaapp.features.meal.domain.usecase.GetProductInfoUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CheckOutViewModel @Inject constructor(
    private val getProductInfoUseCase: GetProductInfoUseCase
): ViewModel() {

    private val _productsInfoState = mutableStateOf<DataState<List<ProductInfo>>>(DataState.Init)
    val productsInfoState: State<DataState<List<ProductInfo>>> = _productsInfoState

    var formState by mutableStateOf(CheckOutState())

    fun onEvent(event: CheckOutEvent) {
        viewModelScope.launch {
            when (event) {
                is CheckOutEvent.GetProductInfo -> {
                    getProductsInfo(event.productIds)
                }
            }
        }
    }

    private suspend fun getProductsInfo(ids: List<String>) {
        getProductInfoUseCase.execute(ids).onEach {
            _productsInfoState.value = it
        }.launchIn(viewModelScope)
    }
}

sealed class CheckOutEvent {
    data class GetProductInfo(val productIds: List<String>) : CheckOutEvent()
}

data class CheckOutState(
    val count: Int = 0
)