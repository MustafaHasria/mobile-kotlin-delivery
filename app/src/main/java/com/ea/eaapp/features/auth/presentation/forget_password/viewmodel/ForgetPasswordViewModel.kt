package com.ea.eaapp.features.auth.presentation.forget_password.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ea.eaapp.core.app.UiText
import com.ea.eaapp.features.auth.domain.usercase.ForgetPasswordCodeUseCase
import com.ea.eaapp.features.auth.domain.usercase.ValidateEmailUseCase
import com.ea.eaapp.features.common.state_render.DataState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ForgetPasswordViewModel @Inject constructor(
    private val validateEmailUseCase: ValidateEmailUseCase,
    private val forgetPasswordCodeUseCase: ForgetPasswordCodeUseCase
) : ViewModel() {

    private val _forgetPasswordState = mutableStateOf<DataState<Unit>>(DataState.Init)
    val forgetPasswordState: State<DataState<Unit>> = _forgetPasswordState

    var formState by mutableStateOf(ForgetPasswordState())

    fun onEvent(event: ForgetPasswordEvent) {
        viewModelScope.launch {
            when (event) {
                is ForgetPasswordEvent.EmailChanged -> {
                    formState = formState.copy(email = event.email)
                    validateEmail()
                }
                is ForgetPasswordEvent.Submit -> {
                    if (validateEmail()) {
                        submit()
                    }
                }
                is ForgetPasswordEvent.Done -> {
                    _forgetPasswordState.value = DataState.Init
                    formState = ForgetPasswordState()
                }
            }
        }
    }

    private suspend fun submit() {
        forgetPasswordCodeUseCase.execute(formState.email).collect {
            _forgetPasswordState.value = it
        }
    }

    private suspend fun validateEmail(): Boolean {
        val emailResult = validateEmailUseCase.execute(formState.email)
        formState = formState.copy(emailError = emailResult.errorMessage)
        return emailResult.successful
    }

    fun onDispose() {
        formState = ForgetPasswordState()
        _forgetPasswordState.value = DataState.Init
    }
}

sealed class ForgetPasswordEvent {
    data class EmailChanged(val email: String) : ForgetPasswordEvent()
    object Submit : ForgetPasswordEvent()
    object Done : ForgetPasswordEvent()
}

data class ForgetPasswordState(
    val email: String = "",
    val emailError: UiText? = null,
)