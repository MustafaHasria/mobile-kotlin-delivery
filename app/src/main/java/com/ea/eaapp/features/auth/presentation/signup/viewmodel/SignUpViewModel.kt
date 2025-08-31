package com.ea.eaapp.features.auth.presentation.signup.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ea.eaapp.core.app.UiText
import com.ea.eaapp.features.auth.domain.model.Register
import com.ea.eaapp.features.auth.domain.usercase.*
import com.ea.eaapp.features.common.state_render.DataState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SignUpViewModel @Inject constructor(
    private val signUpUseCase: SignUpUseCase,
    private val validateEmailUseCase: ValidateEmailUseCase,
    private val validateNameUseCase: ValidateNameUseCase,
    private val validatePasswordUseCase: ValidatePasswordUseCase,
    private val validatePhoneNumberUseCase: ValidatePhoneNumberUseCase
) : ViewModel() {

    private val _signUpState = mutableStateOf<DataState<Unit>>(DataState.Init)
    val signUpState: State<DataState<Unit>> = _signUpState

    var formState by mutableStateOf(SingUpState())

    fun onEvent(event: SignUpEvent) {
        viewModelScope.launch {
            when (event) {
                is SignUpEvent.FirstNameChanged -> {
                    formState = formState.copy(firstName = event.firstName)
                    validateFirstName()
                }
                is SignUpEvent.LastNameChanged -> {
                    formState = formState.copy(lastName = event.lastName)
                    validateLastName()
                }
                is SignUpEvent.EmailChanged -> {
                    formState = formState.copy(email = event.email)
                    validateEmail()
                }
                is SignUpEvent.PhoneNumberChanged -> {
                    formState = formState.copy(phoneNumber = event.phoneNumber)
                    validatePhone()
                }
                is SignUpEvent.GenderChanged -> {
                    formState = formState.copy(gender = event.gender)
                }
                is SignUpEvent.PasswordChanged -> {
                    formState = formState.copy(password = event.password)
                    validatePassword()
                }
                is SignUpEvent.DateOfBrithChanged -> {
                    formState = formState.copy(dateOfBrith = event.dateOfBrith)
                }
                is SignUpEvent.VisiblePassword -> {
                    formState = formState.copy(isVisiblePassword = event.isVisiblePassword)
                }
                is SignUpEvent.Submit -> {
                    if (
                        validateFirstName() && validateLastName()
                        &&
                        validateEmail() && validatePhone()
                        &&
                        validatePassword()
                    ) {
                        register()
                    }
                }
                is SignUpEvent.Done -> {
                    formState = SingUpState()
                    _signUpState.value = DataState.Init
                }
            }
        }
    }

    private suspend fun register() {
        signUpUseCase.execute(
            Register(
                firstName = formState.firstName,
                lastName = formState.lastName,
                phoneNumber = formState.phoneNumber,
                gender = formState.gender,
                email = formState.email,
                password = formState.password,
                dateOfBirth = formState.dateOfBrith,
                profilePicture = null
            )
        ).collect {
            _signUpState.value = it
        }
    }

    private suspend fun validateFirstName(): Boolean {
        val firstNameResult = validateNameUseCase.execute(formState.firstName)
        formState = formState.copy(firstNameError = firstNameResult.errorMessage)
        return firstNameResult.successful
    }

    private suspend fun validateLastName(): Boolean {
        val lastNameResult = validateNameUseCase.execute(formState.lastName)
        formState = formState.copy(lastNameError = lastNameResult.errorMessage)
        return lastNameResult.successful
    }

    private suspend fun validateEmail(): Boolean {
        val emailResult = validateEmailUseCase.execute(formState.email)
        formState = formState.copy(emailError = emailResult.errorMessage)
        return emailResult.successful
    }

    private suspend fun validatePhone(): Boolean {
        val phoneResult = validatePhoneNumberUseCase.execute(formState.phoneNumber)
        formState = formState.copy(phoneNumberError = phoneResult.errorMessage)
        return phoneResult.successful
    }

    private suspend fun validatePassword(): Boolean {
        val passwordResult = validatePasswordUseCase.execute(formState.password)
        formState = formState.copy(passwordError = passwordResult.errorMessage)
        return passwordResult.successful
    }

    fun onDispose() {
        formState = SingUpState()
        _signUpState.value = DataState.Init
    }
}

sealed class SignUpEvent {
    data class FirstNameChanged(val firstName: String) : SignUpEvent()
    data class LastNameChanged(val lastName: String) : SignUpEvent()
    data class EmailChanged(val email: String) : SignUpEvent()
    data class PhoneNumberChanged(val phoneNumber: String) : SignUpEvent()
    data class GenderChanged(val gender: Int) : SignUpEvent()
    data class PasswordChanged(val password: String) : SignUpEvent()
    data class DateOfBrithChanged(val dateOfBrith: String) : SignUpEvent()
    data class VisiblePassword(val isVisiblePassword: Boolean) : SignUpEvent()

    object Submit : SignUpEvent()
    object Done : SignUpEvent()
}

data class SingUpState(
    val firstName: String = "",
    val firstNameError: UiText? = null,
    val lastName: String = "",
    val lastNameError: UiText? = null,
    val email: String = "",
    val emailError: UiText? = null,
    val phoneNumber: String = "",
    val phoneNumberError: UiText? = null,
    val gender: Int = 0,
    val password: String = "",
    val passwordError: UiText? = null,
    val dateOfBrith: String = "",
    val isVisiblePassword: Boolean = false
)
