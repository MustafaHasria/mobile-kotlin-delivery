package com.ea.eaapp.features.address.presentation.saved_addresses.view

import android.util.Log
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.app.AppPreferences
import com.ea.eaapp.core.component.ComposableLifecycle
import com.ea.eaapp.core.component.appbar.CustomAppBarSecondFigure
import com.ea.eaapp.core.component.button.CustomTwoButtonSmall
import com.ea.eaapp.core.component.button.circle.CustomFloatActionButton
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.*
import com.ea.eaapp.features.address.domain.model.AddressName
import com.ea.eaapp.features.address.presentation.saved_addresses.viewmodel.SavedAddressEvent
import com.ea.eaapp.features.address.presentation.saved_addresses.viewmodel.SavedAddressViewModel
import com.ea.eaapp.features.common.state_render.ContentScreen
import com.ea.eaapp.features.common.state_render.CustomEmptyState
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.meal.presentation.view.dialog.textStyleDialogDeleteExplain
import com.ea.eaapp.features.meal.presentation.view.dialog.textStyleDialogDeleteTitle
import kotlinx.coroutines.launch

@Composable
fun SavedAddressScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    viewModel: SavedAddressViewModel = hiltViewModel(),
    paddingValues: PaddingValues
) {
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))
    ComposableLifecycle { source, event ->
        when (event) {
            Lifecycle.Event.ON_CREATE -> {
                viewModel.onEvent(SavedAddressEvent.GetAddresses)
                Log.d("TAG", "SavedAddressScreen: onCreate")
            }
            Lifecycle.Event.ON_START -> {
                Log.d("TAG", "SavedAddressScreen: ON_START")
            }
            Lifecycle.Event.ON_RESUME -> {
                Log.d("TAG", "SavedAddressScreen: ON_RESUME")
            }
            Lifecycle.Event.ON_PAUSE -> {
                Log.d("TAG", "SavedAddressScreen: ON_PAUSE")
            }
            Lifecycle.Event.ON_STOP -> {
                Log.d("TAG", "SavedAddressScreen: ON_STOP")
            }
            Lifecycle.Event.ON_DESTROY -> {
                Log.d("TAG", "SavedAddressScreen: ON_DESTROY")
            }
        }
    }
    Content(navController, viewModel, mainViewModel, paddingValues)

}

@Composable
private fun Content(
    navController: NavController,
    viewModel: SavedAddressViewModel,
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues
) {
    if (viewModel.formState.isDialogOpen) {
        DeleteAddressDialog(
            setShowDialog = { viewModel.formState.isDialogOpen },
            returnValue = {},
            onClick1 = { viewModel.onEvent(SavedAddressEvent.DialogOpen(false)) },
            onClick2 = {},
        )
    }
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            CustomAppBarSecondFigure(
                title = stringResource(id = R.string.strSavedAddress),
                leadingOnClick = {
                    navController.popBackStack()
                },
                trailingOnClick = {
                    navController.navigate(AppScreen.NotificationsScreen.route)
                }
            )
        },
        floatingActionButton = {
            CustomFloatActionButton(
                painter = painterResource(id = R.drawable.ic_add),
                onClick = {
                    val addressId = "x"
                    navController.navigate(AppScreen.AddNewAddressScreen.route + "/${addressId}")
                },
                backgroundColor = MaterialTheme.colors.primary,
                iconColor = colorWhite
            )
        },
    ) {
        Surface(
            color = MaterialTheme.colors.background,
            modifier = Modifier
                .fillMaxSize()
                .padding(it)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                viewModel.addressesState.value.ContentScreen {
                    val addresses = if (it == null) listOf() else initList(it as List<AddressName>)
                    if (addresses.isEmpty()) {
                        CustomEmptyState(text = stringResource(id = R.string.strEmptyData))
                    } else {
                        ListContent(navController = navController, addresses, viewModel)
                    }
                }
            }
        }
    }
}

@Composable
private fun ListContent(
    navController: NavController,
    addresses: List<AddressName>,
    viewModel: SavedAddressViewModel
) {
    val addressId = AppPreferences.getCurrentAddressId()
    val position = addresses.indices.find {
        addresses[it].addressId == addressId
    } ?: 0
    val lazyColumnState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()
    LaunchedEffect(lazyColumnState) {
        coroutineScope.launch {
            lazyColumnState.animateScrollToItem(position)
        }
    }
    var items by remember {
        mutableStateOf(addresses)
    }

    LazyColumn(state = lazyColumnState) {
        item {
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
        }
        items(items.size) {
            ItemAddress(
                navController,
                items[it],
                onClick = {
                    AppPreferences.storeCurrentAddress(items[it])
                    AppPreferences.storeCurrentAddressId(items[it].addressId)
                    items = items.mapIndexed { index, item ->
                        if (it == index) {
                            item.copy(isSelected = true)
                        } else {
                            item.copy(isSelected = false)
                        }
                    }
                },
                onClickCancel = { viewModel.onEvent(SavedAddressEvent.DialogOpen(false)) },
                onClickDelete = { viewModel.onEvent(SavedAddressEvent.DialogOpen(true)) },
            )
        }
        item {
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
        }
    }
}

@Composable
private fun ItemAddress(
    navController: NavController,
    address: AddressName,
    onClickCancel: () -> Unit,
    onClickDelete: () -> Unit,
    onClick: () -> Unit,
) {
    Card(
        modifier = Modifier
            .padding(horizontal = AppMargin.dim16)
            .padding(bottom = AppMargin.dim8)
            .clip(RoundedCornerShape(AppCornerShape.corner8))
            .clickable {
                onClick()
            },
        backgroundColor = MaterialTheme.colors.surface,
        shape = RoundedCornerShape(AppCornerShape.corner8),
        border = if (address.isSelected) BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colors.primary
        ) else null
    ) {
        Column(modifier = Modifier.padding(horizontal = AppMargin.dim8)) {
            if (address.isSelected) {
                Text(
                    text = stringResource(id = R.string.strDeliveryTo),
                    style = MaterialTheme.typography.h1,
                    fontWeight = FontWeight.W500,
                    color = MaterialTheme.colors.primary,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = AppMargin.dim8),
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1
                )
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_outline_location),
                    contentDescription = "Location",
                    modifier = Modifier.size(AppSize.size15),
                    tint = MaterialTheme.colors.primary
                )
                Spacer(modifier = Modifier.padding(AppMargin.dim2))
                Text(
                    text = address.name,
                    style = MaterialTheme.typography.h2,
                    fontWeight = FontWeight.W500,
                    color = MaterialTheme.colors.onBackground,
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1,
                    modifier = Modifier.padding(vertical = AppMargin.dim16)
                )
                Spacer(modifier = Modifier.padding(AppMargin.dim2))
                Text(
                    text = "Hay Street, Perth",
                    style = MaterialTheme.typography.h2,
                    fontWeight = FontWeight.W500,
                    color = MaterialTheme.colors.onBackground.copy(alpha = 0.5f),
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1,
                    modifier = Modifier.padding(vertical = AppMargin.dim16)
                )
                Spacer(modifier = Modifier.weight(1.0f))
                IconButton(
                    onClick = {
                        navController.navigate(AppScreen.AddNewAddressScreen.route + "/${address.addressId}")
                    },
                    modifier = Modifier
                        .size(AppSize.size25)
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_pen),
                        contentDescription = "Pen",
                        tint = MaterialTheme.colors.onBackground,
                        modifier = Modifier
                            .size(AppSize.size15)
                    )
                }
                Spacer(modifier = Modifier.padding(AppMargin.dim4))
                IconButton(
                    onClick = {
                        onClickDelete()
                    },
                    modifier = Modifier
                        .size(AppSize.size25)
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_delete),
                        contentDescription = "Delete",
                        tint = MaterialTheme.colors.onBackground,
                        modifier = Modifier
                            .size(AppSize.size15)
                    )
                }
            }
        }
    }
}

@Composable
fun DeleteAddressDialog(
    setShowDialog: (Boolean) -> Unit,
    returnValue: (Boolean) -> Unit,
    onClick1: () -> Unit,
    onClick2: () -> Unit,
) {
    Dialog(
        onDismissRequest = { setShowDialog(false) },
        properties = DialogProperties(
            dismissOnBackPress = true,
            dismissOnClickOutside = true
        )
    ) {
        Card(
            modifier = Modifier
                .wrapContentHeight()
                .fillMaxWidth(),
            elevation = AppElevation.elevation8,
            backgroundColor = MaterialTheme.colors.surface,
            shape = RoundedCornerShape(AppCornerShape.corner8)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(AppMargin.dim12)
            ) {

                Spacer(modifier = Modifier.padding(AppMargin.dim8))
                Text(
                    text = stringResource(id = R.string.strDeleteItem),
                    modifier = Modifier.fillMaxWidth(),
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1,
                    color = MaterialTheme.colors.onBackground,
                    style = textStyleDialogDeleteTitle
                )

                Spacer(modifier = Modifier.padding(AppMargin.dim4))

                Text(
                    text = stringResource(id = R.string.strAreYouSureYouWantToDeleteThisItemFromYourAddresses),
                    modifier = Modifier.fillMaxWidth(),
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 2,
                    color = colorSilver,
                    style = textStyleDialogDeleteExplain
                )

                Spacer(modifier = Modifier.padding(AppMargin.dim4))
                CustomTwoButtonSmall(
                    onClick1 = { onClick1() },
                    onClick2 = { onClick2() },
                    text1 = stringResource(id = R.string.strCancel),
                    text2 = stringResource(id = R.string.strDelete)
                )
            }
        }

    }
}

private fun initList(addresses: List<AddressName>): List<AddressName> {
    val address = AppPreferences.getCurrentAddress()
    val addressId = AppPreferences.getCurrentAddressId()
    return addresses.mapIndexed { index, item ->
        if (address == null) {
            AppPreferences.storeCurrentAddress(item)
            AppPreferences.storeCurrentAddressId(item.addressId)
            item.copy(isSelected = index == 0)
        } else {
            item.copy(isSelected = item.addressId == addressId)
        }
    }
}