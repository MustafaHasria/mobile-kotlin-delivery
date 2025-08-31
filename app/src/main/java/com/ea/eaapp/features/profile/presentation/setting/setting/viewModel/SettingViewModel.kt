package com.ea.eaapp.features.profile.presentation.setting.setting.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingViewModel @Inject constructor(): ViewModel() {
    var formState by mutableStateOf(SettingState())

    fun onEvent(event: SettingEvent) {
        viewModelScope.launch {
            when (event) {
                is SettingEvent.OpenLanguageDialogChanged -> {
                    formState = formState.copy(isOpenLanguageDialog = event.isOpenLanguageDialog)
                }
                is SettingEvent.OpenThemeDialogChanged -> {
                    formState = formState.copy(isOpenThemeDialog = event.isOpenThemeDialog)
                }
            }
        }
    }
}

sealed class SettingEvent {
    data class OpenLanguageDialogChanged(val isOpenLanguageDialog: Boolean) : SettingEvent()
    data class OpenThemeDialogChanged(val isOpenThemeDialog: Boolean) : SettingEvent()
}

data class SettingState(
    val isOpenLanguageDialog: Boolean = false,
    val isOpenThemeDialog: Boolean = false,
)