package com.ea.eaapp.features.profile.presentation.personal_information.profile_info.view

import android.app.DatePickerDialog
import android.content.Context
import android.net.Uri
import android.widget.DatePicker
import androidx.activity.compose.ManagedActivityResultLauncher
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.app.AppPreferences
import com.ea.eaapp.core.app.Constants
import com.ea.eaapp.core.app.UiText
import com.ea.eaapp.core.component.appbar.CustomAppBarSecondFigure
import com.ea.eaapp.core.component.button.CustomTwoButtonLarge
import com.ea.eaapp.core.component.image.CustomCircleImageWithBorder
import com.ea.eaapp.features.profile.presentation.component.item.ItemOption
import com.ea.eaapp.core.component.loading.LoadingDialog
import com.ea.eaapp.core.component.textfield.CustomTextFieldWithTitle
import com.ea.eaapp.core.functions.getCurrentDate
import com.ea.eaapp.core.functions.hideKeyboard
import com.ea.eaapp.features.common.PermissionHandler
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.AppCornerShape
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize
import com.ea.eaapp.core.theme.colorSilver
import com.ea.eaapp.features.auth.domain.model.User
import com.ea.eaapp.features.common.FileUtil
import com.ea.eaapp.features.common.state_render.ContentScreen
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.profile.domain.model.Profile
import com.ea.eaapp.features.profile.presentation.personal_information.profile_info.viewmodel.PersonalInformationEvent
import com.ea.eaapp.features.profile.presentation.personal_information.profile_info.viewmodel.PersonalInformationViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import java.util.*

@Composable
fun PersonalInformationScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    viewModel: PersonalInformationViewModel = hiltViewModel(),
    paddingValues: PaddingValues,
    coroutineScope: CoroutineScope,
    scaffoldState: ScaffoldState
) {
    val context = LocalContext.current
    val getCustomerProfileState = viewModel.getCustomerProfileState.value
    val updateCustomerProfileState = viewModel.updateCustomerProfileState.value
    val updateProfilePhotoState = viewModel.updateProfilePhotoState.value
    val galleryLauncher = rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) {
        if (it != null) {
            val file = FileUtil.getFile(context, it)
            viewModel.onEvent(PersonalInformationEvent.UpdateProfilePhoto(file!!))
        }
    }
    val permissionLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) {
            if (PermissionHandler.hasReadAndWritePermission(context)) {
                galleryLauncher.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
            }
        }
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))
    LaunchedEffect(updateCustomerProfileState) {
        when (updateCustomerProfileState) {
            is DataState.Loading -> {
                hideKeyboard(context)
            }
            is DataState.Success -> {
                saveUser(updateCustomerProfileState.data)
                viewModel.onEvent(
                    PersonalInformationEvent.FirstNameChanged(
                        updateCustomerProfileState.data.firstName
                    )
                )
                viewModel.onEvent(
                    PersonalInformationEvent.LastNameChanged(
                        updateCustomerProfileState.data.lastName
                    )
                )
                viewModel.onEvent(
                    PersonalInformationEvent.PhoneNumberChanged(
                        updateCustomerProfileState.data.phoneNumber
                    )
                )
                viewModel.onEvent(
                    PersonalInformationEvent.DateOfBrithChanged(
                        updateCustomerProfileState.data.dateOfBirth
                    )
                )
                viewModel.onEvent(PersonalInformationEvent.GenderChanged(updateCustomerProfileState.data.gender))
                viewModel.onEvent(PersonalInformationEvent.DoneGetCustomerProfile)
                coroutineScope.launch {
                    scaffoldState.snackbarHostState.showSnackbar(
                        message = UiText.StringResource(resId = R.string.strUserInformationHasBeenChangedSuccessfully)
                            .asString(context)
                    )
                }
                viewModel.onEvent(PersonalInformationEvent.DoneUpdateCustomerProfile)
            }
            is DataState.Failure -> {
                val message = updateCustomerProfileState.message
                    ?: updateCustomerProfileState.uiText!!.asString(context)
                coroutineScope.launch {
                    scaffoldState.snackbarHostState.showSnackbar(message)
                }
                viewModel.onEvent(PersonalInformationEvent.DoneUpdateCustomerProfile)
            }
        }
    }
    LaunchedEffect(updateProfilePhotoState) {
        when (updateProfilePhotoState) {
            is DataState.Loading -> {
                hideKeyboard(context)
            }
            is DataState.Success -> {

            }
            is DataState.Failure -> {
                coroutineScope.launch {
                    val message = updateProfilePhotoState.message
                        ?: updateProfilePhotoState.uiText!!.asString(context)
                    scaffoldState.snackbarHostState.showSnackbar(message)
                }
            }
        }
    }

    Content(
        navController = navController,
        viewModel = viewModel,
        mainViewModel = mainViewModel,
        paddingValues = paddingValues,
        context = context,
        galleryLauncher = galleryLauncher,
        permissionLauncher = permissionLauncher
    )
}

@Composable
private fun Content(
    navController: NavController,
    viewModel: PersonalInformationViewModel,
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
    context: Context,
    galleryLauncher: ManagedActivityResultLauncher<PickVisualMediaRequest, Uri?>,
    permissionLauncher: ManagedActivityResultLauncher<Array<String>, Map<String, Boolean>>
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
                viewModel.onEvent(PersonalInformationEvent.DateOfBrithChanged(date))
            }
        )
    }

    Surface(
        color = MaterialTheme.colors.background,
        modifier = Modifier.fillMaxSize()
    ) {
        Column {
            CustomAppBarSecondFigure(
                title = stringResource(id = R.string.strPersonalInformation),
                leadingOnClick = {
                    navController.popBackStack()
                },
                trailingOnClick = {
                    navController.navigate(AppScreen.NotificationsScreen.route)
                },
                withNotification = false
            )
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
            viewModel.getCustomerProfileState.value.ContentScreen {
                Column(
                    modifier = Modifier.weight(1.0f),
                    verticalArrangement = Arrangement.Top,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Column(
                        modifier = Modifier
                            .verticalScroll(rememberScrollState())
                            .weight(1.0f),
                        horizontalAlignment = Alignment.CenterHorizontally

                    ) {

                        //region User Info

                        CustomCircleImageWithBorder(
                            size1 = AppSize.size150,
                            size2 = AppSize.size140,
                            url = Constants.IMAGE_PATH_USER + viewModel.formState.photo,
                            onClick = {
                                if (PermissionHandler.hasReadAndWritePermission(context)) {
                                    galleryLauncher.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                                } else {
                                    val permissions = PermissionHandler.updateOrRequestPermission(context)
                                    if (permissions.isNotEmpty())
                                        permissionLauncher.launch(permissions.toTypedArray())
                                }
                            },
                        )
                        //endregion

                        Spacer(modifier = Modifier.height(AppMargin.dim16))

                        //region First And Last Name

                        Row(modifier = Modifier.padding(horizontal = AppMargin.dim12)) {
                            Box(Modifier.weight(0.5f)) {
                                CustomTextFieldWithTitle(
                                    placeholder = stringResource(id = R.string.strFirstName),
                                    onValueChange = {
                                        viewModel.onEvent(
                                            PersonalInformationEvent.FirstNameChanged(
                                                it
                                            )
                                        )
                                    },
                                    text = viewModel.formState.firstName,
                                    padding = AppMargin.dim4,
                                    isText = true,
                                    isDone = false,
                                    singleLine = true,
                                    isError = viewModel.formState.firstNameError != null,
                                    errorMessage = viewModel.formState.firstNameError,
                                )
                            }
                            Box(Modifier.weight(0.5f)) {
                                CustomTextFieldWithTitle(
                                    placeholder = stringResource(id = R.string.strLastName),
                                    onValueChange = {
                                        viewModel.onEvent(
                                            PersonalInformationEvent.LastNameChanged(
                                                it
                                            )
                                        )
                                    },
                                    text = viewModel.formState.lastName,
                                    padding = AppMargin.dim4,
                                    isText = true,
                                    isDone = false,
                                    singleLine = true,
                                    isError = viewModel.formState.lastNameError != null,
                                    errorMessage = viewModel.formState.lastNameError,
                                )
                            }
                        }

                        //endregion

                        //region PhoneNumber

                        CustomTextFieldWithTitle(
                            placeholder = stringResource(id = R.string.strPhoneNumber),
                            onValueChange = {
                                viewModel.onEvent(PersonalInformationEvent.PhoneNumberChanged(it))
                            },
                            text = viewModel.formState.phoneNumber,
                            isPhone = true,
                            isDone = false,
                            singleLine = true,
                            isError = viewModel.formState.phoneNumberError != null,
                            errorMessage = viewModel.formState.phoneNumberError,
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
                                    text = viewModel.formState.dateOfBrith.getCurrentDate().ifEmpty {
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
                                            viewModel.onEvent(
                                                PersonalInformationEvent.GenderChanged(
                                                    0
                                                )
                                            )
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
                                            viewModel.onEvent(
                                                PersonalInformationEvent.GenderChanged(
                                                    1
                                                )
                                            )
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

                        ItemOption(
                            text = stringResource(id = R.string.strChangeEmail),
                            onClick = {
                                navController.navigate(AppScreen.ChangeEmailScreen.route)
                            },
                            withIcon = false,
                        )

                        ItemOption(
                            text = stringResource(id = R.string.strChangePassword),
                            onClick = {
                                navController.navigate(AppScreen.ChangePasswordScreen.route)
                            },
                            withIcon = false,
                        )
                    }

                    Spacer(modifier = Modifier.padding(AppMargin.dim8))
                    CustomTwoButtonLarge(
                        onClick1 = {
                            viewModel.onEvent(PersonalInformationEvent.Submit)
                        },
                        onClick2 = {
                            navController.popBackStack()
                        },
                        text1 = stringResource(id = R.string.strSave),
                        text2 = stringResource(id = R.string.strCancel),
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim16))
                }
            }
        }



        if (viewModel.updateProfilePhotoState.value is DataState.Loading) {
            LoadingDialog(
                setShowDialog = { viewModel.updateProfilePhotoState.value is DataState.Loading }
            ) {

            }
        }

        if (viewModel.updateCustomerProfileState.value is DataState.Loading) {
            LoadingDialog(
                setShowDialog = { viewModel.updateCustomerProfileState.value is DataState.Loading }) {
            }
        }
    }
}

@Composable
fun DatePicker(
    setShowDialog: (Boolean) -> Unit,
    returnValue: (String, String, String) -> Unit
) {
    val context = LocalContext.current
    val calendar = Calendar.getInstance()
    val year = calendar.get(Calendar.YEAR)
    val month = calendar.get(Calendar.MONTH)
    val day = calendar.get(Calendar.DAY_OF_MONTH)
    calendar.time = Date()
    val datePickerDialog = DatePickerDialog(
        context,
        R.style.DialogTheme,
        { _: DatePicker, mYear: Int, mMonth: Int, mDayOfMonth: Int ->
            returnValue(mYear.toString(), mMonth.toString(), mDayOfMonth.toString())
        },
        year,
        month,
        day
    )

    /*
     * year = 100
     * daysOfYear = 365,
     * hoursOfDay = 24,
     * minutesOfHour = 30,
     * secondOfMinute = 60
     */
    val minDate = System.currentTimeMillis() - (100L * 365L * 24L * 60L * 60L * 1000L)
    val maxDate = System.currentTimeMillis() - (14L * 365L * 24L * 60L * 60L * 1000L)

    datePickerDialog.datePicker.minDate = minDate
    datePickerDialog.datePicker.maxDate = maxDate
    setShowDialog(datePickerDialog.isShowing)
    if (!datePickerDialog.isShowing) {
        datePickerDialog.show()
    }
}

private fun saveUser(profile: Profile) {
    val user = AppPreferences.getCurrentUser()
    val newUser = User(
        id = user!!.id,
        token = user.token,
        firstName = profile.firstName,
        lastName = profile.lastName,
        email = user.email,
        phoneNumber = profile.phoneNumber,
        profilePictureUrl = profile.profilePictureUrl,
    )
    AppPreferences.storeCurrentUser(
        newUser,
        AppPreferences.getCurrentPassword()!!,
        AppPreferences.isRememberMe()!!
    )
}


