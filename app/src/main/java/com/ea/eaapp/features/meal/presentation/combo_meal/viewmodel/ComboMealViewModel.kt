package com.ea.eaapp.features.meal.presentation.combo_meal.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ea.eaapp.features.combo.domain.model.ComboOffer
import com.ea.eaapp.features.combo.domain.usecase.GetCombOfferByIdUseCase
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.meal.presentation.meal.viewmodel.MealEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ComboMealViewModel @Inject constructor(
    private val getCombOfferByIdUseCase: GetCombOfferByIdUseCase
): ViewModel() {
    private val _comboMealState = mutableStateOf<DataState<ComboOffer>>(DataState.Init)
    val comboMealState: State<DataState<ComboOffer>> = _comboMealState

    var formState by mutableStateOf(ComboMealState())

    init {
        onEvent(ComboMealEvent.GetComboMealInfo(""))
    }
    fun onEvent(event: ComboMealEvent) {
        viewModelScope.launch {
            when (event) {
                is ComboMealEvent.GetComboMealInfo -> {
                    getComboMealDetails()
                }
                is ComboMealEvent.NoteChanged -> {
                    formState = formState.copy(note = event.note)
                }
                is ComboMealEvent.AddCount -> {
                    val count = formState.count + 1
                    formState = formState.copy(count = count)
                }
                is ComboMealEvent.MinusCount -> {
                    if (formState.count > 1) {
                        val count = formState.count - 1
                        formState = formState.copy(count = count)
                    }
                }
            }
        }
    }

    private suspend fun getComboMealDetails() {
        getCombOfferByIdUseCase.execute(formState.productId).onEach {
            _comboMealState.value = it
        }.launchIn(viewModelScope)
    }

}

sealed class ComboMealEvent {
    data class GetComboMealInfo(val productId: String) : ComboMealEvent()
    data class NoteChanged(val note: String) : ComboMealEvent()
    object AddCount: ComboMealEvent()
    object MinusCount: ComboMealEvent()
}

data class ComboMealState(
    val productId: String = "f13bab2d-89d1-4f34-1b0d-08db3680dfb0",
    val note: String = "",
    val count: Int = 1,
)