package com.ea.eaapp.features.meal.presentation.meal.viewmodel

import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.meal.domain.model.Product
import com.ea.eaapp.features.meal.domain.usecase.GetProductDetailsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MealViewModel @Inject constructor(
    private val getProductDetailsUseCase: GetProductDetailsUseCase,
) : ViewModel() {
    private val _mealState = mutableStateOf<DataState<Product>>(DataState.Init)
    val mealState: State<DataState<Product>> = _mealState

    var formState by mutableStateOf(MealState())

    init {
        Log.d("TAG", ": init")
        viewModelScope.launch {
            getProductDetails()
        }
    }
    fun onEvent(event: MealEvent) {
        viewModelScope.launch {
            when (event) {
                is MealEvent.GetMealInfo -> {
                    getProductDetails()
                }
                is MealEvent.NoteChanged -> {
                    formState = formState.copy(note = event.note)
                }
                is MealEvent.AddCount -> {
                    val count = formState.count + 1
                    formState = formState.copy(count = count)
                }
                is MealEvent.MinusCount -> {
                    if (formState.count > 1) {
                        val count = formState.count - 1
                        formState = formState.copy(count = count)
                    }
                }
                is MealEvent.IsNoteExpanded -> {
                    val state = formState.isNoteExpanded
                    formState = formState.copy(isNoteExpanded = !state)
                }
                is MealEvent.IsIngredientExpanded -> {
                    val state = formState.isIngredientExpanded
                    formState = formState.copy(isIngredientExpanded = !state)
                }
            }
        }
    }

    private suspend fun getProductDetails() {
        getProductDetailsUseCase.execute(formState.productId).onEach {
            _mealState.value = it
        }.launchIn(viewModelScope)
    }
}

sealed class MealEvent {
    data class GetMealInfo(val productId: String) : MealEvent()
    data class NoteChanged(val note: String): MealEvent()
    object IsNoteExpanded: MealEvent()
    object IsIngredientExpanded: MealEvent()
    object AddCount: MealEvent()
    object MinusCount: MealEvent()
}

data class MealState(
    val productId: String = "b8ff19c3-a57f-4af6-6796-08db342d7f03",
    val count: Int = 1,
    val note: String = "",
    val isNoteExpanded: Boolean = false,
    val isIngredientExpanded: Boolean = false,
)