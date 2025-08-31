package com.ea.eaapp.features.util.filter_bottom_sheet.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.ea.eaapp.features.restaurant.domain.model.Category
import com.ea.eaapp.features.restaurant.domain.usecase.GetFilterUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class FilterViewModel @Inject constructor(
    getFilterUseCase: GetFilterUseCase
) : ViewModel() {

    var categories = mutableStateOf(
        listOf(
            Category(1, "All", false),
            Category(1, "Brunch", false),
            Category(1, "Dinner", false),
            Category(1, "Pizza", false),
            Category(1, "Chinese", false),
            Category(1, "Breakfast", false),
        )
    )
    var popular = mutableStateOf(
        listOf(
            Category(1, "Any", false),
            Category(1, "Quick Delivery", false),
            Category(1, "Free Delivery", false),
            Category(1, "Top Rated", false),
            Category(1, "No minimum order", false),
            Category(1, "Newest Places", false),
            Category(1, "offers", false)
        )
    )
    var sortBy = mutableStateOf(
        listOf(
            Category(1, "A to Z", false),
            Category(1, "Fasted Delivery", false),
            Category(1, "Rating", false),
            Category(1, "Price", false),
            Category(1, "Min Delivery", false),
            Category(1, "Fast Delivery", false)
        )

    )

//    private val _filterState = mutableStateOf<Filter>(DataState.Init)
//    val filterState: State<DataState<User>> = _filterState
//
//    var formState by mutableStateOf(SingInState())
//
//    fun onEvent(event: SignInEvent) {
//        viewModelScope.launch {
//            when (event) {
//                is SignInEvent.EmailChanged -> {
//                    formState = formState.copy(email = event.email)
//                    validateEmail()
//                }
//                is SignInEvent.PasswordChanged -> {
//                    formState = formState.copy(password = event.password)
//                    validatePassword()
//                }
//                is SignInEvent.RememberMeChange -> {
//                    formState = formState.copy(rememberMe = event.isRememberMe)
//                }
//                is SignInEvent.VisiblePassword -> {
//                    formState = formState.copy(isVisiblePassword = event.isVisiblePassword)
//                }
//                is SignInEvent.Submit -> {
//                    if (validateEmail() && validatePassword()) {
//                        login()
//                    }
//                }
//                is SignInEvent.Done -> {
//                    _signInState.value = DataState.Init
//                    formState = SingInState()
//                }
//            }
//        }
//    }
//
//    private suspend fun login() {
//        signInUseCase.execute(
//            Login(
//                email = formState.email,
//                password = formState.password,
//                role = Constants.USER_ROLE_CUSTOMER
//            )
//        ).collect {
//            _signInState.value = it
//        }
//    }
//
//    private suspend fun validateEmail(): Boolean {
//        val emailResult = validateEmailUseCase.execute(formState.email)
//        formState = formState.copy(emailError = emailResult.errorMessage)
//        return emailResult.successful
//    }
//
//    private suspend fun validatePassword(): Boolean {
//        val passwordResult = validatePasswordUseCase.execute(formState.password)
//        formState = formState.copy(passwordError = passwordResult.errorMessage)
//        return passwordResult.successful
//    }
//
//    fun onDispose() {
//        formState = SingInState()
//        _signInState.value = DataState.Init
//    }
}

sealed class FilterEvent {
//    data class EmailChanged(val email: String) : SignInEvent()
//    data class PasswordChanged(val password: String) : SignInEvent()
//    data class RememberMeChange(val isRememberMe: Boolean) : SignInEvent()
//    data class VisiblePassword(val isVisiblePassword: Boolean) : SignInEvent()
//    object Submit : SignInEvent()
//    object Done : SignInEvent()
}

data class FilterState(
    val email: String = "",
//    val emailError: UiText? = null,
//    val password: String = "",
//    val passwordError: UiText? = null,
//    val rememberMe: Boolean = false,
//    val isVisiblePassword: Boolean = false
)