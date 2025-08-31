package com.ea.eaapp.features.auth.presentation.signup.view

import android.util.Log
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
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
import com.ea.eaapp.core.component.button.rectangle.CustomRectangleButton
import com.ea.eaapp.core.component.textfield.CustomTextFieldWithTitle
import com.ea.eaapp.core.functions.hideKeyboard
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.*
import com.ea.eaapp.features.auth.presentation.signup.viewmodel.SignUpEvent
import com.ea.eaapp.features.auth.presentation.signup.viewmodel.SignUpViewModel
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.profile.presentation.personal_information.profile_info.view.DatePicker
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@Composable
fun SignUpScreen(
    navController: NavController,
    viewModel: SignUpViewModel = hiltViewModel(),
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
    scaffoldState: ScaffoldState,
    coroutineScope: CoroutineScope
) {
    val context = LocalContext.current
    val signUpState = viewModel.signUpState.value
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))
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
    LaunchedEffect(signUpState) {
        when (signUpState) {
            is DataState.Loading -> {
                hideKeyboard(context)
            }
            is DataState.Success -> {
                AppPreferences.storeCurrentEmail(viewModel.formState.email)
                AppPreferences.storeCurrentPassword(viewModel.formState.password)
                navController.navigate(AppScreen.VerifyScreen.route + "/${0}")
                viewModel.onEvent(SignUpEvent.Done)
            }
            is DataState.Failure -> {
                val message = signUpState.message ?: signUpState.uiText!!.asString(context)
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
        paddingValues = paddingValues,
        scaffoldState = scaffoldState,
        coroutineScope = coroutineScope
    )
}

@Composable
private fun Content(
    navController: NavController,
    viewModel: SignUpViewModel,
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
    scaffoldState: ScaffoldState,
    coroutineScope: CoroutineScope
) {
    val isShow = remember {
        mutableStateOf(false)
    }
    if (isShow.value) {
        DatePicker(
            setShowDialog = {
                isShow.value = it
            },
            returnValue = { year, month, day ->
                val m = if (month.length == 1) "0${month.toInt() + 1}" else month.toInt() + 1
                val d = if (day.length == 1) "0$day" else day
                val date = "$year-$m-$d"
                viewModel.onEvent(SignUpEvent.DateOfBrithChanged(date))
            }
        )
    }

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
            CustomAuthAppBar(
                backOnClick = { navController.popBackStack() },
                skipOnClick = { navController.navigate(AppScreen.HomeScreen.route) },
                isSkip = true
            )
            Column(
                Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
            ) {
                //region Title

                Spacer(modifier = Modifier.padding(AppMargin.dim8))
                Image(
                    painter = painterResource(id = R.drawable.ic_welcome__dnndon),
                    contentDescription = null,
                    modifier = Modifier.padding(horizontal = AppMargin.dim16)
                )
                Spacer(modifier = Modifier.padding(AppMargin.dim4))
                Text(
                    text = stringResource(id = R.string.strPleaseEnterYourDataToCreateAccount),
                    style = MaterialTheme.typography.subtitle2,
                    color = colorSilver,
                    overflow = TextOverflow.Ellipsis,
                    textAlign = TextAlign.Start,
                    modifier = Modifier
                        .padding(horizontal = AppMargin.dim16)
                        .fillMaxWidth()
                )
                //endregion

                //region First Name

                Spacer(modifier = Modifier.padding(AppMargin.dim16))
                CustomTextFieldWithTitle(
                    placeholder = stringResource(id = R.string.strFirstName),
                    onValueChange = {
                        viewModel.onEvent(SignUpEvent.FirstNameChanged(it))
                    },
                    text = viewModel.formState.firstName,
                    padding = AppMargin.dim16,
                    isText = true,
                    isDone = false,
                    singleLine = true,
                    isError = viewModel.formState.firstNameError != null,
                    errorMessage = viewModel.formState.firstNameError
                )

                //endregion

                //region Last Name

                CustomTextFieldWithTitle(
                    placeholder = stringResource(id = R.string.strLastName),
                    onValueChange = {
                        viewModel.onEvent(SignUpEvent.LastNameChanged(it))
                    },
                    text = viewModel.formState.lastName,
                    padding = AppMargin.dim16,
                    isText = true,
                    isDone = false,
                    singleLine = true,
                    isError = viewModel.formState.lastNameError != null,
                    errorMessage = viewModel.formState.lastNameError
                )

                //endregion

                //region Email

//                Spacer(modifier = Modifier.padding(AppMargin.dim8))
                CustomTextFieldWithTitle(
                    placeholder = stringResource(id = R.string.strEmail),
                    onValueChange = {
                        viewModel.onEvent(SignUpEvent.EmailChanged(it))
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

                //region Phone

//                Spacer(modifier = Modifier.padding(AppMargin.dim8))
                CustomTextFieldWithTitle(
                    placeholder = stringResource(id = R.string.strPhoneNumber),
                    onValueChange = {
                        viewModel.onEvent(SignUpEvent.PhoneNumberChanged(it))
                    },
                    text = viewModel.formState.phoneNumber,
                    padding = AppMargin.dim16,
                    isPhone = true,
                    isDone = false,
                    singleLine = true,
                    isError = viewModel.formState.phoneNumberError != null,
                    errorMessage = viewModel.formState.phoneNumberError
                )

                //endregion

                //region Password

                CustomTextFieldWithTitle(
                    placeholder = stringResource(id = R.string.strPassword),
                    onValueChange = {
                        viewModel.onEvent(SignUpEvent.PasswordChanged(it))
                    },
                    text = viewModel.formState.password,
                    trailingIcon = {
                        IconButton(
                            onClick =
                            {
                                viewModel.onEvent(SignUpEvent.VisiblePassword(!(viewModel.formState.isVisiblePassword)))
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
                    padding = AppMargin.dim16,
                    isVisible = viewModel.formState.isVisiblePassword,
                    isPassword = true,
                    isDone = true,
                    singleLine = true,
                    isError = viewModel.formState.passwordError != null,
                    errorMessage = viewModel.formState.passwordError
                )

                //endregion

                //region Date

                Column {
                    Text(
                        text = stringResource(id = R.string.strDateOfBirth),
                        style = MaterialTheme.typography.body2,
                        fontWeight = FontWeight.W500,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = AppMargin.dim16),
                        color = MaterialTheme.colors.onBackground,
                        overflow = TextOverflow.Ellipsis,
                        maxLines = 1,
                    )
                    Box(
                        modifier = Modifier
                            .height(AppSize.size48)
                            .padding(horizontal = AppMargin.dim16)
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(AppCornerShape.corner8))
                            .background(
                                shape = RoundedCornerShape(AppCornerShape.corner8),
                                color = MaterialTheme.colors.surface
                            )
                            .border(
                                width = 1.dp,
                                color = MaterialTheme.colors.primary.copy(alpha = 0.3f),
                                shape = RoundedCornerShape(AppCornerShape.corner8)
                            )
                            .clickable {
                                isShow.value = true
                            }
                    ) {
                        Text(
                            text = viewModel.formState.dateOfBrith.ifEmpty {
                                stringResource(id = R.string.strDateOfBirth)
                            },
                            style = MaterialTheme.typography.body2,
                            fontWeight = FontWeight.W500,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = AppMargin.dim16)
                                .align(Alignment.CenterStart),
                            color = if (viewModel.formState.dateOfBrith.isEmpty()) colorSilver else
                                MaterialTheme.colors.onBackground,
                            overflow = TextOverflow.Ellipsis,
                            maxLines = 1,
                        )
                    }
                    Spacer(modifier = Modifier.padding(AppMargin.dim8))
                }

                //endregion

                //region Gender
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(
                            horizontal = AppMargin.dim16
                        )
                ) {
                    Text(
                        text = stringResource(id = R.string.strGender),
                        style = MaterialTheme.typography.body2,
                        fontWeight = FontWeight.W500,
                        modifier = Modifier
                            .fillMaxWidth(),
                        color = MaterialTheme.colors.onBackground,
                        overflow = TextOverflow.Ellipsis,
                        maxLines = 1,
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            painter = if (viewModel.formState.gender == 0)
                                painterResource(id = R.drawable.ic_check_box) else
                                painterResource(id = R.drawable.ic_un_check_box),
                            contentDescription = null,
                            tint = MaterialTheme.colors.primary,
                            modifier = Modifier
                                .size(AppSize.size25)
                                .clip(CircleShape)
                                .clickable {
                                    viewModel.onEvent(SignUpEvent.GenderChanged(0))
                                }
                        )
                        Spacer(modifier = Modifier.padding(AppMargin.dim4))
                        Text(
                            text = stringResource(id = R.string.strMale),
                            style = MaterialTheme.typography.body2,
                            color = MaterialTheme.colors.onBackground
                        )

                        Spacer(modifier = Modifier.padding(AppMargin.dim16))

                        Icon(
                            painter = if (viewModel.formState.gender == 0)
                                painterResource(id = R.drawable.ic_un_check_box) else
                                painterResource(id = R.drawable.ic_check_box),
                            contentDescription = null,
                            tint = MaterialTheme.colors.primary,
                            modifier = Modifier
                                .size(AppSize.size25)
                                .clip(CircleShape)
                                .clickable {
                                    viewModel.onEvent(SignUpEvent.GenderChanged(1))
                                }
                        )
                        Spacer(modifier = Modifier.padding(AppMargin.dim4))
                        Text(
                            text = stringResource(id = R.string.strFemale),
                            style = MaterialTheme.typography.body2,
                            color = MaterialTheme.colors.onBackground
                        )
                    }
                    Spacer(modifier = Modifier.padding(AppMargin.dim4))
                }

                //endregion

                //region SignUp Button

                Spacer(modifier = Modifier.padding(AppMargin.dim16))
                Box(modifier = Modifier.fillMaxWidth()) {
                    if (viewModel.signUpState.value is DataState.Loading) {
                        CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                    } else {
                        CustomRectangleButton(
                            {
                                viewModel.onEvent(SignUpEvent.Submit)
                            },
                            stringResource(id = R.string.strSignUp), AppMargin.dim20
                        )
                    }
                }

                //endregion

                //region You already have an account

                Spacer(modifier = Modifier.padding(AppMargin.dim16))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = stringResource(id = R.string.strAlreadyHaveAnAccount),
                        style = MaterialTheme.typography.body1,
                        fontWeight = FontWeight.W700,
                        color = MaterialTheme.colors.onBackground
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim4))
                    Text(
                        text = stringResource(id = R.string.strSignIn),
                        style = MaterialTheme.typography.body1,
                        fontWeight = FontWeight.W700,
                        color = MaterialTheme.colors.primary,
                        modifier = Modifier
                            .clip(RoundedCornerShape(AppCornerShape.corner8))
                            .clickable {
                                navController.popBackStack()
                            }
                    )
                }
                Spacer(modifier = Modifier.padding(AppMargin.dim16))
                //endregion
            }

        }
    }
}
