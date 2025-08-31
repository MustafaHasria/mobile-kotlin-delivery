package com.ea.eaapp.features.home.presentation.map.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MapViewModel @Inject constructor(): ViewModel() {

    var formState by mutableStateOf(MapState())

    fun onEvent(event: MapEvent) {
        viewModelScope.launch {
            when (event) {
                is MapEvent.PermissionChanged -> {
                    formState = formState.copy(isGranted = event.isGranted)
                }
            }
        }
    }

}

sealed class MapEvent {
    data class PermissionChanged(val isGranted: Boolean) : MapEvent()
}

data class MapState(
    val isGranted: Boolean = false,
)