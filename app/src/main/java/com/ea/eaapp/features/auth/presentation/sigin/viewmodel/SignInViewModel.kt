package com.ea.eaapp.features.auth.presentation.sigin.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ea.eaapp.core.app.Constants
import com.ea.eaapp.core.app.UiText
import com.ea.eaapp.features.auth.domain.model.Login
import com.ea.eaapp.features.auth.domain.model.User
import com.ea.eaapp.features.auth.domain.usercase.SignInUseCase
import com.ea.eaapp.features.auth.domain.usercase.ValidateEmailUseCase
import com.ea.eaapp.features.auth.domain.usercase.ValidatePasswordUseCase
import com.ea.eaapp.features.common.state_render.DataState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SignInViewModel @Inject constructor(
    private val validateEmailUseCase: ValidateEmailUseCase,
    private val validatePasswordUseCase: ValidatePasswordUseCase,
    private val signInUseCase: SignInUseCase,
) : ViewModel() {

    private val _signInState = mutableStateOf<DataState<User>>(DataState.Init)
    val signInState: State<DataState<User>> = _signInState

    var formState by mutableStateOf(SingInState())

    fun onEvent(event: SignInEvent) {
        viewModelScope.launch {
            when (event) {
                is SignInEvent.EmailChanged -> {
                    formState = formState.copy(email = event.email)
                    validateEmail()
                }
                is SignInEvent.PasswordChanged -> {
                    formState = formState.copy(password = event.password)
                    validatePassword()
                }
                is SignInEvent.RememberMeChange -> {
                    formState = formState.copy(rememberMe = event.isRememberMe)
                }
                is SignInEvent.VisiblePassword -> {
                    formState = formState.copy(isVisiblePassword = event.isVisiblePassword)
                }
                is SignInEvent.Submit -> {
                    if (validateEmail() && validatePassword()) {
                        login()
                    }
                }
                is SignInEvent.Done -> {
                    _signInState.value = DataState.Init
                    formState = SingInState()
                }
            }
        }
    }

    private suspend fun login() {
        signInUseCase.execute(
            Login(
                email = formState.email,
                password = formState.password,
            )
        ).collect {
            _signInState.value = it
        }
    }

    private suspend fun validateEmail(): Boolean {
        val emailResult = validateEmailUseCase.execute(formState.email)
        formState = formState.copy(emailError = emailResult.errorMessage)
        return emailResult.successful
    }

    private suspend fun validatePassword(): Boolean {
        val passwordResult = validatePasswordUseCase.execute(formState.password)
        formState = formState.copy(passwordError = passwordResult.errorMessage)
        return passwordResult.successful
    }

    fun onDispose() {
        formState = SingInState()
        _signInState.value = DataState.Init
    }
}

sealed class SignInEvent {
    data class EmailChanged(val email: String) : SignInEvent()
    data class PasswordChanged(val password: String) : SignInEvent()
    data class RememberMeChange(val isRememberMe: Boolean) : SignInEvent()
    data class VisiblePassword(val isVisiblePassword: Boolean) : SignInEvent()
    object Submit : SignInEvent()
    object Done : SignInEvent()
}

data class SingInState(
    val email: String = "",
    val emailError: UiText? = null,
    val password: String = "",
    val passwordError: UiText? = null,
    val rememberMe: Boolean = false,
    val isVisiblePassword: Boolean = false
)