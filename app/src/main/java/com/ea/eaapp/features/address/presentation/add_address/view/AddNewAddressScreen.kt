package com.ea.eaapp.features.address.presentation.add_address.view

import android.util.Log
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.app.UiText
import com.ea.eaapp.core.component.ComposableLifecycle
import com.ea.eaapp.core.component.appbar.CustomAppBarSecondFigure
import com.ea.eaapp.core.component.button.rectangle.CustomRectangleButton
import com.ea.eaapp.core.component.loading.LoadingDialog
import com.ea.eaapp.core.component.textfield.CustomTextFieldWithTitle
import com.ea.eaapp.core.functions.hideKeyboard
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.*
import com.ea.eaapp.features.address.presentation.add_address.viewmodel.AddAddressEvent
import com.ea.eaapp.features.address.presentation.add_address.viewmodel.AddNewAddressViewModel
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

const val IS_ADD_ADDRESS = "x"

@Composable
fun AddNewAddressScreen(
    navController: NavController,
    viewModel: AddNewAddressViewModel = hiltViewModel(),
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
    coroutineScope: CoroutineScope,
    scaffoldState: ScaffoldState,
    addressId: String
) {
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))
    val context = LocalContext.current
    val addressState = viewModel.addressState.value
    val addressDetailsState = viewModel.addressDetailsState.value
    ComposableLifecycle { source, event ->
        when (event) {
            Lifecycle.Event.ON_CREATE -> {
                if (addressId != IS_ADD_ADDRESS) {
                    viewModel.onEvent(AddAddressEvent.GetAddressDetails(addressId))
                }
                Log.d("TAG", "AddNewAddressScreen: onCreate")
            }
            Lifecycle.Event.ON_START -> {
                Log.d("TAG", "AddNewAddressScreen: ON_START")
            }
            Lifecycle.Event.ON_RESUME -> {
                Log.d("TAG", "AddNewAddressScreen: ON_RESUME")
            }
            Lifecycle.Event.ON_PAUSE -> {
                Log.d("TAG", "AddNewAddressScreen: ON_PAUSE")
            }
            Lifecycle.Event.ON_STOP -> {
                Log.d("TAG", "AddNewAddressScreen: ON_STOP")
            }
            Lifecycle.Event.ON_DESTROY -> {
                Log.d("TAG", "AddNewAddressScreen: ON_DESTROY")
            }
        }
    }
    LaunchedEffect(addressState) {
        when (addressState) {
            is DataState.Loading -> {
                hideKeyboard(context)
            }
            is DataState.Success -> {
                navController.popBackStack()
                val message = if (addressId == IS_ADD_ADDRESS)
                    UiText.StringResource(resId = R.string.strAddressAddedSuccessfully).asString(context)
                else
                    UiText.StringResource(resId = R.string.strAddressUpdateSuccessfully).asString(context)
                coroutineScope.launch {
                    scaffoldState.snackbarHostState.showSnackbar(message)
                }
            }
            is DataState.Failure -> {
                val message = addressState.message ?: addressState.uiText!!.asString(context)
                coroutineScope.launch {
                    scaffoldState.snackbarHostState.showSnackbar(message)
                }
            }
        }
    }
    LaunchedEffect(addressDetailsState) {
        when (addressDetailsState) {
            is DataState.Loading -> {
                hideKeyboard(context)
            }
            is DataState.Success -> {
//                navController.popBackStack()
//                val message = UiText.StringResource(resId = R.string.strAddressUpdtaeSuccessfully).asString(context)
//                coroutineScope.launch {
//                    scaffoldState.snackbarHostState.showSnackbar(message)
//                }
            }
            is DataState.Failure -> {
                val message =
                    addressDetailsState.message ?: addressDetailsState.uiText!!.asString(context)
                coroutineScope.launch {
                    scaffoldState.snackbarHostState.showSnackbar(message)
                }
            }
        }
    }
    Content(navController, viewModel, paddingValues, addressId)
}

@Composable
private fun Content(
    navController: NavController,
    viewModel: AddNewAddressViewModel,
    paddingValues: PaddingValues,
    addressId: String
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

            //region AppBar

            CustomAppBarSecondFigure(
                title = if (addressId == IS_ADD_ADDRESS) stringResource(id = R.string.strAddNewLocation)
                else stringResource(id = R.string.strUpdateNewLocation),
                leadingOnClick = {
                    navController.popBackStack()
                },
                trailingOnClick = {
                    navController.navigate(AppScreen.NotificationsScreen.route)
                },
            )

            //endregion

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.Top,
                horizontalAlignment = Alignment.Start
            ) {

                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                //region Map

                Map()

                //endregion

                //region Address Name

                CustomTextFieldWithTitle(
                    placeholder = stringResource(id = R.string.strAddressName),
                    onValueChange = {
                        viewModel.onEvent(AddAddressEvent.AddressNameChanged(it))
                    },
                    text = viewModel.formState.addressName,
                    padding = AppMargin.dim16,
                    isText = true,
                    isDone = false,
                    singleLine = true,
                    isError = viewModel.formState.addressNameError != null,
                    errorMessage = viewModel.formState.addressNameError,
                )

                //endregion

                //region Area

                CustomTextFieldWithTitle(
                    placeholder = stringResource(id = R.string.strArea),
                    onValueChange = {
                        viewModel.onEvent(AddAddressEvent.AreaChanged(it))
                    },
                    text = viewModel.formState.area,
                    padding = AppMargin.dim16,
                    trailingIcon = {
                        Row {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_outline_location),
                                contentDescription = null,
                                modifier = Modifier.size(AppSize.size20),
                                tint = MaterialTheme.colors.primary
                            )
                            Spacer(modifier = Modifier.padding(AppMargin.dim4))
                        }
                    },
                    isText = true,
                    isDone = false,
                    singleLine = true,
                    isError = viewModel.formState.areaError != null,
                    errorMessage = viewModel.formState.areaError,
                )

                //endregion

                // region Building & Floor & apartment

                BuildingInfo(viewModel = viewModel)

                //endregion

                //region Land Mark

                CustomTextFieldWithTitle(
                    placeholder = stringResource(id = R.string.strLandMark),
                    onValueChange = {
                        viewModel.onEvent(AddAddressEvent.LandMarkChanged(it))
                    },
                    text = viewModel.formState.landmark,
                    padding = AppMargin.dim16,
                    isText = true,
                    isDone = false,
                    singleLine = true,
                    isError = viewModel.formState.landmarkError != null,
                    errorMessage = viewModel.formState.landmarkError,
                )

                //endregion

                //region Phone Number

                CustomTextFieldWithTitle(
                    placeholder = stringResource(id = R.string.strPhoneNumber),
                    onValueChange = {
                        viewModel.onEvent(AddAddressEvent.PhoneNumberChanged(it))
                    },
                    text = viewModel.formState.phoneNumber,
                    padding = AppMargin.dim16,
                    isPhone = true,
                    isDone = true,
                    singleLine = true,
                    isError = viewModel.formState.phoneNumberError != null,
                    errorMessage = viewModel.formState.phoneNumberError,
                )

                //endregion

                //region Save Button

                Spacer(modifier = Modifier.padding(AppMargin.dim8))
                Box(modifier = Modifier.fillMaxWidth()) {
                    if (viewModel.addressState.value is DataState.Loading) {
                        CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                    } else {
                        CustomRectangleButton(
                            {
                                if (addressId == IS_ADD_ADDRESS) {
                                    viewModel.onEvent(AddAddressEvent.AddAddress)
                                } else {
                                    viewModel.onEvent(AddAddressEvent.UpdateAddressDetails(addressId))
                                }
                            },
                            stringResource(id = R.string.strSave), AppMargin.dim20
                        )
                    }
                }

                //endregion
            }
        }

        if (viewModel.addressDetailsState.value is DataState.Loading) {
            LoadingDialog(
                setShowDialog = { viewModel.addressDetailsState.value is DataState.Loading }) {
            }
        }
    }
}

@Composable
private fun Map() {
    Image(
        painter = painterResource(id = R.drawable.img_map),
        contentDescription = "",
        modifier = Modifier
            .fillMaxSize()
            .height(AppSize.size200)
            .padding(horizontal = AppMargin.dim16)
            .clip(RoundedCornerShape(AppCornerShape.corner8))
    )
}

@Composable
private fun BuildingInfo(viewModel: AddNewAddressViewModel) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = AppMargin.dim12)
    ) {
        Box(modifier = Modifier.weight(1.0f)) {
            CustomTextFieldWithTitle(
                placeholder = stringResource(id = R.string.strBuilding),
                onValueChange = {
                    viewModel.onEvent(AddAddressEvent.BuildingChanged(it))
                },
                text = viewModel.formState.building,
                padding = AppMargin.dim4,
                isNumber = true,
                isDone = false,
                singleLine = true,
                isError = viewModel.formState.buildingError != null,
                errorMessage = viewModel.formState.buildingError,
            )
        }
        Box(modifier = Modifier.weight(1.0f)) {
            CustomTextFieldWithTitle(
                placeholder = stringResource(id = R.string.strFloor),
                onValueChange = {
                    viewModel.onEvent(AddAddressEvent.FloorChanged(it))
                },
                text = viewModel.formState.floor,
                padding = AppMargin.dim4,
                isNumber = true,
                isDone = false,
                singleLine = true,
                isError = viewModel.formState.floorError != null,
                errorMessage = viewModel.formState.floorError,
            )
        }
        Box(modifier = Modifier.weight(1.0f)) {
            CustomTextFieldWithTitle(
                placeholder = stringResource(id = R.string.strApartment),
                onValueChange = {
                    viewModel.onEvent(AddAddressEvent.ApartmentChanged(it))
                },
                text = viewModel.formState.apartment,
                padding = AppMargin.dim4,
                isNumber = true,
                isDone = false,
                singleLine = true,
                isError = viewModel.formState.apartmentError != null,
                errorMessage = viewModel.formState.apartmentError,
            )
        }
    }
}