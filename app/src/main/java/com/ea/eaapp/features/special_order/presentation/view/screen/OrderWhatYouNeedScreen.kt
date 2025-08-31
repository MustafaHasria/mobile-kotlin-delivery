package com.ea.eaapp.features.special_order.presentation.view.screen

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.component.appbar.CustomAppBarWithoutBackground
import com.ea.eaapp.core.component.button.rectangle.CustomRectangleButton
import com.ea.eaapp.core.component.button.toggle.CustomToggleButtonRow
import com.ea.eaapp.core.component.card.CustomCardTextAndIcon
import com.ea.eaapp.core.component.expanded.CustomExpandableCard1
import com.ea.eaapp.core.component.textfield.CustomTextFieldApp
import com.ea.eaapp.core.functions.shareWith
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.*
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.payment.presentation.view.screen.payments
import com.ea.eaapp.features.special_order.presentation.viewmodel.WhatYouNeedViewModel

@Composable
fun WhatYouNeedScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    viewModel: WhatYouNeedViewModel = hiltViewModel(),
    paddingValues: PaddingValues
) {
    val scrollState = rememberLazyListState()
    Content(navController, viewModel, paddingValues, scrollState)
}

@Composable
private fun Content(
    navController: NavController,
    viewModel: WhatYouNeedViewModel,
    paddingValues: PaddingValues,
    scrollState: LazyListState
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
            AppBar(navController)
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
            ) {


                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                if (viewModel.toggleButton.value == 1) {

                    // region Type Store Name
                    TitleRow(title = stringResource(id = R.string.strStoreName))

                    Spacer(modifier = Modifier.padding(AppMargin.dim4))

                    CustomTextFieldApp(
                        placeholder = stringResource(id = R.string.strTypeStoreName),
                        isText = true,
                        isDone = false
                    )

                    //endregion

                    //region Add Order Details

                    Spacer(modifier = Modifier.padding(AppMargin.dim8))

                    TitleRow(title = stringResource(id = R.string.strAddOrderDetails))

                    Spacer(modifier = Modifier.padding(AppMargin.dim4))

                    CustomTextFieldApp(
                        placeholder = stringResource(id = R.string.strTypeStoreName),
                        isText = true,
                        isDone = false
                    )

                    Spacer(modifier = Modifier.padding(AppMargin.dim4))

                    //endregion

                    Spacer(modifier = Modifier.padding(AppMargin.dim8))
                }

                //region Sender location

                TitleRow(stringResource(id = R.string.strSenderLocation))

                Spacer(modifier = Modifier.padding(AppMargin.dim4))

                CustomCardTextAndIcon(
                    text = "0-2880 Nulla St, Frederick Nebraska 2",
                    painter = painterResource(id = R.drawable.ic_edit)
                )

                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                TitleRow(stringResource(id = R.string.strDeliveryLocation))

                Spacer(modifier = Modifier.padding(AppMargin.dim4))

                CustomCardTextAndIcon(
                    text = "0-2880 Nulla St, Frederick Nebraska 2",
                    painter = painterResource(id = R.drawable.ic_edit)
                )

                //endregion

                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                //region Add Note

                CustomExpandableCard1(
                    title = {
                        Text(
                            text = stringResource(id = R.string.strAddNotesForYourOrders),
                            color = MaterialTheme.colors.onBackground,
                            maxLines = 1,
                            style = MaterialTheme.typography.subtitle2,
                            modifier = Modifier.weight(1.0f),
                            overflow = TextOverflow.Ellipsis
                        )
                    },
                    body = {
                        CustomTextFieldApp(
                            placeholder = stringResource(id = R.string.strTypeYourNotesHere),
                            isText = true,
                            isDone = false
                        )
                    }
                )

                //endregion

                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                //region Payment Way

                ChoosePaymentWay(viewModel)

                //endregion

                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                //region Coupon Code

                CustomExpandableCard1(
                    title = {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1.0f)
                        ) {
                            Text(
                                text = stringResource(id = R.string.strCouponCode),
                                color = MaterialTheme.colors.onBackground,
                                maxLines = 1,
                                style = MaterialTheme.typography.subtitle2,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(modifier = Modifier.padding(AppMargin.dim2))
                            Icon(
                                painter = painterResource(id = R.drawable.ic_info),
                                contentDescription = null,
                                modifier = Modifier.size(AppSize.size15),
                                tint = MaterialTheme.colors.primary
                            )
                        }

                    },
                    body = {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = AppMargin.dim16)
                        ) {
                            Box(modifier = Modifier.weight(1.0f)) {
                                CustomTextFieldApp(
                                    placeholder = stringResource(id = R.string.strCouponCode),
                                    padding = 0.dp,
                                    isText = true,
                                    isDone = false
                                )
                            }
                            Spacer(modifier = Modifier.padding(AppMargin.dim4))
                            Button(
                                onClick = { },
                                colors = ButtonDefaults.buttonColors(
                                    backgroundColor = MaterialTheme.colors.primary
                                ),
                                shape = RoundedCornerShape(AppCornerShape.corner8),
                                modifier = Modifier
                                    .wrapContentWidth()
                                    .height(AppSize.size48)
                            ) {
                                Text(
                                    text = stringResource(id = R.string.strApply),
                                    color = colorWhite,
                                    style = MaterialTheme.typography.caption
                                )
                            }
                        }

                    }
                )

                //endregion

                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                //region Delivery Cost

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(horizontal = AppMargin.dim16)
                ) {
                    Text(
                        text = stringResource(id = R.string.strDeliveryCost),
                        style = MaterialTheme.typography.subtitle2,
                        color = MaterialTheme.colors.onBackground,
                        overflow = TextOverflow.Ellipsis,
                        maxLines = 1
                    )

                    Spacer(modifier = Modifier.padding(AppMargin.dim4))

                    Text(
                        text = "(05.0$)",
                        style = MaterialTheme.typography.subtitle2,
                        color = MaterialTheme.colors.primary,
                        overflow = TextOverflow.Ellipsis,
                        maxLines = 1
                    )
                }

                //endregion

                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                //region Button

                CustomRectangleButton(
                    onClick = {
                        navController.navigate(AppScreen.ReceivedOffersScreen.route)
                    },
                    text = stringResource(id = R.string.strConfirm),
                    withElevation = false
                )

                //endregion

                Spacer(modifier = Modifier.padding(AppMargin.dim8))
            }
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

@Composable
private fun TitleRow(title: String) {
    Text(
        text = title,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = AppMargin.dim16),
        color = MaterialTheme.colors.onBackground,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        style = MaterialTheme.typography.subtitle2
    )
}

@OptIn(ExperimentalMaterialApi::class)
@Composable
private fun ChoosePaymentWay(viewModel: WhatYouNeedViewModel) {
    TitleRow(
        title = stringResource(id = R.string.strChoosePaymentWay),
    )
    Spacer(modifier = Modifier.padding(AppMargin.dim4))
    ItemPaymentType(
        payments[0].name,
        0,
        viewModel,
    )
    Spacer(modifier = Modifier.padding(AppMargin.dim8))
    ItemPaymentType(
        payments[1].name,
        1,
        viewModel
    )
    Spacer(modifier = Modifier.padding(AppMargin.dim8))
    CompositionLocalProvider(LocalMinimumTouchTargetEnforcement provides false) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = AppMargin.dim16)
        ) {
            Checkbox(
                checked = viewModel.isCheck.value,
                onCheckedChange = {
                    viewModel.isCheck.value = !(viewModel.isCheck.value)
                },
                colors = CheckboxDefaults.colors(
                    checkedColor = MaterialTheme.colors.primary,
                    uncheckedColor = MaterialTheme.colors.primary
                )
            )
            Spacer(modifier = Modifier.padding(AppMargin.dim2))
            Text(
                text = stringResource(id = R.string.strPaymentWhenReceiving),
                color = MaterialTheme.colors.onBackground,
                style = MaterialTheme.typography.body1,
                modifier = Modifier.fillMaxSize(),
                overflow = TextOverflow.Ellipsis
            )
        }

    }
}

@Composable
private fun ItemPaymentType(
    title: String,
    type: Int,
    viewModel: WhatYouNeedViewModel,
) {
    Button(
        onClick = {
            if (type == 0) {
                viewModel.cach.value = true
                viewModel.electronicPayment.value = false
            } else {
                viewModel.cach.value = false
                viewModel.electronicPayment.value = true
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
                style = MaterialTheme.typography.body1,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                textAlign = TextAlign.Start
            )
        }

    }
}