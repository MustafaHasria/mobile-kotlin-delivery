package com.ea.eaapp.features.auth.presentation.forget_password.view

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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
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
import com.ea.eaapp.core.theme.colorSilver
import com.ea.eaapp.features.auth.presentation.component.TextWelcome
import com.ea.eaapp.features.auth.presentation.forget_password.viewmodel.ForgetPasswordEvent
import com.ea.eaapp.features.auth.presentation.forget_password.viewmodel.ForgetPasswordViewModel
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@Composable
fun ForgetPasswordScreen(
    navController: NavController,
    viewModel: ForgetPasswordViewModel = hiltViewModel(),
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
    scaffoldState: ScaffoldState,
    coroutineScope: CoroutineScope
) {
    val context = LocalContext.current
    val forgetPasswordState = viewModel.forgetPasswordState.value
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))
    ComposableLifecycle { source, event ->
        when (event) {
            Lifecycle.Event.ON_CREATE -> {
                Log.d("TAG", "ForgetPasswordScreen: onCreate")
            }
            Lifecycle.Event.ON_START -> {
                Log.d("TAG", "ForgetPasswordScreen: ON_START")
            }
            Lifecycle.Event.ON_RESUME -> {
                Log.d("TAG", "ForgetPasswordScreen: ON_RESUME")
            }
            Lifecycle.Event.ON_PAUSE -> {
                Log.d("TAG", "ForgetPasswordScreen: ON_PAUSE")
            }
            Lifecycle.Event.ON_STOP -> {
                viewModel.onDispose()
                Log.d("TAG", "ForgetPasswordScreen: ON_STOP")
            }
            Lifecycle.Event.ON_DESTROY -> {
                Log.d("TAG", "ForgetPasswordScreen: ON_DESTROY")
            }
        }
    }
    LaunchedEffect(forgetPasswordState) {
        when (forgetPasswordState) {
            is DataState.Loading -> {
                hideKeyboard(context)
            }
            is DataState.Success -> {
                AppPreferences.storeCurrentEmail(viewModel.formState.email)
                navController.navigate(AppScreen.VerifyScreen.route + "/${1}")
                viewModel.onEvent(ForgetPasswordEvent.Done)
            }
            is DataState.Failure -> {
                val message =
                    forgetPasswordState.message ?: forgetPasswordState.uiText!!.asString(context)
                coroutineScope.launch {
                    scaffoldState.snackbarHostState.showSnackbar(message)
                }
            }
        }
    }
    Content(
        navController = navController,
        mainViewModel = mainViewModel,
        viewModel = viewModel,
        scaffoldState = scaffoldState,
        coroutineScope = coroutineScope
    )
}

@Composable
private fun Content(
    navController: NavController,
    mainViewModel: MainViewModel,
    viewModel: ForgetPasswordViewModel,
    scaffoldState: ScaffoldState,
    coroutineScope: CoroutineScope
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
                TextWelcome(text = stringResource(id = R.string.strForgetPassword1))
                Text(
                    text = stringResource(id = R.string.strResetYourPassword),
                    style = MaterialTheme.typography.subtitle2,
                    color = colorSilver,
                    overflow = TextOverflow.Ellipsis,
                    textAlign = TextAlign.Start,
                    modifier = Modifier
                        .padding(horizontal = AppMargin.dim16)
                        .fillMaxWidth()
                )
                //endregion

                //region Email

                Spacer(modifier = Modifier.padding(AppMargin.dim16))
                CustomTextFieldWithTitle(
                    placeholder = stringResource(id = R.string.strEmail),
                    onValueChange = {
                        viewModel.onEvent(ForgetPasswordEvent.EmailChanged(it))
                    },
                    text = viewModel.formState.email,
                    padding = AppMargin.dim16,
                    isEmail = true,
                    isDone = false,
                    singleLine = true,
                    isError = viewModel.formState.emailError != null,
                    errorMessage = viewModel.formState.emailError
                )

                //endregion

                //region Submit

                Spacer(modifier = Modifier.padding(AppMargin.dim16))
                Box(modifier = Modifier.fillMaxWidth()) {
                    if (viewModel.forgetPasswordState.value is DataState.Loading) {
                        CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                    } else {
                        CustomRectangleButton(
                            {
                                viewModel.onEvent(ForgetPasswordEvent.Submit)
                            },
                            stringResource(id = R.string.strContinue), AppMargin.dim20
                        )
                    }
                }

                //endregion
            }
        }
    }
}
