package com.ea.eaapp.features.auth.presentation.verify.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ea.eaapp.core.app.UiText
import com.ea.eaapp.features.auth.domain.model.ConfirmByEmail
import com.ea.eaapp.features.auth.domain.model.User
import com.ea.eaapp.features.auth.domain.usercase.ConfirmByEmailUseCase
import com.ea.eaapp.features.auth.domain.usercase.ConfirmPasswordCodeUseCase
import com.ea.eaapp.features.common.state_render.DataState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class VerifyViewModel @Inject constructor(
    private val confirmByEmailUseCase: ConfirmByEmailUseCase,
    private val confirmPasswordCodeUseCase: ConfirmPasswordCodeUseCase
) : ViewModel() {
    private val _verifyState0 = mutableStateOf<DataState<User>>(DataState.Init)
    val verifyState0: State<DataState<User>> = _verifyState0

    private val _verifyState1 = mutableStateOf<DataState<Unit>>(DataState.Init)
    val verifyState1: State<DataState<Unit>> = _verifyState1


    var formState by mutableStateOf(VerifyState())

    fun onEvent(event: VerifyEvent) {
        viewModelScope.launch {
            when (event) {
                is VerifyEvent.Code1Changed -> {
                    formState = formState.copy(code1 = event.code1)
                }
                is VerifyEvent.Code2Changed -> {
                    formState = formState.copy(code2 = event.code2)
                }
                is VerifyEvent.Code3Changed -> {
                    formState = formState.copy(code3 = event.code3)
                }
                is VerifyEvent.Code4Changed -> {
                    formState = formState.copy(code4 = event.code4)
                }
                is VerifyEvent.Submit -> {
                    if (formState.code1.isEmpty()) {
                        formState = formState.copy(codeError1 = true)
                    }
                    if (formState.code2.isEmpty()) {
                        formState = formState.copy(codeError2 = true)
                    }
                    if (formState.code3.isEmpty()) {
                        formState = formState.copy(codeError3 = true)
                    }
                    if (formState.code4.isEmpty()) {
                        formState = formState.copy(codeError4 = true)
                    }
                    val code = formState.code1 + formState.code2 + formState.code3 + formState.code4
                    if (code.length == 4) {
                        submit(event.email, code, event.source)
                    }
                }
                is VerifyEvent.Done -> {
                    formState = VerifyState()
                    _verifyState0.value = DataState.Init
                    _verifyState1.value = DataState.Init
                }
            }
        }
    }

    /*
     * if source is 0 -> Register
     * if source is 1 -> ForgetPassword
     * if source is 2 -> Change Email
     */
    private suspend fun submit(email: String, code: String, source: Int) {
        when (source) {
            0 -> {
                confirmByEmailUseCase.execute(
                    ConfirmByEmail(
                        email = email,
                        verifyCode = code,
                        isEmailUpdated = false
                    )
                ).collect {
                    _verifyState0.value = it
                }
            }
            1 -> {
                confirmPasswordCodeUseCase.execute(
                    ConfirmByEmail(
                        email = email,
                        verifyCode = code,
                        isEmailUpdated = false
                    )
                ).collect {
                    _verifyState1.value = it
                }
            }
            else -> {
                confirmByEmailUseCase.execute(
                    ConfirmByEmail(
                        email = email,
                        verifyCode = code,
                        isEmailUpdated = true
                    )
                ).collect {
                    _verifyState0.value = it
                }
            }
        }
    }

    fun onDispose() {
        formState = VerifyState()
        _verifyState0.value = DataState.Init
        _verifyState1.value = DataState.Init
    }
}

sealed class VerifyEvent {
    data class Code1Changed(val code1: String) : VerifyEvent()
    data class Code2Changed(val code2: String) : VerifyEvent()
    data class Code3Changed(val code3: String) : VerifyEvent()
    data class Code4Changed(val code4: String) : VerifyEvent()
    data class Submit(val email: String, val source: Int) : VerifyEvent()
    object Done : VerifyEvent()
}

data class VerifyState(
    val code1: String = "",
    val codeError1: Boolean = false,
    val code2: String = "",
    val codeError2: Boolean = false,
    val code3: String = "",
    val codeError3: Boolean = false,
    val code4: String = "",
    val codeError4: Boolean = false,
    val codeError: UiText? = null,
)