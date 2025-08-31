package com.ea.eaapp.features.auth.presentation.sigin.view

import android.app.Activity
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.app.AppPreferences
import com.ea.eaapp.core.component.ComposableLifecycle
import com.ea.eaapp.core.component.appbar.CustomAuthAppBar
import com.ea.eaapp.core.component.button.circle.CustomFloatActionButton
import com.ea.eaapp.core.component.button.rectangle.CustomRectangleButton
import com.ea.eaapp.core.component.textfield.CustomTextFieldWithTitle
import com.ea.eaapp.core.functions.hideKeyboard
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.*
import com.ea.eaapp.features.auth.presentation.component.TextWelcome
import com.ea.eaapp.features.auth.presentation.sigin.viewmodel.SignInEvent
import com.ea.eaapp.features.auth.presentation.sigin.viewmodel.SignInViewModel
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@Composable
fun SignInScreen(
    navController: NavController,
    viewModel: SignInViewModel = hiltViewModel(),
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
    scaffoldState: ScaffoldState,
    coroutineScope: CoroutineScope
) {
    val context = LocalContext.current
    val signInState = viewModel.signInState.value
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))
    ComposableLifecycle { source, event ->
        when (event) {
            Lifecycle.Event.ON_CREATE -> {
                Log.d("TAG", "SignInScreen: onCreate")
            }
            Lifecycle.Event.ON_START -> {
                Log.d("TAG", "SignInScreen: ON_START")
            }
            Lifecycle.Event.ON_RESUME -> {
                Log.d("TAG", "SignInScreen: ON_RESUME")
            }
            Lifecycle.Event.ON_PAUSE -> {
                Log.d("TAG", "SignInScreen: ON_PAUSE")
            }
            Lifecycle.Event.ON_STOP -> {
                viewModel.onDispose()
                Log.d("TAG", "SignInScreen: ON_STOP")
            }
            Lifecycle.Event.ON_DESTROY -> {
                Log.d("TAG", "SignInScreen: ON_DESTROY")
            }
        }
    }
    LaunchedEffect(signInState) {
        when (signInState) {
            is DataState.Loading -> {
                hideKeyboard(context)
            }
            is DataState.Success -> {
                AppPreferences.storeCurrentUser(
                    signInState.data,
                    viewModel.formState.password,
                    viewModel.formState.rememberMe
                )
                navController.navigate(AppScreen.HomeScreen.route) {
                    popUpTo(AppScreen.SignInScreen.route) {
                        inclusive = true
                    }
                }
                viewModel.onEvent(SignInEvent.Done)
            }
            is DataState.Failure -> {
                val message = signInState.message ?: signInState.uiText!!.asString(context)
                coroutineScope.launch {
                    scaffoldState.snackbarHostState.showSnackbar(message)
                }
            }
        }
    }
    Content(
        navController = navController,
        viewModel = viewModel,
        mainViewModel = mainViewModel,
        paddingValues = paddingValues
    )
}

@Composable
private fun Content(
    navController: NavController,
    viewModel: SignInViewModel,
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues
) {
    val context = LocalContext.current
    Surface(
        color = MaterialTheme.colors.background,
        modifier = Modifier
            .fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize(),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start
        ) {
            //region AppBar

            CustomAuthAppBar(
                backOnClick = { (context as Activity).finish() },
                skipOnClick = { navController.navigate(AppScreen.HomeScreen.route) },
                isSkip = true
            )

            //endregion

            Column(
                Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
            ) {
                //region Title
                Spacer(modifier = Modifier.padding(AppMargin.dim8))
                TextWelcome(stringResource(id = R.string.strWelcomeBack))
                Text(
                    text = stringResource(id = R.string.strPleaseEnterYourDataToLogin),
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
                        viewModel.onEvent(SignInEvent.EmailChanged(it))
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

                //region Password

                CustomTextFieldWithTitle(
                    placeholder = stringResource(id = R.string.strPassword),
                    onValueChange = {
                        viewModel.onEvent(SignInEvent.PasswordChanged(it))
                    },
                    text = viewModel.formState.password,
                    trailingIcon = {
                        IconButton(
                            onClick =
                            {
                                viewModel.onEvent(SignInEvent.VisiblePassword(!(viewModel.formState.isVisiblePassword)))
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
                    errorMessage = viewModel.formState.passwordError
                )

                //endregion

                //region Remember Me And Reset Password

                RememberMe(viewModel, navController)

                //endregion

                //region SignIn Button

                Spacer(modifier = Modifier.padding(AppMargin.dim8))
                Box(modifier = Modifier.fillMaxWidth()) {
                    if (viewModel.signInState.value is DataState.Loading) {
                        CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                    } else {
                        CustomRectangleButton(
                            {
                                viewModel.onEvent(SignInEvent.Submit)
                            },
                            stringResource(id = R.string.strSignIn), AppMargin.dim20
                        )
                    }
                }

                //endregion

                //region OR Login

                Spacer(modifier = Modifier.padding(AppMargin.dim16))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.padding(horizontal = AppMargin.dim16)
                ) {
                    Box(
                        modifier = Modifier
                            .weight(1.0f)
                            .height(1.dp)
                            .background(color = colorSilver)
                    )

                    Text(
                        text = stringResource(id = R.string.strOrLogInWith),
                        modifier = Modifier.padding(horizontal = AppMargin.dim16),
                        style = MaterialTheme.typography.body1,
                        color = colorSilver
                    )

                    Box(
                        modifier = Modifier
                            .weight(1.0f)
                            .height(1.dp)
                            .background(color = colorSilver)
                    )
                }

                //endregion

                //region Facebook & Google

                Spacer(modifier = Modifier.padding(AppMargin.dim16))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    CustomFloatActionButton(
                        painter = painterResource(id = R.drawable.ic_facebook),
                        onClick = { })

                    Spacer(modifier = Modifier.padding(AppMargin.dim8))

                    CustomFloatActionButton(
                        painter = painterResource(id = R.drawable.ic_google),
                        onClick = { })
                }
                //endregion

                //region Do Not Have Account

                Spacer(modifier = Modifier.padding(AppMargin.dim16))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = stringResource(id = R.string.strDoNotHaveAnAccount),
                        style = MaterialTheme.typography.body1,
                        fontWeight = FontWeight.W700,
                        color = MaterialTheme.colors.onBackground
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim4))
                    Text(
                        text = stringResource(id = R.string.strSignUp),
                        style = MaterialTheme.typography.body1,
                        fontWeight = FontWeight.W700,
                        color = MaterialTheme.colors.primary,
                        modifier = Modifier
                            .clip(RoundedCornerShape(AppCornerShape.corner8))
                            .clickable {
                                navController.navigate(AppScreen.SignUpScreen.route)
                            }
                    )
                }
                Spacer(modifier = Modifier.padding(AppMargin.dim16))
                //endregion
            }
        }
    }
}

@OptIn(ExperimentalMaterialApi::class)
@Composable
private fun RememberMe(
    viewModel: SignInViewModel,
    navController: NavController
) {
    Box(
        modifier = Modifier.padding(horizontal = AppMargin.dim16)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
        ) {
            CompositionLocalProvider(LocalMinimumTouchTargetEnforcement provides false) {
                Checkbox(
                    checked = viewModel.formState.rememberMe,
                    onCheckedChange = {
                        val state = viewModel.formState.rememberMe
                        viewModel.onEvent(SignInEvent.RememberMeChange(!state))
                    },
                    colors = CheckboxDefaults.colors(
                        checkedColor = MaterialTheme.colors.primary,
                        uncheckedColor = MaterialTheme.colors.primary
                    )
                )
            }
            Spacer(modifier = Modifier.padding(AppMargin.dim2))
            Text(
                text = stringResource(id = R.string.strRememberMe),
                style = MaterialTheme.typography.body1,
                color = MaterialTheme.colors.onBackground,
                overflow = TextOverflow.Ellipsis,
                maxLines = 1
            )
            Spacer(modifier = Modifier.weight(1.0f))
            Text(
                text = stringResource(id = R.string.strForgetPassword),
                style = MaterialTheme.typography.body1,
                color = MaterialTheme.colors.onBackground,
                overflow = TextOverflow.Ellipsis,
                maxLines = 1,
                modifier = Modifier
                    .clip(RoundedCornerShape(AppCornerShape.corner4))
                    .clickable {
                        navController.navigate(AppScreen.ForgetPasswordScreen.route)
                    }
            )
        }
    }
}

@Composable
private fun ItemRate() {
    Card(
        backgroundColor = MaterialTheme.colors.surface
    ) {
        Box {
            Text(
                text = "Lorem Ipsum",
                color = MaterialTheme.colors.onSurface,
                style = MaterialTheme.typography.h1,
                modifier = Modifier.padding(horizontal = AppMargin.dim16)
            )
        }
    }
}
