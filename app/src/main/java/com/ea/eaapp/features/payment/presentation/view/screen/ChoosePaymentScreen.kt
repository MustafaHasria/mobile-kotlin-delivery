@file:OptIn(ExperimentalMaterialApi::class)

package com.ea.eaapp.features.payment.presentation.view.screen

import androidx.compose.foundation.*
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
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
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.component.appbar.CustomAppBarSecondFigure
import com.ea.eaapp.core.component.button.rectangle.CustomRectangleButton
import com.ea.eaapp.core.component.textfield.CustomTextFieldApp
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.*
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.payment.presentation.composable.style.*
import com.ea.eaapp.features.payment.presentation.viewmodel.PaymentViewModel
import com.skydoves.orchestra.spinner.Spinner
import com.skydoves.orchestra.spinner.SpinnerProperties
import kotlinx.coroutines.CoroutineScope

@Composable
fun ChoosePaymentScreen(
    navController: NavController,
    viewModel: PaymentViewModel = hiltViewModel(),
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
    sheetState: ModalBottomSheetState,
    scope: CoroutineScope

) {
    Content(navController, viewModel, paddingValues, sheetState, scope)
}

@Composable
private fun Content(
    navController: NavController,
    viewModel: PaymentViewModel,
    paddingValues: PaddingValues,
    sheetState: ModalBottomSheetState,
    scope: CoroutineScope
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
                title = stringResource(id = R.string.strChoosePayment),
                leadingOnClick = {
                    navController.popBackStack()
                },
                trailingOnClick = {
                    navController.navigate(AppScreen.NotificationsScreen.route)
                },
            )
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .fillMaxSize()
            ) {

                // region Choose Gender

                Spacer(modifier = Modifier.padding(AppMargin.dim16))

                SubTitle(
                    title = stringResource(id = R.string.strChooseDriverGender),
                    withIcon = true
                )

                DropDownMenu(genders)

                //endregion

                //region Choose Payment

                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                SubTitle(
                    title = stringResource(id = R.string.strChoosePaymentWay),
                    withIcon = false
                )
                ItemPaymentType(
                    payments[0].name,
                    0,
                    viewModel,
                    sheetState = sheetState,
                    scope = scope,
                    navController
                )
                Spacer(modifier = Modifier.padding(AppMargin.dim4))
                ItemPaymentType(
                    payments[1].name,
                    1,
                    viewModel,
                    sheetState = sheetState,
                    scope = scope,
                    navController
                )

                //endregion

                //region Available Balance

                Spacer(modifier = Modifier.padding(AppMargin.dim8))
                Box(
                    modifier = Modifier
                        .background(color = Color(0XFF1A676767))
                        .height(1.dp)
                        .fillMaxWidth()
                )

                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                AvailableBalance(viewModel)

                Box(
                    modifier = Modifier
                        .background(color = Color(0XFF1A676767))
                        .height(1.dp)
                        .fillMaxWidth()
                )

                //endregion

                //region Coupon Code

                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                SubTitle(
                    title = stringResource(id = R.string.strCouponCode),
                    withIcon = true
                )

                CouponCode()

                //endregion

                //region Phone Number

                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                Box(
                    modifier = Modifier
                        .background(color = Color(0XFF1A676767))
                        .height(1.dp)
                        .fillMaxWidth()
                )

                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                SubTitle(
                    title = stringResource(id = R.string.strPhoneNumber),
                    withIcon = false
                )
                PhoneNumber()

                //endregion

                //region values

                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                Box(
                    modifier = Modifier
                        .background(color = Color(0XFF1A676767))
                        .height(1.dp)
                        .fillMaxWidth()
                )

                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                Values()

                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                Box(
                    modifier = Modifier
                        .background(color = Color(0XFF1A676767))
                        .height(1.dp)
                        .fillMaxWidth()
                )

                //endregion

                //region Button

                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                CustomRectangleButton(
                    onClick = {
                        navController.navigate(AppScreen.HomeScreen.route)
                    },
                    text = stringResource(id = R.string.strPay),
                    withElevation = false
                )

                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                //endregion

            }
        }
    }
}

@Composable
private fun SubTitle(
    title: String,
    withIcon: Boolean
) {
    Row(
        modifier = Modifier.padding(bottom = AppMargin.dim8),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start
    ) {
        Text(
            text = title,
            style = textStyleChoosePaymentSubtitle,
            modifier = Modifier.padding(
                start = AppMargin.dim16,
                end = AppMargin.dim8
            ),
            color = MaterialTheme.colors.onBackground
        )
        if (withIcon) {
            Icon(
                painter = painterResource(id = R.drawable.ic_info),
                contentDescription = "Info",
                tint = MaterialTheme.colors.primary,
                modifier = Modifier.size(AppSize.size20)
            )
        }

    }
}

@Composable
private fun DropDownMenu(genders: List<String>) {
    var specimenText by remember { mutableStateOf(genders[0]) }
    Card(
        shape = RoundedCornerShape(AppCornerShape.corner8),
        backgroundColor = MaterialTheme.colors.surface,
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                start = AppMargin.dim16,
                end = AppMargin.dim16
            )
            .height(AppSize.size50)
            .clip(RoundedCornerShape(AppCornerShape.corner8))
    ) {
        Box {
            Spinner(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        shape = RoundedCornerShape(AppCornerShape.corner8),
                        color = MaterialTheme.colors.surface
                    ),
                itemList = genders,
                style = MaterialTheme.typography.body2,
                properties = SpinnerProperties(
                    color = colorBlack,
                    textAlign = TextAlign.Start,
                    dividerColor = Color.Gray,
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1,
                    spinnerPadding = 16.dp,
                    spinnerBackgroundColor = colorWhite,
                ),
                onSpinnerItemSelected = { index, item ->
                    specimenText = item
                }
            )
            Row(
                modifier = Modifier.fillMaxSize(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start
            ) {
                Spacer(modifier = Modifier.padding(AppMargin.dim4))
                Text(
                    text = specimenText,
                    color = colorBlack,
                )
                Spacer(modifier = Modifier.weight(1.0f))
                Icon(
                    painter = painterResource(id = R.drawable.ic_back),
                    contentDescription = "",
                    modifier = Modifier
                        .size(AppSize.size20)
                        .graphicsLayer {
                            rotationZ = -90f
                        }
                        .padding(AppMargin.dim4),
                    tint = MaterialTheme.colors.primary
                )
                Spacer(modifier = Modifier.padding(AppMargin.dim4))
            }


        }
    }

}

@Composable
private fun ItemPaymentType(
    title: String,
    type: Int,
    viewModel: PaymentViewModel,
    sheetState: ModalBottomSheetState,
    scope: CoroutineScope,
    navaController: NavController
) {
    Button(
        onClick = {
            if (type == 0) {
                viewModel.cach.value = true
                viewModel.electronicPayment.value = false
            } else {
                viewModel.cach.value = false
                viewModel.electronicPayment.value = true
                navaController.navigate(AppScreen.AddPaymentMethodScreen.route)
//                scope.launch {
//                    sheetState.show()
//                }
            }
        },
        shape = RoundedCornerShape(AppCornerShape.corner8),
        colors = ButtonDefaults.buttonColors(
            backgroundColor = MaterialTheme.colors.surface
        ),
        elevation = ButtonDefaults.elevation(
            defaultElevation = 0.dp
        ),
        border = BorderStroke(
            width = 1.dp,
            color = if (type == 0) {
                if (viewModel.cach.value) MaterialTheme.colors.primary else MaterialTheme.colors.primary.copy(
                    alpha = 0.3f
                )
            } else {
                if (viewModel.electronicPayment.value) MaterialTheme.colors.primary else MaterialTheme.colors.primary.copy(
                    alpha = 0.3f
                )
            }
        ),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = AppMargin.dim16)
            .height(AppSize.size50)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter =
                if (type == 0) {
                    if (viewModel.cach.value)
                        painterResource(id = R.drawable.ic_check_box)
                    else
                        painterResource(id = R.drawable.ic_un_check_box)
                } else {
                    if (viewModel.electronicPayment.value)
                        painterResource(id = R.drawable.ic_check_box)
                    else
                        painterResource(id = R.drawable.ic_un_check_box)
                },
                contentDescription = "CheckBox",
                tint = MaterialTheme.colors.primary,
                modifier = Modifier.size(AppSize.size25)
            )
            Text(
                text = title,
                color =
                if (type == 0) {
                    if (viewModel.cach.value) MaterialTheme.colors.primary else MaterialTheme.colors.onBackground
                } else {
                    if (viewModel.electronicPayment.value) MaterialTheme.colors.primary else MaterialTheme.colors.onBackground
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(AppMargin.dim8),
                style = textStyleChoosePaymentItemName,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                textAlign = TextAlign.Start
            )
        }

    }
}

@Composable
private fun AvailableBalance(viewModel: PaymentViewModel) {
    Column(modifier = Modifier.padding(horizontal = AppMargin.dim16)) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = stringResource(id = R.string.strAvailableBalance),
                style = textStyleChoosePaymentSubtitle,
                modifier = Modifier
                    .fillMaxSize()
                    .weight(1.0f),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                color = MaterialTheme.colors.onBackground
            )
            Text(
                modifier = Modifier.padding(horizontal = AppMargin.dim16),
                text = "$08.00",
                style = textStyleChoosePaymentSubtitle,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                color = MaterialTheme.colors.primary
            )
        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.absoluteOffset((-12).dp, 0.dp),
        ) {
            Checkbox(
                checked = viewModel.isUseInOrder.value,
                onCheckedChange = {
                    viewModel.isUseInOrder.value = !(viewModel.isUseInOrder.value)
                },
                colors = CheckboxDefaults.colors(
                    checkedColor = MaterialTheme.colors.primary,
                    uncheckedColor = MaterialTheme.colors.primary
                )
            )
            Text(
                text = stringResource(id = R.string.strUseInThisOrder),
                style = textStyleChoosePaymentSubtitle,
                color = MaterialTheme.colors.onBackground,
                modifier = Modifier.fillMaxSize(),
                overflow = TextOverflow.Ellipsis,

                )
        }
    }

}

@Composable
private fun CouponCode() {
    var value by remember {
        mutableStateOf("")
    }
    val interactionSource = remember { MutableInteractionSource() }
    val isFocused by interactionSource.collectIsFocusedAsState()
    val focusRequester = remember {
        FocusRequester()
    }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = AppMargin.dim16),
        verticalAlignment = Alignment.CenterVertically
    ) {
        TextField(
            value = value,
            onValueChange = {
                value = it
            },
            interactionSource = interactionSource,
            placeholder = {
                Text(
                    text = stringResource(id = R.string.strCouponCode),
                    style = TextStyle(
                        fontWeight = FontWeight.W400,
                        fontSize = AppText.dim12,
                        fontFamily = fontPoppins,
                        fontStyle = FontStyle.Normal,
                        color = MaterialTheme.colors.onBackground
                    ),
                )
            },
            singleLine = true,
            textStyle = MaterialTheme.typography.h5,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Next
            ),
            colors = TextFieldDefaults.textFieldColors(
                backgroundColor = MaterialTheme.colors.surface,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            ),
            shape = RoundedCornerShape(AppCornerShape.corner8),
            modifier = if (isFocused) {
                Modifier
                    .border(
                        width = 1.dp,
                        shape = RoundedCornerShape(AppCornerShape.corner8),
                        color = MaterialTheme.colors.primary
                    )
                    .weight(0.75f)
                    .height(AppSize.size50)
                    .focusRequester(focusRequester)
            } else {
                Modifier
                    .border(
                        width = 1.dp,
                        shape = RoundedCornerShape(AppCornerShape.corner8),
                        color = MaterialTheme.colors.primary.copy(alpha = 0.3f)
                    )
                    .weight(0.75f)
                    .height(AppSize.size50)
                    .focusRequester(focusRequester)
            }
        )
        Spacer(modifier = Modifier.padding(AppMargin.dim4))
        Box(
            modifier = Modifier
                .weight(0.25f)
        ) {
            CustomRectangleButton(
                onClick = { },
                text = stringResource(id = R.string.strApply),
                padding = 0.dp,
                withElevation = false
            )
        }

    }
}

@Composable
private fun PhoneNumber() {
    CustomTextFieldApp(
        placeholder = stringResource(id = R.string.strPhoneNumber),
        isPhone = true,
        isDone = true,
        leadingIcon = {
            Icon(
                painter = painterResource(id = R.drawable.ic_phone),
                contentDescription = "Phone",
                modifier = Modifier.size(AppSize.size15),
                tint = MaterialTheme.colors.primary
            )
        }
    )
}

@Composable
private fun Values() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = AppMargin.dim16)
    ) {
        ItemValue(
            stringResource(id = R.string.strSubtotal),
            price = "10.2$",
            placeholder = "(3 Meals)",
            withPlaceholder = true
        )

        Spacer(modifier = Modifier.padding(AppMargin.dim4))

        ItemValue(
            stringResource(id = R.string.strDelivery),
            price = "10.2$",
            withIcon = true
        )

        Spacer(modifier = Modifier.padding(AppMargin.dim4))

        ItemValue(
            stringResource(id = R.string.strServiceTax),
            price = "10.2$",
            withIcon = true
        )

        Spacer(modifier = Modifier.padding(AppMargin.dim4))

        ItemValue(
            stringResource(id = R.string.strDigitalTax),
            price = "10.2$",
            withIcon = true
        )

        Spacer(modifier = Modifier.padding(AppMargin.dim4))

        ItemValue(
            stringResource(id = R.string.strBalanceDiscount),
            price = "10.2$",
            withIcon = true
        )

        Spacer(modifier = Modifier.padding(AppMargin.dim4))

        ItemValue(
            stringResource(id = R.string.strTotal),
            price = "10.2$",
        )
    }
}

@Composable
private fun ItemValue(
    name: String,
    price: String,
    placeholder: String = "",
    withIcon: Boolean = false,
    withPlaceholder: Boolean = false
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = name,
            color = MaterialTheme.colors.onBackground,
            style = textStyleChoosePaymentValuesName,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )

        if (withIcon) {
            Row {
                Spacer(modifier = Modifier.padding(AppMargin.dim2))
                Icon(
                    painter = painterResource(id = R.drawable.ic_info),
                    contentDescription = "Info",
                    tint = MaterialTheme.colors.primary,
                    modifier = Modifier.size(AppSize.size15)
                )
            }
        }

        if (withPlaceholder) {
            Row {
                Spacer(modifier = Modifier.padding(AppMargin.dim2))
                Text(
                    text = placeholder,
                    color = MaterialTheme.colors.onBackground,
                    style = textStyleChoosePaymentValuesPlaceholder,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
        Spacer(modifier = Modifier.weight(1.0f))

        Text(
            text = price,
            color = MaterialTheme.colors.onBackground,
            style = textStyleChoosePaymentValuesPrice,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }

}


//region todo remove it when connect api
data class Payment(
    val name: String,
    val isSelected: Boolean
)

val payments = listOf(
    Payment("Cash", false),
    Payment("Electronic payment", false),
)

val genders = listOf("Male", "Female")
//endregion

/*

@Composable
fun dropDownMenu(specimens: List<String>) {
    var specimenText by remember { mutableStateOf("Specimen Collection") }
    var expanded by remember { mutableStateOf(false) }
    var rowSize by remember { mutableStateOf(Size.Zero) }
    Card(
        shape = RoundedCornerShape(AppCornerShape.corner8),
        backgroundColor = colorWhite,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = AppMargin.dim16, vertical = AppMargin.dim8)
            .height(AppSize.size50)
            .clip(RoundedCornerShape(AppCornerShape.corner8))
            .clickable {
                expanded = !expanded
            }
            .onGloballyPositioned { layoutCoordinates ->
                rowSize = layoutCoordinates.size.toSize()
            }
    ) {
        Box(modifier = Modifier.padding(horizontal = AppMargin.dim16)) {
            Row(
                modifier = Modifier.fillMaxSize(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start
            ) {
                Spacer(modifier = Modifier.padding(AppMargin.dim4))
                Text(
                    text = specimenText,
                    color = colorBlack,
                    style = textStyleMealItemExpandedCards
                )
                Spacer(modifier = Modifier.weight(1.0f))
                Icon(
                    painter = painterResource(id = R.drawable.ic_back),
                    contentDescription = "",
                    modifier = Modifier
                        .size(AppSize.size20)
                        .graphicsLayer {
                            rotationZ = -90f
                        }
                        .padding(AppMargin.dim4),
                    tint = MaterialTheme.colors.primary
                )
                Spacer(modifier = Modifier.padding(AppMargin.dim4))
            }

            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
                modifier = Modifier.fillMaxWidth()
            ) {
                specimens.forEach { specimen ->
                    DropdownMenuItem(
                        modifier = Modifier.fillMaxWidth(),
                        onClick = {
                            expanded = false
                            specimenText = specimen
                        }
                    ) {
                        Text(text = specimen)
                    }
                }
            }
        }

    }
}


 */


