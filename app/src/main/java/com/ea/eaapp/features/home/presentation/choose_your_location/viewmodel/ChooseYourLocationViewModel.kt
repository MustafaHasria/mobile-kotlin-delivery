package com.ea.eaapp.features.home.presentation.choose_your_location.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ea.eaapp.core.app.UiText
import com.google.android.gms.maps.model.LatLng
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChooseYourLocationViewModel @Inject constructor(): ViewModel() {

    var formState by mutableStateOf(ChooseYourLocationState())

    fun onEvent(event: ChooseYourLocationEvent) {
        viewModelScope.launch {
            when(event) {
                is ChooseYourLocationEvent.ReturnLatLng -> {
                    formState = formState.copy(latLng = event.latLng)
                }
            }
        }
    }
}

sealed class ChooseYourLocationEvent {
    data class ReturnLatLng(val latLng: LatLng): ChooseYourLocationEvent()
}

data class ChooseYourLocationState(
    val latLng: LatLng? = null
)