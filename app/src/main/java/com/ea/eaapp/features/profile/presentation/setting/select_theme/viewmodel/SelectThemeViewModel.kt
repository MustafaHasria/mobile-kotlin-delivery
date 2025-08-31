package com.ea.eaapp.features.profile.presentation.setting.select_theme.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ea.eaapp.core.app.AppPreferences
import com.ea.eaapp.core.app.Constants
import com.ea.eaapp.features.profile.presentation.setting.setting.viewModel.SettingEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SelectThemeViewModel @Inject constructor() : ViewModel() {
    var formState by mutableStateOf(SelectThemeState())

    init {
//        when(AppPreferences.getSelectedLanguage()) {
//            Constants.DEFAULT_SYSTEM_LOCALE_LANG -> {
//                onEvent(SelectLanguageEvent.DefaultLanguageSelect)
//            }
//            Constants.ARABIC_LOCALE_LANG -> {
//                onEvent(SelectLanguageEvent.ArabicLanguageSelect)
//            }
//            Constants.ENGLISH_LOCALE_LANG -> {
//                onEvent(SelectLanguageEvent.EnglishLanguageSelect)
//            }
//        }
        onEvent(SelectThemeEvent.DefaultThemeSelect)
    }

    fun onEvent(event: SelectThemeEvent) {
        viewModelScope.launch {
            when (event) {
                is SelectThemeEvent.DefaultThemeSelect -> {
                    formState = formState.copy(isDefaultTheme = true)
                    formState = formState.copy(isLightTheme = false)
                    formState = formState.copy(isDarkTheme = false)
                }
                is SelectThemeEvent.LightThemeSelect -> {
                    formState = formState.copy(isDefaultTheme = false)
                    formState = formState.copy(isLightTheme = true)
                    formState = formState.copy(isDarkTheme = false)
                }
                is SelectThemeEvent.DarkThemeSelect -> {
                    formState = formState.copy(isDefaultTheme = false)
                    formState = formState.copy(isLightTheme = false)
                    formState = formState.copy(isDarkTheme = true)
                }

            }
        }
    }
}

sealed class SelectThemeEvent {
    object DefaultThemeSelect : SelectThemeEvent()
    object LightThemeSelect : SelectThemeEvent()
    object DarkThemeSelect : SelectThemeEvent()
}

data class SelectThemeState(
    val isDefaultTheme: Boolean = false,
    val isLightTheme: Boolean = false,
    val isDarkTheme: Boolean = false,
)