package com.ea.eaapp.features.profile.presentation.balance.view

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.component.ComposableLifecycle
import com.ea.eaapp.core.component.appbar.CustomAppBarSecondFigure
import com.ea.eaapp.core.component.button.toggle.CustomToggleButtonRow
import com.ea.eaapp.core.component.button.withtext.CustomButtonWithEndText
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.*
import com.ea.eaapp.features.common.state_render.ContentScreen
import com.ea.eaapp.features.common.state_render.CustomEmptyState
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.profile.domain.model.BalanceProcess
import com.ea.eaapp.features.profile.domain.model.LoyaltyPoint
import com.ea.eaapp.features.profile.domain.model.LoyaltyPointProcess
import com.ea.eaapp.features.profile.domain.model.Transaction
import com.ea.eaapp.features.profile.presentation.balance.viewmodel.BalanceInformationEvent
import com.ea.eaapp.features.profile.presentation.balance.viewmodel.BalanceViewModel
import com.ea.eaapp.features.profile.presentation.component.item.ItemTransaction
import com.ea.eaapp.features.profile.presentation.component.item.ItemTransactionLoyaltyPoint

@Composable
fun BalanceScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    viewModel: BalanceViewModel = hiltViewModel(),
    paddingValues: PaddingValues,
) {
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))

    ComposableLifecycle { source, event ->
        when (event) {
            Lifecycle.Event.ON_CREATE -> {
                viewModel.onEvent(BalanceInformationEvent.GetBalanceInformation)
                viewModel.onEvent(BalanceInformationEvent.GetLoyaltyPoint)
            }
            Lifecycle.Event.ON_START -> {
            }
            Lifecycle.Event.ON_RESUME -> {
            }
            Lifecycle.Event.ON_PAUSE -> {
            }
            Lifecycle.Event.ON_STOP -> {
            }
            Lifecycle.Event.ON_DESTROY -> {
            }
        }
    }


    Content(navController, viewModel, mainViewModel, paddingValues)
}


@Composable
private fun Content(
    navController: NavController,
    viewModel: BalanceViewModel,
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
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
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            //region AppBar

            CustomAppBarSecondFigure(
                title = stringResource(id = R.string.strBalanceInformation),
                leadingOnClick = {
                    navController.popBackStack()
                },
                trailingOnClick = {
                    navController.navigate(AppScreen.NotificationsScreen.route)
                }
            )
            //endregion

            Spacer(modifier = Modifier.padding(AppMargin.dim8))

            //region Toggle Button

            CustomToggleButtonRow(
                viewModel.toggleButton.value,
                onClickOne = {
                    if (viewModel.toggleButton.value != 0) {
                        viewModel.toggleButton.value = 0
                    }
                },
                onClickTwo = {
                    if (viewModel.toggleButton.value != 1) {
                        viewModel.toggleButton.value = 1
                    }
                },
                textOne = stringResource(id = R.string.strLoyaltyPoints),
                textTwo = stringResource(id = R.string.strBalance)
            )

            //endregion

            Column(
                horizontalAlignment = Alignment.CenterHorizontally

            ) {

                //region Balance

                if (viewModel.toggleButton.value == 1) {
                    viewModel.balanceState.value.ContentScreen {
                        val balanceInformation: BalanceProcess? = it as BalanceProcess?
                        if (balanceInformation != null) {
                            val credit: String = balanceInformation.balance.toString()
                            val currency: String = balanceInformation.currency
                            val transactions = balanceInformation.transactions

                            Column(
                                modifier = Modifier
                                    .verticalScroll(rememberScrollState()),
                                horizontalAlignment = Alignment.CenterHorizontally

                            ) {

                                //region Card Info

                                CardInfo(viewModel, credit, currency)

                                //endregion

                                //region Transfer points to balance

                                if (viewModel.toggleButton.value == 0) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = AppMargin.dim16)
                                            .padding(bottom = AppMargin.dim16),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        CustomButtonWithEndText(
                                            onClick = {
                                                navController.navigate(AppScreen.TransferPointsScreen.route)
                                            },
                                            painter = painterResource(id = R.drawable.ic_transaction),
                                            text = stringResource(id = R.string.strAddNewCard),
                                        )
                                    }
                                }

                                //endregion

                            }

                            //region Transaction Balance History
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(1.dp)
                                    .background(color = colorSilver)
                            )

                            TransactionHistoryTitle()


                            if (transactions.isEmpty()) {
                                CustomEmptyState(stringResource(id = R.string.strEmptyData))
                            } else {
                                ListContent(transactions, navController)

                            }

                            //endregion

                        }
                    }

                }
                //endregion

                //region Loyality Points
                else {
                    viewModel.loyaltyPointState.value.ContentScreen {
                        val loyaltyPoint: LoyaltyPoint? = it as LoyaltyPoint?
                        if (loyaltyPoint != null) {
                            val points: String = loyaltyPoint.points.toString()
                            val transactions = loyaltyPoint.loyalityProcessForUser


                            Column(
                                modifier = Modifier
                                    .verticalScroll(rememberScrollState()),
                                horizontalAlignment = Alignment.CenterHorizontally

                            ) {

                                //region Card Info

                                CardInfo(viewModel, points , "Points")

                                //endregion

                                //region Transfer points to balance

                                if (viewModel.toggleButton.value == 0) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = AppMargin.dim16)
                                            .padding(bottom = AppMargin.dim16),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        CustomButtonWithEndText(
                                            onClick = {
                                                navController.navigate(AppScreen.TransferPointsScreen.route)
                                            },
                                            painter = painterResource(id = R.drawable.ic_transaction),
                                            text = stringResource(id = R.string.strAddNewCard),
                                        )
                                    }
                                }

                                //endregion


                            }


                            //region Transaction Balance History
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(1.dp)
                                    .background(color = colorSilver)
                            )

                            TransactionHistoryTitle()


                            if (transactions.isEmpty()) {
                                CustomEmptyState(stringResource(id = R.string.strEmptyData))
                            } else {
                                ListContentLoyaltyPoint(transactions, navController)

                            }
                        }

                    //endregion

                }
                        }

                //endregion

            }
        }
    }
}

@Composable
private fun ListContent(
    transactions: List<Transaction>,
    navController: NavController,
) {
    LazyColumn {
        item {
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
        }
        items(transactions.size) {
            ItemTransaction(1, transactions[it], navController)
        }
        item {
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
        }
    }
}

@Composable
private fun ListContentLoyaltyPoint(
    transactions: List<LoyaltyPointProcess>,
    navController: NavController,
) {
    LazyColumn {
        item {
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
        }
        items(transactions.size) {
            ItemTransactionLoyaltyPoint(1, transactions[it], navController)
        }
        item {
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
        }
    }
}

@Composable
private fun CardInfo(
    viewModel: BalanceViewModel,
    credit: String,
    currency: String,
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(AppMargin.dim16),
        backgroundColor = MaterialTheme.colors.surface,
        shape = RoundedCornerShape(AppCornerShape.corner8),
        elevation = AppElevation.elevation4
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.padding(AppMargin.dim4))
            Text(
                text = if (viewModel.toggleButton.value == 0)
                    stringResource(id = R.string.strBalance)
                else
                    stringResource(id = R.string.strLoyaltyPoints),
                style = MaterialTheme.typography.h1,
                fontWeight = FontWeight.W500,
                color = colorSilver,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            if (viewModel.toggleButton.value == 0) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = credit,
                        style = TextStyle(
                            fontWeight = FontWeight.W700,
                            fontSize = AppText.dim24,
                            fontFamily = fontPoppins,
                            fontStyle = FontStyle.Normal
                        ),
                        color = MaterialTheme.colors.primary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim2))
                    Text(
                        text = stringResource(id = R.string.strPoint),
                        style = TextStyle(
                            fontWeight = FontWeight.W700,
                            fontSize = AppText.dim24,
                            fontFamily = fontPoppins,
                            fontStyle = FontStyle.Normal
                        ),
                        color = MaterialTheme.colors.onBackground,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            } else {
                Text(
                    text = "$currency $credit",
                    style = TextStyle(
                        fontWeight = FontWeight.W700,
                        fontSize = AppText.dim24,
                        fontFamily = fontPoppins,
                        fontStyle = FontStyle.Normal
                    ),
                    color = MaterialTheme.colors.primary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }

            Spacer(modifier = Modifier.padding(AppMargin.dim4))
        }
    }
}

@Composable
private fun TransferPoints() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = AppMargin.dim16)
            .padding(bottom = AppMargin.dim16),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            modifier = Modifier
                .size(AppSize.size35)
                .background(
                    shape = RoundedCornerShape(AppCornerShape.corner8),
                    color = MaterialTheme.colors.primary
                ),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_transaction),
                contentDescription = "Transaction",
                modifier = Modifier.size(AppSize.size15),
                tint = colorWhite
            )
        }

        Spacer(modifier = Modifier.padding(AppMargin.dim4))

        Text(
            text = stringResource(id = R.string.strAddNewCard),
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colors.onBackground,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            style = MaterialTheme.typography.body1,
            fontWeight = FontWeight.W600
        )

    }
}

@Composable
private fun TransactionHistoryTitle() {
    Text(
        text = stringResource(id = R.string.strTransactionHistory),
        modifier = Modifier
            .fillMaxWidth()
            .padding(AppMargin.dim16),
        color = MaterialTheme.colors.onBackground,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        style = MaterialTheme.typography.body1
    )
}

