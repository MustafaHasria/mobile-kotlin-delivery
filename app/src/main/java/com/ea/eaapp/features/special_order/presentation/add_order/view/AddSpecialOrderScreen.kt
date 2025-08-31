package com.ea.eaapp.features.special_order.presentation.add_order.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.component.CustomCardFiledWithTitle
import com.ea.eaapp.core.component.appbar.CustomAppBarWithoutBackground
import com.ea.eaapp.core.component.button.toggle.CustomToggleButtonRow
import com.ea.eaapp.core.component.divider.CustomDivider
import com.ea.eaapp.core.component.expanded.CustomExpandedCard
import com.ea.eaapp.core.component.textfield.CustomTextFieldApp
import com.ea.eaapp.core.functions.shareWith
import com.ea.eaapp.core.theme.AppCornerShape
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.special_order.presentation.add_order.viewmodel.AddSpecialOrderEvent
import com.ea.eaapp.features.special_order.presentation.add_order.viewmodel.AddSpecialOrderViewModel

@Composable
fun AddSpecialOrderScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    viewModel: AddSpecialOrderViewModel = hiltViewModel(),
    paddingValues: PaddingValues
) {
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))
    Content(navController = navController, viewModel = viewModel)
}

@Composable
private fun Content(
    navController: NavController,
    viewModel: AddSpecialOrderViewModel
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colors.background
    ) {
        Column(modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
        ) {

            //region AppBar

            AppBar(navController)

            //endregion

            //region Toggle Button

            Spacer(modifier = Modifier.padding(AppMargin.dim8))

            CustomToggleButtonRow(
                viewModel.formState.toggleState,
                onClickOne = {
                    viewModel.onEvent(AddSpecialOrderEvent.ToggleChange(0))
                },
                onClickTwo = {
                    viewModel.onEvent(AddSpecialOrderEvent.ToggleChange(1))
                },
                textOne = stringResource(id = R.string.strSpecialOrder),
                textTwo = stringResource(id = R.string.strPackageDelivery)
            )

            Spacer(modifier = Modifier.padding(AppMargin.dim8))

            //endregion

            PackageDelivery(navController, viewModel)
        }
    }
}

@Composable
private fun AppBar(navController: NavController) {
    val context = LocalContext.current
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(AppSize.size250),
        shape = RoundedCornerShape(
            bottomStart = AppCornerShape.corner8,
            bottomEnd = AppCornerShape.corner8
        )
    ) {
        Image(
            painter = painterResource(id = R.drawable.img_test),
            contentDescription = null,
            modifier = Modifier.fillMaxWidth(),
            contentScale = ContentScale.Crop
        )
        Box(modifier = Modifier.fillMaxSize()) {
            CustomAppBarWithoutBackground(
                leadingPainter = painterResource(id = R.drawable.ic_back),
                trailingIconPainter = painterResource(id = R.drawable.ic_share),
                leadingOnClick = {
                    navController.popBackStack()
                },
                trailingOnClick = {
                    shareWith(context, "Message")
                }
            )
        }
    }
}

@OptIn(ExperimentalMaterialApi::class)
@Composable
private fun PackageDelivery(
    navController: NavController,
    viewModel: AddSpecialOrderViewModel
) {
    Column {

        //region Sender Location

        CustomCardFiledWithTitle(
            isError = false,
            text = "",
            placeholder = stringResource(id = R.string.strSenderLocation),
            onClick = {},
            trailingIcon = {
                IconButton(
                    onClick = { }
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_pen),
                        contentDescription = null,
                        modifier = Modifier.size(AppSize.size15),
                        tint = MaterialTheme.colors.primary
                    )
                }
            }
        )

        //endregion

        //region Delivery Location

        CustomCardFiledWithTitle(
            isError = false,
            text = "",
            placeholder = stringResource(id = R.string.strDeliveryLocation),
            onClick = {},
            trailingIcon = {
                IconButton(
                    onClick = { }
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_pen),
                        contentDescription = null,
                        modifier = Modifier.size(AppSize.size15),
                        tint = MaterialTheme.colors.primary
                    )
                }
            }
        )

        //endregion

        CustomDivider()

        //region Add Note

        Spacer(modifier = Modifier.padding(AppMargin.dim8))

        CustomExpandedCard(
            title = stringResource(id = R.string.strAddNotesForYourOrders),
            icon = {
                CompositionLocalProvider(LocalMinimumTouchTargetEnforcement provides false) {
                    IconButton(onClick = {

                    }) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_show_more),
                            contentDescription = null,
                            modifier = Modifier.size(AppSize.size15),
                            tint = MaterialTheme.colors.primary
                        )
                    }
                }
            } ,
            isExpanded = false,
            body = {
                CustomTextFieldApp(
                    placeholder = stringResource(id = R.string.strAddNotesForYourOrders),
                    onValueChange = {
//                        viewModel.onEvent(SignInEvent.EmailChanged(it))
                    },
                    text = "",
                    padding = AppMargin.dim16,
                    isText = true,
                    isDone = false,
                    singleLine = true,
//                    isError = viewModel.formState.emailError != null,
//                    errorMessage = viewModel.formState.emailError,
                )
            }
        )

        Spacer(modifier = Modifier.padding(AppMargin.dim8))

        //endregion

        CustomDivider()
    }
}
