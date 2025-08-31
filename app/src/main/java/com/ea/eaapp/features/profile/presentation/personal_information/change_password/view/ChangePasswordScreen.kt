package com.ea.eaapp.features.profile.presentation.personal_information.change_password.view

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
import com.ea.eaapp.core.app.UiText
import com.ea.eaapp.core.component.appbar.CustomAppBarSecondFigure
import com.ea.eaapp.core.component.button.rectangle.CustomRectangleButton
import com.ea.eaapp.core.component.textfield.CustomTextFieldWithTitle
import com.ea.eaapp.core.functions.hideKeyboard
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize
import com.ea.eaapp.core.theme.colorSilver
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.profile.presentation.personal_information.change_password.viewmodel.ChangePasswordEvent
import com.ea.eaapp.features.profile.presentation.personal_information.change_password.viewmodel.ChangePasswordViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@Composable
fun ChangePasswordScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    viewModel: ChangePasswordViewModel = hiltViewModel(),
    paddingValues: PaddingValues,
    coroutineScope: CoroutineScope,
    scaffoldState: ScaffoldState
) {
    val context = LocalContext.current
    val changePasswordState = viewModel.changePasswordState.value
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))
    LaunchedEffect(changePasswordState) {
        when (changePasswordState) {
            is DataState.Loading -> {
                hideKeyboard(context)
            }
            is DataState.Success -> {
                AppPreferences.storeCurrentPassword(viewModel.formState.newPassword)
                coroutineScope.launch {
                    scaffoldState.snackbarHostState.showSnackbar(
                        message = UiText.StringResource(resId = R.string.strPasswordChangedSuccessfully)
                            .asString(context)
                    )
                }
                viewModel.onEvent(ChangePasswordEvent.Done)
            }
            is DataState.Failure -> {
                val message =
                    changePasswordState.message ?: changePasswordState.uiText!!.asString(context)
                coroutineScope.launch {
                    scaffoldState.snackbarHostState.showSnackbar(message)
                }
                viewModel.onEvent(ChangePasswordEvent.Done)
            }
        }
    }
    Content(navController, viewModel, mainViewModel, paddingValues)
}

@Composable
private fun Content(
    navController: NavController,
    viewModel: ChangePasswordViewModel,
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
                title = stringResource(id = R.string.strChangePassword),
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

                //region Old Password

                CustomTextFieldWithTitle(
                    placeholder = stringResource(id = R.string.strOldPassword),
                    onValueChange = {
                        viewModel.onEvent(ChangePasswordEvent.OldPasswordChanged(it))
                    },
                    text = viewModel.formState.oldPassword,
                    trailingIcon = {
                        IconButton(
                            onClick =
                            {
                                viewModel.onEvent(ChangePasswordEvent.VisibleOldPassword(!(viewModel.formState.isVisibleOldPassword)))
                            }
                        ) {
                            Icon(
                                painter = if (viewModel.formState.isVisibleOldPassword) painterResource(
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
                    isVisible = viewModel.formState.isVisibleOldPassword,
                    padding = AppMargin.dim16,
                    isPassword = true,
                    isDone = false,
                    singleLine = true,
                    isError = viewModel.formState.oldPasswordError != null,
                    errorMessage = viewModel.formState.oldPasswordError
                )

                //endregion

                //region New Password

                CustomTextFieldWithTitle(
                    placeholder = stringResource(id = R.string.strNewPassword),
                    onValueChange = {
                        viewModel.onEvent(ChangePasswordEvent.NewPasswordChanged(it))
                    },
                    text = viewModel.formState.newPassword,
                    trailingIcon = {
                        IconButton(
                            onClick =
                            {
                                viewModel.onEvent(ChangePasswordEvent.VisibleNewPassword(!(viewModel.formState.isVisibleNewPassword)))
                            }
                        ) {
                            Icon(
                                painter = if (viewModel.formState.isVisibleNewPassword) painterResource(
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
                    isVisible = viewModel.formState.isVisibleNewPassword,
                    padding = AppMargin.dim16,
                    isPassword = true,
                    isDone = false,
                    singleLine = true,
                    isError = viewModel.formState.newPasswordError != null,
                    errorMessage = viewModel.formState.newPasswordError
                )

                //endregion

                //region Confirm New Password

                CustomTextFieldWithTitle(
                    placeholder = stringResource(id = R.string.strConfirmPassword),
                    onValueChange = {
                        viewModel.onEvent(ChangePasswordEvent.ConfirmNewPasswordChanged(it))
                    },
                    text = viewModel.formState.confirmNewPassword,
                    trailingIcon = {
                        IconButton(
                            onClick =
                            {
                                viewModel.onEvent(ChangePasswordEvent.VisibleConfirmNewPassword(!(viewModel.formState.isVisibleConfirmNewPassword)))
                            }
                        ) {
                            Icon(
                                painter = if (viewModel.formState.isVisibleConfirmNewPassword) painterResource(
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
                    isVisible = viewModel.formState.isVisibleConfirmNewPassword,
                    padding = AppMargin.dim16,
                    isPassword = true,
                    isDone = true,
                    singleLine = true,
                    isError = viewModel.formState.confirmNewPasswordError != null,
                    errorMessage = viewModel.formState.confirmNewPasswordError
                )

                //endregion

                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                Box(modifier = Modifier.fillMaxWidth()) {
                    if (viewModel.changePasswordState.value is DataState.Loading) {
                        CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                    } else {
                        CustomRectangleButton(
                            {
                                viewModel.onEvent(ChangePasswordEvent.Submit)
                            },
                            stringResource(id = R.string.strContinue), AppMargin.dim20
                        )
                    }
                }

            }
        }
    }
}
