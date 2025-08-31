package com.ea.eaapp.features.auth.presentation.reset_password.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ea.eaapp.core.app.Constants
import com.ea.eaapp.core.app.UiText
import com.ea.eaapp.features.auth.domain.model.ConfirmPassword
import com.ea.eaapp.features.auth.domain.model.ResetPassword
import com.ea.eaapp.features.auth.domain.usercase.ResetPasswordCodeUseCase
import com.ea.eaapp.features.auth.domain.usercase.ValidateConfirmPasswordUseCase
import com.ea.eaapp.features.auth.domain.usercase.ValidatePasswordUseCase
import com.ea.eaapp.features.common.state_render.DataState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ResetPasswordViewModel @Inject constructor(
    private val validatePasswordUseCase: ValidatePasswordUseCase,
    private val validateConfirmPasswordUseCase: ValidateConfirmPasswordUseCase,
    private val resetPasswordCodeUseCase: ResetPasswordCodeUseCase
) : ViewModel() {

    private val _resetPasswordState = mutableStateOf<DataState<Unit>>(DataState.Init)
    val resetPasswordState: State<DataState<Unit>> = _resetPasswordState

    var formState by mutableStateOf(ResetPasswordState())

    fun onEvent(event: ResetPasswordEvent) {
        viewModelScope.launch {
            when (event) {
                is ResetPasswordEvent.PasswordChanged -> {
                    formState = formState.copy(password = event.password)
                    validatePassword()
                }
                is ResetPasswordEvent.ConfirmPasswordChanged -> {
                    formState = formState.copy(confirmPassword = event.confirmPassword)
                    validateConfirmPassword()
                }
                is ResetPasswordEvent.VisiblePasswordChanged -> {
                    formState = formState.copy(isVisiblePassword = event.isVisiblePassword)
                }
                is ResetPasswordEvent.VisibleConfirmPasswordChanged -> {
                    formState = formState.copy(isVisibleConfirmPassword = event.isVisibleConfirmPassword)
                }
                is ResetPasswordEvent.Submit -> {
                    if (validatePassword() && validateConfirmPassword()) {
                        submit(event.email)
                    }
                }
                is ResetPasswordEvent.Done -> {
                    _resetPasswordState.value = DataState.Init
                    formState = ResetPasswordState()
                }
            }
        }
    }

    private suspend fun submit(email: String) {
        resetPasswordCodeUseCase.execute(
            ResetPassword(
                email = email,
                password = formState.password,
                role = Constants.USER_ROLE_CUSTOMER
            )
        ).collect {
            _resetPasswordState.value = it
        }
    }

    private suspend fun validatePassword(): Boolean {
        val passwordResult = validatePasswordUseCase.execute(formState.password)
        formState = formState.copy(passwordError = passwordResult.errorMessage)
        return passwordResult.successful
    }

    private suspend fun validateConfirmPassword(): Boolean {
        val confirmPasswordResult = validateConfirmPasswordUseCase.execute(
            ConfirmPassword(
                password = formState.password,
                repeatPassword = formState.confirmPassword
            )
        )
        formState = formState.copy(confirmPasswordError = confirmPasswordResult.errorMessage)
        return confirmPasswordResult.successful
    }

    fun onDispose() {
        formState = ResetPasswordState()
        _resetPasswordState.value = DataState.Init
    }
}

sealed class ResetPasswordEvent {
    data class PasswordChanged(val password: String) : ResetPasswordEvent()
    data class ConfirmPasswordChanged(val confirmPassword: String) : ResetPasswordEvent()
    data class VisiblePasswordChanged(val isVisiblePassword: Boolean) : ResetPasswordEvent()
    data class VisibleConfirmPasswordChanged(val isVisibleConfirmPassword: Boolean) : ResetPasswordEvent()
    data class Submit(val email: String) : ResetPasswordEvent()
    object Done : ResetPasswordEvent()
}

data class ResetPasswordState(
    val password: String = "",
    val passwordError: UiText? = null,
    val isVisiblePassword: Boolean = false,
    val confirmPassword: String = "",
    val confirmPasswordError: UiText? = null,
    val isVisibleConfirmPassword: Boolean = false,
    )