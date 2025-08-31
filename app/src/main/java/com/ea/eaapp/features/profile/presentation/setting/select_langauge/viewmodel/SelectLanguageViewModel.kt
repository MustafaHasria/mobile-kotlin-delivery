package com.ea.eaapp.features.profile.presentation.setting.select_langauge.viewmodel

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
class SelectLanguageViewModel@Inject constructor(): ViewModel() {
    var formState by mutableStateOf(SelectLanguageState())

    init {
        when(AppPreferences.getSelectedLanguage()) {
            Constants.DEFAULT_SYSTEM_LOCALE_LANG -> {
                onEvent(SelectLanguageEvent.DefaultLanguageSelect)
            }
            Constants.ARABIC_LOCALE_LANG -> {
                onEvent(SelectLanguageEvent.ArabicLanguageSelect)
            }
            Constants.ENGLISH_LOCALE_LANG -> {
                onEvent(SelectLanguageEvent.EnglishLanguageSelect)
            }
        }
    }
    fun onEvent(event: SelectLanguageEvent) {
        viewModelScope.launch {
            when (event) {
                is SelectLanguageEvent.DefaultLanguageSelect -> {
                    formState = formState.copy(isDefaultLanguage = true)
                    formState = formState.copy(isEnglishLanguage = false)
                    formState = formState.copy(isArabicLanguage = false)
                }
                is SelectLanguageEvent.EnglishLanguageSelect -> {
                    formState = formState.copy(isDefaultLanguage = false)
                    formState = formState.copy(isEnglishLanguage = true)
                    formState = formState.copy(isArabicLanguage = false)
                }
                is SelectLanguageEvent.ArabicLanguageSelect -> {
                    formState = formState.copy(isDefaultLanguage = false)
                    formState = formState.copy(isEnglishLanguage = false)
                    formState = formState.copy(isArabicLanguage = true)
                }

            }
        }
    }
}

sealed class SelectLanguageEvent {
    object DefaultLanguageSelect : SelectLanguageEvent()
    object EnglishLanguageSelect : SelectLanguageEvent()
    object ArabicLanguageSelect : SelectLanguageEvent()
}

data class SelectLanguageState(
    val isDefaultLanguage: Boolean = false,
    val isEnglishLanguage: Boolean = false,
    val isArabicLanguage: Boolean = false,
)