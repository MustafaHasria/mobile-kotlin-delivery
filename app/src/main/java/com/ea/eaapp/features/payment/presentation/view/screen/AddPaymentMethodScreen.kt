package com.ea.eaapp.features.payment.presentation.view.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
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
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.payment.presentation.composable.style.textStyleAddPaymentExplain
import com.ea.eaapp.features.payment.presentation.composable.style.textStyleChoosePaymentSubtitle
import com.ea.eaapp.features.payment.presentation.viewmodel.PaymentViewModel

@Composable
fun AddPaymentMethodScreen(
    navController: NavController,
    viewModel: PaymentViewModel = hiltViewModel(),
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues
) {
    Content(navController, viewModel, paddingValues)
}

@Composable
private fun Content(
    navController: NavController,
    viewModel: PaymentViewModel,
    paddingValues: PaddingValues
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
            //region AppBar

            CustomAppBarSecondFigure(
                title = stringResource(id = R.string.strAddPaymentMethod),
                leadingOnClick = {
                    navController.popBackStack()
                },
                trailingOnClick = {
                    navController.navigate(AppScreen.NotificationsScreen.route)
                }
            )
            //endregion

            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
            ) {

                //region Explain Text

                Text(
                    text = stringResource(id = R.string.strAddPaymentExplain),
                    style = textStyleAddPaymentExplain,
                    color = Color(0XFF868686),
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(AppMargin.dim28)
                )

                //endregion

                //region Card Name

                CardName()

                //endregion

                //region Card Number

                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                CardNumber()

                //endregion

                //region Cvc & Date

                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                DateAndCvc()

                //endregion

                //region Save For Next Payment

                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                CustomCheckBox(viewModel)

                //endregion

                //region Buttons

                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                CustomRectangleButton(
                    onClick = {
                        navController.popBackStack()
                    },
                    text = stringResource(id = R.string.strAddCard),
                )

                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                //endregion
            }

        }
    }
}

@Composable
private fun CardName() {
    CustomTextFieldApp(
        placeholder = stringResource(id = R.string.strEnterNameOnCard),
        isText = true,
        isDone = false,
//        trailingIcon = {
//            IconButton(
//                onClick = { },
//                modifier = Modifier.size(AppSize.size25)
//            ) {
//                Icon(
//                    painter = painterResource(id = R.drawable.ic_camera),
//                    contentDescription = "",
//                    tint = MaterialTheme.colors.primary,
//                    modifier = Modifier.size(AppSize.size20)
//                )
//            }
//        }
    )
}

@Composable
private fun CardNumber() {
    CustomTextFieldApp(
        placeholder = stringResource(id = R.string.strEnterCardNumber),
        isNumber = true,
        isDone = false
    )
}

@Composable
private fun DateAndCvc() {
    Row {
        Box(
            modifier = Modifier
                .weight(1.0f)
                .padding(start = AppMargin.dim16)
        ) {
            CustomTextFieldApp(
                stringResource(id = R.string.strPatterDate),
                padding = 0.dp,
                isNumber = true,
                isDone = false
            )
        }
        Spacer(modifier = Modifier.padding(AppMargin.dim4))
        Box(
            modifier = Modifier
                .weight(1.0f)
                .padding(end = AppMargin.dim16)
        ) {
            CustomTextFieldApp(
                stringResource(id = R.string.strCvc),
                padding = 0.dp,
                isNumber = true,
                isDone = true,
//                trailingIcon = {
//                    IconButton(
//                        onClick = { },
//                        modifier = Modifier.size(AppSize.size25)
//                    ) {
//                        Icon(
//                            painter = painterResource(id = R.drawable.ic_info),
//                            contentDescription = "",
//                            tint = MaterialTheme.colors.primary,
//                            modifier = Modifier.size(AppSize.size20)
//                        )
//                    }
//                }
            )
        }
    }
}

@Composable
private fun CustomCheckBox(viewModel: PaymentViewModel) {
    Box(
        modifier = Modifier.padding(horizontal = AppMargin.dim16)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.absoluteOffset((-12).dp, 0.dp),
        ) {
            Checkbox(
                checked = viewModel.isSaveForNextPayment.value,
                onCheckedChange = {
                    viewModel.isSaveForNextPayment.value = !(viewModel.isSaveForNextPayment.value)
                },
                colors = CheckboxDefaults.colors(
                    checkedColor = MaterialTheme.colors.primary,
                    uncheckedColor = MaterialTheme.colors.primary
                )
            )
            Text(
                text = stringResource(id = R.string.strSaveForNextPayments),
                style = textStyleChoosePaymentSubtitle,
                color = MaterialTheme.colors.onBackground,
                modifier = Modifier.fillMaxSize(),
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}