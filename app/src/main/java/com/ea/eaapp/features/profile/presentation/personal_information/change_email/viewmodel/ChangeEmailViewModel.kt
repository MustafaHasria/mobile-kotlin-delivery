package com.ea.eaapp.features.profile.presentation.personal_information.change_email.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ea.eaapp.core.app.AppPreferences
import com.ea.eaapp.core.app.UiText
import com.ea.eaapp.features.auth.domain.model.ConfirmEmail
import com.ea.eaapp.features.auth.domain.usercase.ValidateConfirmEmailUseCase
import com.ea.eaapp.features.auth.domain.usercase.ValidateEmailUseCase
import com.ea.eaapp.features.auth.domain.usercase.ValidatePasswordUseCase
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.profile.domain.model.UpdateEmail
import com.ea.eaapp.features.profile.domain.usecase.UpdateEmailUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChangeEmailViewModel @Inject constructor(
    private val validateEmailUseCase: ValidateEmailUseCase,
    private val validateConfirmEmailUseCase: ValidateConfirmEmailUseCase,
    private val validatePasswordUseCase: ValidatePasswordUseCase,
    private val updateEmailUseCase: UpdateEmailUseCase
) : ViewModel() {

    private val _changeEmailState = mutableStateOf<DataState<Unit>>(DataState.Init)
    val changeEmailState: State<DataState<Unit>> = _changeEmailState

    var formState by mutableStateOf(ChangeEmailState())

    fun onEvent(event: ChangeEmailEvent) {
        viewModelScope.launch {
            when (event) {
                is ChangeEmailEvent.EmailChanged -> {
                    formState = formState.copy(email = event.email)
                    validateEmail()
                }
                is ChangeEmailEvent.ConfirmEmailChanged -> {
                    formState = formState.copy(confirmEmail = event.confirmEmail)
                    validateConfirmEmail()
                }
                is ChangeEmailEvent.PasswordChanged -> {
                    formState = formState.copy(password = event.password)
                    validatePassword()
                }
                is ChangeEmailEvent.VisiblePasswordChanged -> {
                    formState = formState.copy(isVisiblePassword = event.isVisiblePassword)
                }
                is ChangeEmailEvent.Submit -> {
                    if (validateEmail() && validateConfirmEmail()) {
                        submit()
                    }
                }
                is ChangeEmailEvent.Done -> {
                    _changeEmailState.value = DataState.Init
                    formState = ChangeEmailState()
                }
            }
        }
    }

    private suspend fun submit() {
        updateEmailUseCase.execute(
            UpdateEmail(
                oldEmail = AppPreferences.getCurrentUser()!!.email,
                newEmail = formState.email,
                password = formState.password
            )
        ).collect {
            _changeEmailState.value = it
        }
    }

    private suspend fun validateEmail(): Boolean {
        val emailResult = validateEmailUseCase.execute(formState.email)
        formState = formState.copy(emailError = emailResult.errorMessage)
        return emailResult.successful
    }

    private suspend fun validateConfirmEmail(): Boolean {
        val confirmEmailResult = validateConfirmEmailUseCase.execute(
            ConfirmEmail(
                email = formState.email,
                repeatEmail = formState.confirmEmail
            )
        )
        formState = formState.copy(confirmEmailError = confirmEmailResult.errorMessage)
        return confirmEmailResult.successful
    }

    private suspend fun validatePassword(): Boolean {
        val passwordResult = validatePasswordUseCase.execute(formState.password)
        formState = formState.copy(passwordError = passwordResult.errorMessage)
        return passwordResult.successful
    }

    fun onDispose() {
        formState = ChangeEmailState()
        _changeEmailState.value = DataState.Init
    }
}

sealed class ChangeEmailEvent {
    data class EmailChanged(val email: String) : ChangeEmailEvent()
    data class ConfirmEmailChanged(val confirmEmail: String) : ChangeEmailEvent()
    data class PasswordChanged(val password: String) : ChangeEmailEvent()
    data class VisiblePasswordChanged(val isVisiblePassword: Boolean) : ChangeEmailEvent()

    data class Submit(val oldEmail: String) : ChangeEmailEvent()
    object Done : ChangeEmailEvent()
}

data class ChangeEmailState(
    val email: String = "",
    val emailError: UiText? = null,
    val confirmEmail: String = "",
    val confirmEmailError: UiText? = null,
    val password: String = "",
    val passwordError: UiText? = null,
    val isVisiblePassword: Boolean = false
)