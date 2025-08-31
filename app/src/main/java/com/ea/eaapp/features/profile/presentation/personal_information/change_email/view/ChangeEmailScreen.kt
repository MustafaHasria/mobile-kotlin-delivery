package com.ea.eaapp.features.profile.presentation.personal_information.change_email.view

import android.util.Log
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.app.AppPreferences
import com.ea.eaapp.core.component.appbar.CustomAppBarSecondFigure
import com.ea.eaapp.core.component.button.rectangle.CustomRectangleButton
import com.ea.eaapp.core.component.textfield.CustomTextFieldWithTitle
import com.ea.eaapp.core.functions.hideKeyboard
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize
import com.ea.eaapp.core.theme.colorSilver
import com.ea.eaapp.features.auth.domain.model.User
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.profile.presentation.personal_information.change_email.viewmodel.ChangeEmailEvent
import com.ea.eaapp.features.profile.presentation.personal_information.change_email.viewmodel.ChangeEmailViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@Composable
fun ChangeEmailScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    viewModel: ChangeEmailViewModel = hiltViewModel(),
    paddingValues: PaddingValues,
    coroutineScope: CoroutineScope,
    scaffoldState: ScaffoldState
) {
    val context = LocalContext.current
    val changeEmailState = viewModel.changeEmailState.value
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))
    LaunchedEffect(changeEmailState) {
        when (changeEmailState) {
            is DataState.Loading -> {
                hideKeyboard(context)
            }
            is DataState.Success -> {
                AppPreferences.storeCurrentEmail(viewModel.formState.email)
                navController.navigate(AppScreen.VerifyScreen.route + "/${2}")
//                saveUser(viewModel)
                viewModel.onEvent(ChangeEmailEvent.Done)
            }
            is DataState.Failure -> {
                val message =
                    changeEmailState.message ?: changeEmailState.uiText!!.asString(context)
                coroutineScope.launch {
                    scaffoldState.snackbarHostState.showSnackbar(message)
                }
            }
        }
    }
    Content(navController, viewModel, mainViewModel, paddingValues)
}

@Composable
private fun Content(
    navController: NavController,
    viewModel: ChangeEmailViewModel,
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues
) {
    Surface(
        color = MaterialTheme.colors.background,
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize(),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            CustomAppBarSecondFigure(
                title = stringResource(id = R.string.strChangeEmail),
                leadingOnClick = {
                    navController.popBackStack()
                },
                trailingOnClick = {
                    navController.navigate(AppScreen.NotificationsScreen.route)
                },
                withNotification = false
            )
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                //region Email

                CustomTextFieldWithTitle(
                    placeholder = stringResource(id = R.string.strNewEmail),
                    onValueChange = {
                        viewModel.onEvent(ChangeEmailEvent.EmailChanged(it))
                    },
                    text = viewModel.formState.email,
                    padding = AppMargin.dim16,
                    isEmail = true,
                    isDone = false,
                    singleLine = true,
                    isError = viewModel.formState.emailError != null,
                    errorMessage = viewModel.formState.emailError,
                )

                //endregion

                //region Confirm Email

                CustomTextFieldWithTitle(
                    placeholder = stringResource(id = R.string.strConfirmNewEmail),
                    onValueChange = {
                        viewModel.onEvent(ChangeEmailEvent.ConfirmEmailChanged(it))
                    },
                    text = viewModel.formState.confirmEmail,
                    padding = AppMargin.dim16,
                    isEmail = true,
                    isDone = false,
                    singleLine = true,
                    isError = viewModel.formState.confirmEmailError != null,
                    errorMessage = viewModel.formState.confirmEmailError,
                )

                //endregion

                //region Password

                CustomTextFieldWithTitle(
                    placeholder = stringResource(id = R.string.strPassword),
                    onValueChange = {
                        viewModel.onEvent(ChangeEmailEvent.PasswordChanged(it))
                    },
                    text = viewModel.formState.password,
                    trailingIcon = {
                        IconButton(
                            onClick =
                            {
                                viewModel.onEvent(ChangeEmailEvent.VisiblePasswordChanged(!(viewModel.formState.isVisiblePassword)))
                            }
                        ) {
                            Icon(
                                painter = if (viewModel.formState.isVisiblePassword) painterResource(
                                    id = R.drawable.ic_visible
                                ) else painterResource(
                                    id = R.drawable.ic_invisible
                                ),
                                contentDescription = "Visible",
                                tint = colorSilver,
                                modifier = Modifier.size(AppSize.size20)
                            )
                        }
                    },
                    isVisible = viewModel.formState.isVisiblePassword,
                    padding = AppMargin.dim16,
                    isPassword = true,
                    isDone = true,
                    singleLine = true,
                    isError = viewModel.formState.passwordError != null,
                    errorMessage = viewModel.formState.passwordError,
                )

                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                Box(modifier = Modifier.fillMaxWidth()) {
                    if (viewModel.changeEmailState.value is DataState.Loading) {
                        CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                    } else {
                        CustomRectangleButton(
                            {
                                val oldEmail = AppPreferences.getCurrentUser()!!.email
                                viewModel.onEvent(ChangeEmailEvent.Submit(oldEmail))
                            },
                            stringResource(id = R.string.strContinue), AppMargin.dim20
                        )
                    }
                }
            }

        }
    }
}

private fun saveUser(viewModel: ChangeEmailViewModel) {
    val user = AppPreferences.getCurrentUser()
    val newUser = User(
        id = user!!.id,
        token = user.token,
        firstName = user.firstName,
        lastName = user.lastName,
        email = viewModel.formState.email,
        phoneNumber = user.phoneNumber,
        profilePictureUrl = user.profilePictureUrl,
    )
    AppPreferences.storeCurrentUser(
        newUser,
        AppPreferences.getCurrentPassword()!!,
        AppPreferences.isRememberMe()!!
    )

    Log.d("TAG", "saveUser: ${AppPreferences.getCurrentUser()} ")
}
