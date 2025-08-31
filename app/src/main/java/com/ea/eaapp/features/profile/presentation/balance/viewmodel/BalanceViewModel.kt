package com.ea.eaapp.features.profile.presentation.balance.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.profile.domain.model.BalanceProcess
import com.ea.eaapp.features.profile.domain.model.LoyaltyPoint
import com.ea.eaapp.features.profile.domain.usecase.BalanceProcessUseCase
import com.ea.eaapp.features.profile.domain.usecase.GetLoyaltyPointUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BalanceViewModel @Inject constructor(
    private val balanceProcessUseCase: BalanceProcessUseCase,
    private val getLoyaltyPointUseCase: GetLoyaltyPointUseCase
) : ViewModel() {
    /*
* 0 -> Bonus history
* 1 -> Balance
*/
    val toggleButton = mutableStateOf(1)

    private val _balanceState = mutableStateOf<DataState<BalanceProcess>>(DataState.Init)
    val balanceState : State<DataState<BalanceProcess>> = _balanceState

    private val _loyaltyPointState = mutableStateOf<DataState<LoyaltyPoint>>(DataState.Init)
    val loyaltyPointState : State<DataState<LoyaltyPoint>> = _loyaltyPointState
    init {

    }
    fun onEvent(event : BalanceInformationEvent){
        viewModelScope.launch {
            when(event){
                is BalanceInformationEvent.GetBalanceInformation ->{
                    getBalanceInformation()
                }
                is BalanceInformationEvent.GetLoyaltyPoint ->{
                    getLoyaltyPoint()
                }
            }
        }
    }

    private suspend fun getBalanceInformation(){
        balanceProcessUseCase.execute(Unit).onEach {
            _balanceState.value = it
        }.launchIn(viewModelScope)
    }

    private suspend fun getLoyaltyPoint(){
        getLoyaltyPointUseCase.execute(Unit).onEach {
            _loyaltyPointState.value = it
        }.launchIn(viewModelScope)
    }

}

sealed class BalanceInformationEvent{

    object GetBalanceInformation : BalanceInformationEvent()

    object GetLoyaltyPoint : BalanceInformationEvent()
}

