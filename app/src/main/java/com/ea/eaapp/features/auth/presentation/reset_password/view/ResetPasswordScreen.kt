package com.ea.eaapp.features.auth.presentation.reset_password.view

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
import androidx.compose.ui.text.style.TextOverflow
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.app.AppPreferences
import com.ea.eaapp.core.component.ComposableLifecycle
import com.ea.eaapp.core.component.appbar.CustomAuthAppBar
import com.ea.eaapp.core.component.button.rectangle.CustomRectangleButton
import com.ea.eaapp.core.component.textfield.CustomTextFieldWithTitle
import com.ea.eaapp.core.functions.hideKeyboard
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize
import com.ea.eaapp.core.theme.colorSilver
import com.ea.eaapp.features.auth.presentation.component.TextWelcome
import com.ea.eaapp.features.auth.presentation.reset_password.viewmodel.ResetPasswordEvent
import com.ea.eaapp.features.auth.presentation.reset_password.viewmodel.ResetPasswordViewModel
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@Composable
fun ResetPasswordScreen(
    navController: NavController,
    viewModel: ResetPasswordViewModel = hiltViewModel(),
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
    scaffoldState: ScaffoldState,
    coroutineScope: CoroutineScope
) {
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))
    val context = LocalContext.current
    val resetPasswordState = viewModel.resetPasswordState.value
    ComposableLifecycle { source, event ->
        when (event) {
            Lifecycle.Event.ON_CREATE -> {
                Log.d("TAG", "SignUpScreen: onCreate")
            }
            Lifecycle.Event.ON_START -> {
                Log.d("TAG", "SignUpScreen: ON_START")
            }
            Lifecycle.Event.ON_RESUME -> {
                Log.d("TAG", "SignUpScreen: ON_RESUME")
            }
            Lifecycle.Event.ON_PAUSE -> {
                Log.d("TAG", "SignUpScreen: ON_PAUSE")
            }
            Lifecycle.Event.ON_STOP -> {
                viewModel.onDispose()
                Log.d("TAG", "SignUpScreen: ON_STOP")
            }
            Lifecycle.Event.ON_DESTROY -> {
                Log.d("TAG", "SignUpScreen: ON_DESTROY")
            }
        }
    }
    LaunchedEffect(resetPasswordState) {
        when (resetPasswordState) {
            is DataState.Loading -> {
                hideKeyboard(context)
            }
            is DataState.Success -> {
                navController.navigate(AppScreen.SignInScreen.route) {
                    popUpTo(AppScreen.ResetPasswordScreen.route) {
                        inclusive = true
                    }
                }
                viewModel.onEvent(ResetPasswordEvent.Done)
            }
            is DataState.Failure -> {
                val message =
                    resetPasswordState.message ?: resetPasswordState.uiText!!.asString(context)
                coroutineScope.launch {
                    scaffoldState.snackbarHostState.showSnackbar(message)
                }
            }
        }
    }
    Content(
        navController = navController,
        mainViewModel = mainViewModel,
        viewModel = viewModel
    )
}

@Composable
private fun Content(
    navController: NavController,
    mainViewModel: MainViewModel,
    viewModel: ResetPasswordViewModel
) {
    Surface(
        color = MaterialTheme.colors.background,
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize(),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start
        ) {
            CustomAuthAppBar(
                backOnClick = { navController.popBackStack() },
                skipOnClick = { },
                isSkip = false
            )
            Column(
                Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
            ) {
                //region Title

                Spacer(modifier = Modifier.padding(AppMargin.dim8))
                TextWelcome(text = stringResource(id = R.string.strResetYourPassword))
                Row {
                    Text(
                        text = stringResource(id = R.string.strHi),
                        style = MaterialTheme.typography.subtitle2,
                        overflow = TextOverflow.Ellipsis,
                        color = colorSilver,
                        modifier = Modifier.padding(
                            start = AppMargin.dim16,
                            end = AppMargin.dim2
                        )
                    )

                    Text(
                        text = "Mohammad !",//this change from api
                        style = MaterialTheme.typography.subtitle2,
                        overflow = TextOverflow.Ellipsis,
                        color = colorSilver,
                        modifier = Modifier
                            .padding(end = AppMargin.dim2)
                    )
                    Text(
                        text = stringResource(id = R.string.strAddNewPassword),
                        style = MaterialTheme.typography.subtitle2,
                        overflow = TextOverflow.Ellipsis,
                        color = colorSilver,
                        modifier = Modifier
                            .padding(end = AppMargin.dim16)
                    )
                }

                //endregion

                //region Password

                Spacer(modifier = Modifier.padding(AppMargin.dim16))
                CustomTextFieldWithTitle(
                    placeholder = stringResource(id = R.string.strPassword),
                    onValueChange = {
                        viewModel.onEvent(ResetPasswordEvent.PasswordChanged(it))
                    },
                    text = viewModel.formState.password,
                    trailingIcon = {
                        IconButton(
                            onClick =
                            {
                                viewModel.onEvent(ResetPasswordEvent.VisiblePasswordChanged(!(viewModel.formState.isVisiblePassword)))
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
                    isDone = false,
                    singleLine = true,
                    isError = viewModel.formState.passwordError != null,
                    errorMessage = viewModel.formState.passwordError,
                )

                //endregion

                //region Confirm Password

                CustomTextFieldWithTitle(
                    placeholder = stringResource(id = R.string.strConfirmPassword),
                    onValueChange = {
                        viewModel.onEvent(ResetPasswordEvent.ConfirmPasswordChanged(it))
                    },
                    text = viewModel.formState.confirmPassword,
                    trailingIcon = {
                        IconButton(
                            onClick =
                            {
                                viewModel.onEvent(ResetPasswordEvent.VisibleConfirmPasswordChanged(!(viewModel.formState.isVisibleConfirmPassword)))
                            }
                        ) {
                            Icon(
                                painter = if (viewModel.formState.isVisibleConfirmPassword) painterResource(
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
                    isVisible = viewModel.formState.isVisibleConfirmPassword,
                    padding = AppMargin.dim16,
                    isPassword = true,
                    isDone = true,
                    singleLine = true,
                    isError = viewModel.formState.confirmPasswordError != null,
                    errorMessage = viewModel.formState.confirmPasswordError,
                )

                //endregion

                //region Confirm

                Spacer(modifier = Modifier.padding(AppMargin.dim8))
                Box(modifier = Modifier.fillMaxWidth()) {
                    if (viewModel.resetPasswordState.value is DataState.Loading) {
                        CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                    } else {
                        CustomRectangleButton(
                            {
                                viewModel.onEvent(ResetPasswordEvent.Submit(email = AppPreferences.getCurrentEmail()!!))
                            },
                            stringResource(id = R.string.strConfirm), AppMargin.dim20
                        )
                    }
                }

                //endregion
            }

        }
    }
}
