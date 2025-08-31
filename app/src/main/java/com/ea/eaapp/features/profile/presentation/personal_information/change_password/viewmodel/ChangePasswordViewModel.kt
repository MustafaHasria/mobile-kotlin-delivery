package com.ea.eaapp.features.profile.presentation.personal_information.change_password.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ea.eaapp.core.app.UiText
import com.ea.eaapp.features.auth.domain.model.ConfirmPassword
import com.ea.eaapp.features.auth.domain.usercase.ValidateConfirmPasswordUseCase
import com.ea.eaapp.features.auth.domain.usercase.ValidatePasswordUseCase
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.profile.domain.model.UpdatePassword
import com.ea.eaapp.features.profile.domain.usecase.UpdatePasswordUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChangePasswordViewModel @Inject constructor(
    private val validatePasswordUseCase: ValidatePasswordUseCase,
    private val validateConfirmPasswordUseCase: ValidateConfirmPasswordUseCase,
    private val updatePasswordUseCase: UpdatePasswordUseCase
) : ViewModel() {

    private val _changePasswordState = mutableStateOf<DataState<Unit>>(DataState.Init)
    val changePasswordState: State<DataState<Unit>> = _changePasswordState

    var formState by mutableStateOf(ChangePasswordState())

    fun onEvent(event: ChangePasswordEvent) {
        viewModelScope.launch {
            when (event) {
                is ChangePasswordEvent.OldPasswordChanged -> {
                    formState = formState.copy(oldPassword = event.oldPassword)
                    validateOldPassword()
                }
                is ChangePasswordEvent.NewPasswordChanged -> {
                    formState = formState.copy(newPassword = event.newPassword)
                    validateNewPassword()
                }
                is ChangePasswordEvent.ConfirmNewPasswordChanged -> {
                    formState = formState.copy(confirmNewPassword = event.confirmNewPassword)
                    validateConfirmNewPassword()
                }
                is ChangePasswordEvent.VisibleOldPassword -> {
                    formState = formState.copy(isVisibleOldPassword = event.isVisibleOldPassword)
                }
                is ChangePasswordEvent.VisibleNewPassword -> {
                    formState = formState.copy(isVisibleNewPassword = event.isVisibleNewPassword)
                }
                is ChangePasswordEvent.VisibleConfirmNewPassword -> {
                    formState =
                        formState.copy(isVisibleConfirmNewPassword = event.isVisibleConfirmNewPassword)
                }
                is ChangePasswordEvent.Submit -> {
                    if (validateOldPassword() && validateNewPassword() && validateConfirmNewPassword()) {
                        submit()
                    }
                }
                is ChangePasswordEvent.Done -> {
                    formState = ChangePasswordState()
                    _changePasswordState.value = DataState.Init
                }
            }
        }
    }

    private suspend fun submit() {
        updatePasswordUseCase.execute(
            UpdatePassword(
                oldPassword = formState.oldPassword,
                newPassword = formState.newPassword
            )
        ).collect {
            _changePasswordState.value = it
        }
    }

    private suspend fun validateOldPassword(): Boolean {
        val oldPasswordResult = validatePasswordUseCase.execute(formState.oldPassword)
        formState = formState.copy(oldPasswordError = oldPasswordResult.errorMessage)
        return oldPasswordResult.successful
    }

    private suspend fun validateNewPassword(): Boolean {
        val newPasswordResult = validatePasswordUseCase.execute(formState.newPassword)
        formState = formState.copy(newPasswordError = newPasswordResult.errorMessage)
        return newPasswordResult.successful
    }

    private suspend fun validateConfirmNewPassword(): Boolean {
        val confirmNewPasswordResult = validateConfirmPasswordUseCase.execute(
            ConfirmPassword(
                password = formState.newPassword,
                repeatPassword = formState.confirmNewPassword
            )
        )
        formState = formState.copy(confirmNewPasswordError = confirmNewPasswordResult.errorMessage)
        return confirmNewPasswordResult.successful
    }

    fun onDispose() {
        formState = ChangePasswordState()
        _changePasswordState.value = DataState.Init
    }
}

sealed class ChangePasswordEvent {
    data class OldPasswordChanged(val oldPassword: String) : ChangePasswordEvent()
    data class NewPasswordChanged(val newPassword: String) : ChangePasswordEvent()
    data class ConfirmNewPasswordChanged(val confirmNewPassword: String) : ChangePasswordEvent()
    data class VisibleOldPassword(val isVisibleOldPassword: Boolean) : ChangePasswordEvent()
    data class VisibleNewPassword(val isVisibleNewPassword: Boolean) : ChangePasswordEvent()
    data class VisibleConfirmNewPassword(val isVisibleConfirmNewPassword: Boolean) :
        ChangePasswordEvent()

    object Submit : ChangePasswordEvent()
    object Done : ChangePasswordEvent()
}

data class ChangePasswordState(
    val oldPassword: String = "",
    val oldPasswordError: UiText? = null,
    val newPassword: String = "",
    val newPasswordError: UiText? = null,
    val confirmNewPassword: String = "",
    val confirmNewPasswordError: UiText? = null,
    val isVisibleOldPassword: Boolean = false,
    val isVisibleNewPassword: Boolean = false,
    val isVisibleConfirmNewPassword: Boolean = false,
)