package com.ea.eaapp.features.auth.presentation.verify.view

import android.util.Log
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.app.AppPreferences
import com.ea.eaapp.core.app.Constants
import com.ea.eaapp.core.app.UiText
import com.ea.eaapp.core.component.ComposableLifecycle
import com.ea.eaapp.core.component.appbar.CustomAuthAppBar
import com.ea.eaapp.core.component.button.rectangle.CustomRectangleButton
import com.ea.eaapp.core.functions.hideKeyboard
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.*
import com.ea.eaapp.features.auth.domain.model.User
import com.ea.eaapp.features.auth.presentation.component.TextWelcome
import com.ea.eaapp.features.auth.presentation.verify.viewmodel.VerifyEvent
import com.ea.eaapp.features.auth.presentation.verify.viewmodel.VerifyViewModel
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@Composable
fun VerifyScreen(
    navController: NavController,
    viewModel: VerifyViewModel = hiltViewModel(),
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
    scaffoldState: ScaffoldState,
    coroutineScope: CoroutineScope,
    source: Int // flag for know navigate from where ?
) {
    val context = LocalContext.current
    val verifyState = if (source == 0 || source == 2) viewModel.verifyState0.value else viewModel.verifyState1.value
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))
    ComposableLifecycle { source, event ->
        when (event) {
            Lifecycle.Event.ON_CREATE -> {
                Log.d("TAG", "VerifyScreen: onCreate")
            }
            Lifecycle.Event.ON_START -> {
                Log.d("TAG", "VerifyScreen: ON_START")
            }
            Lifecycle.Event.ON_RESUME -> {
                Log.d("TAG", "VerifyScreen: ON_RESUME")
            }
            Lifecycle.Event.ON_PAUSE -> {
                Log.d("TAG", "VerifyScreen: ON_PAUSE")
            }
            Lifecycle.Event.ON_STOP -> {
                viewModel.onDispose()
                Log.d("TAG", "VerifyScreen: ON_STOP")
            }
            Lifecycle.Event.ON_DESTROY -> {
                Log.d("TAG", "VerifyScreen: ON_DESTROY")
            }
        }
    }
    LaunchedEffect(verifyState) {
        when (verifyState) {
            is DataState.Loading -> {
                hideKeyboard(context)
            }
            is DataState.Success -> {
                when (source) {
                    0 -> {
                        val password = AppPreferences.getCurrentPassword()
                        AppPreferences.storeCurrentUser(verifyState.data as User, password!!, true)
                        navController.navigate(AppScreen.HomeScreen.route) {
                            popUpTo(AppScreen.VerifyScreen.route) {
                                inclusive = true
                            }
                        }
                    }
                    1 -> {
                        navController.navigate(AppScreen.ResetPasswordScreen.route)
                    }
                    else -> {
                        val password = AppPreferences.getCurrentPassword()
                        AppPreferences.storeCurrentUser(verifyState.data as User, password!!, true)
                        coroutineScope.launch {
                            scaffoldState.snackbarHostState.showSnackbar(
                                message = UiText.StringResource(resId = R.string.strEmailChangedSuccessfully)
                                    .asString(context)
                            )
                        }
                        navController.popBackStack()
                    }
                }
                viewModel.onEvent(VerifyEvent.Done)
            }
            is DataState.Failure -> {
                coroutineScope.launch {
                    val message = verifyState.message ?: verifyState.uiText!!.asString(context)
                    scaffoldState.snackbarHostState.showSnackbar(message)
                }
            }
        }
    }
    Content(navController, viewModel, mainViewModel, source)
}

@Composable
private fun Content(
    navController: NavController,
    viewModel: VerifyViewModel,
    mainViewModel: MainViewModel,
    source: Int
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
                TextWelcome(text = stringResource(id = R.string.strVerification))

                Text(
                    text = stringResource(id = R.string.strLetsVerifyYourAccount),
                    style = MaterialTheme.typography.subtitle2,
                    overflow = TextOverflow.Ellipsis,
                    color = colorSilver,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = AppMargin.dim16)
                )

                Row(modifier = Modifier.padding(AppMargin.dim16)) {
                    Text(
                        text = stringResource(id = R.string.strVerificationCodeSentTo),
                        style = MaterialTheme.typography.subtitle2,
                        overflow = TextOverflow.Ellipsis,
                        color = MaterialTheme.colors.onBackground,
                        modifier = Modifier
                            .padding(end = AppMargin.dim2)
                    )

                    Text(
                        text = AppPreferences.getCurrentEmail()!!,
                        style = MaterialTheme.typography.subtitle2,
                        overflow = TextOverflow.Ellipsis,
                        color = MaterialTheme.colors.onBackground,
                        modifier = Modifier
                            .padding(end = AppMargin.dim16)
                    )
                }

                //endregion

                //region Code

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = AppMargin.dim20)
                ) {
                    CustomOtp(
                        {
                            viewModel.onEvent(VerifyEvent.Code1Changed(it))
                        },
                        isError = viewModel.formState.codeError1
                    )
                    Spacer(modifier = Modifier.weight(1.0f))

                    CustomOtp(
                        {
                            viewModel.onEvent(VerifyEvent.Code2Changed(it))
                        },
                        isError = viewModel.formState.codeError2
                    )
                    Spacer(modifier = Modifier.weight(1.0f))
                    CustomOtp(
                        {
                            viewModel.onEvent(VerifyEvent.Code3Changed(it))
                        },
                        isError = viewModel.formState.codeError3
                    )
                    Spacer(modifier = Modifier.weight(1.0f))
                    CustomOtp(
                        {
                            viewModel.onEvent(VerifyEvent.Code4Changed(it))
                        },
                        isDone = true,
                        isError = viewModel.formState.codeError4
                    )
                }
                //endregion

                //region Verify

                Spacer(modifier = Modifier.padding(AppMargin.dim16))
                Box(modifier = Modifier.fillMaxWidth()) {
                    val verifyState =
                        if (source == 0) viewModel.verifyState0.value else viewModel.verifyState1.value
                    if (verifyState is DataState.Loading) {
                        CircularProgressIndicator(Modifier.align(Alignment.Center))
                    } else {
                        CustomRectangleButton(
                            {
                                viewModel.onEvent(
                                    VerifyEvent.Submit(
                                        AppPreferences.getCurrentEmail()!!,
                                        source
                                    )
                                )
                            },
                            stringResource(id = R.string.strVerify), AppMargin.dim20
                        )
                    }

                }


                //endregion

            }
        }
    }
}

@Composable
private fun CustomOtp(
    onValueChange: (String) -> Unit,
    isDone: Boolean = false,
    isError: Boolean
) {
    val focusManager = LocalFocusManager.current

    val text = remember {
        mutableStateOf("")
    }

    val interactionSource = remember { MutableInteractionSource() }
    val isFocused by interactionSource.collectIsFocusedAsState()
    val focusRequester = remember {
        FocusRequester()
    }

    TextField(
        value = text.value,
        onValueChange = {
            if (it.length <= 1) {
                text.value = it
                onValueChange(it)
            }
            if (it.length == 1) {
                if (!isDone) {
                    focusManager.moveFocus(
                        focusDirection = FocusDirection.Next,
                    )
                }
            }
        },
        placeholder = {
            Text(
                text = Constants.BIG_DOT,
                style = MaterialTheme.typography.body2,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxSize()
            )
        },
        textStyle = TextStyle(
            fontWeight = FontWeight.W400,
            fontSize = AppText.dim12,
            fontFamily = fontPoppins,
            fontStyle = FontStyle.Normal,
            textAlign = TextAlign.Center
        ),
        interactionSource = interactionSource,
        singleLine = true,
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Number,
            imeAction = if (isDone) ImeAction.Done else ImeAction.Next
        ),
        colors = TextFieldDefaults.textFieldColors(
            backgroundColor = MaterialTheme.colors.surface,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        ),
        shape = RoundedCornerShape(AppCornerShape.corner8),
        modifier =
        if (isFocused) {
            Modifier
                .border(
                    width = 1.dp,
                    shape = RoundedCornerShape(AppCornerShape.corner8),
                    color = MaterialTheme.colors.primary
                )
                .size(AppSize.size48)
                .focusRequester(focusRequester)
        } else if (isError) {
            Modifier
                .border(
                    width = 1.dp,
                    shape = RoundedCornerShape(AppCornerShape.corner8),
                    color = MaterialTheme.colors.error
                )
                .size(AppSize.size48)
                .focusRequester(focusRequester)
        } else {
            Modifier
                .border(
                    width = 1.dp,
                    shape = RoundedCornerShape(AppCornerShape.corner8),
                    color = MaterialTheme.colors.primary.copy(alpha = 0.3f)
                )
                .size(AppSize.size48)
                .focusRequester(focusRequester)
        }
    )
}