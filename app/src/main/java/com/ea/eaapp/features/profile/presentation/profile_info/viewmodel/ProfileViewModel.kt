package com.ea.eaapp.features.profile.presentation.profile_info.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ea.eaapp.core.app.UiText
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor() : ViewModel() {

    var formState by mutableStateOf(ProfileState())

    fun onEvent(event: ProfileEvent) {
        viewModelScope.launch {
            when(event) {
                is ProfileEvent.OpenImageDialogChanged -> {
                    formState = formState.copy(isImageDialogOpen = event.isImageDialogOpen)
                }
            }
        }
    }
}

sealed class ProfileEvent {
    data class OpenImageDialogChanged(val isImageDialogOpen: Boolean) : ProfileEvent()
}

data class ProfileState(
    val isImageDialogOpen: Boolean = false
)

