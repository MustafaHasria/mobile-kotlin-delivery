package com.ea.eaapp.features.special_order.presentation.view.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.component.appbar.CustomAppBarSecondFigure
import com.ea.eaapp.core.component.button.rectangle.CustomRectangleButton
import com.ea.eaapp.core.component.expanded.CustomExpandableCard1
import com.ea.eaapp.core.rout.AppBottomSheet
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.search.presentation.search.viewmodel.SearchViewModel
import com.ea.eaapp.features.special_order.presentation.component.OrderWhatYouNeed
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun OrderDetailsScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    viewModel: SearchViewModel = hiltViewModel(),
    paddingValues: PaddingValues,
    sheetState: ModalBottomSheetState,
    scope: CoroutineScope
) {
    Content(navController, viewModel, paddingValues, mainViewModel, sheetState, scope)
}

@OptIn(ExperimentalMaterialApi::class)
@Composable
private fun Content(
    navController: NavController,
    viewModel: SearchViewModel,
    paddingValues: PaddingValues,
    mainViewModel: MainViewModel,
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
                title = stringResource(id = R.string.strOrderDetails),
                leadingOnClick = {
                    navController.popBackStack()
                },
                trailingOnClick = {
                    navController.navigate(AppScreen.NotificationsScreen.route)
                }
            )
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .weight(1.0f)
            ) {
                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                //region Order What need

                OrderWhatYouNeed()

                //endregion

                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                //region Order Details

                CustomExpandableCard1(
                    title = {
                        Text(
                            text = stringResource(id = R.string.strOrderDetails),
                            modifier = Modifier.weight(1.0f),
                            color = MaterialTheme.colors.onBackground,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            style = MaterialTheme.typography.subtitle2
                        )
                    },
                    body = {
                        Column(modifier = Modifier.padding(horizontal = AppMargin.dim24)) {
                            Text(
                                text = "2 K.G Nuts",
                                color = MaterialTheme.colors.onBackground.copy(alpha = 0.5f),
                                modifier = Modifier.fillMaxWidth(),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                style = MaterialTheme.typography.body1
                            )
                            Text(
                                text = "2 K.G Seeding",
                                color = MaterialTheme.colors.onBackground.copy(alpha = 0.5f),
                                modifier = Modifier.fillMaxWidth(),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                style = MaterialTheme.typography.body1
                            )
                            Text(
                                text = "2 K.G Nuts",
                                color = MaterialTheme.colors.onBackground.copy(alpha = 0.5f),
                                modifier = Modifier.fillMaxWidth(),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                style = MaterialTheme.typography.body1
                            )
                        }
                    }
                )

                //endregion

                //region Order Note

                CustomExpandableCard1(
                    title = {
                        Text(
                            text = stringResource(id = R.string.strOrderNotes),
                            modifier = Modifier.weight(1.0f),
                            color = MaterialTheme.colors.onBackground,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            style = MaterialTheme.typography.subtitle2
                        )
                    },
                    body = {
                        Column(modifier = Modifier.padding(horizontal = AppMargin.dim24)) {
                            Text(
                                text = "Make Sure it’s fresh",
                                color = MaterialTheme.colors.onBackground.copy(alpha = 0.5f),
                                modifier = Modifier.fillMaxWidth(),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                style = MaterialTheme.typography.body1
                            )
                            Text(
                                text = "Make Sure it’s fresh\n",
                                color = MaterialTheme.colors.onBackground.copy(alpha = 0.5f),
                                modifier = Modifier.fillMaxWidth(),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                style = MaterialTheme.typography.body1
                            )
                        }
                    },
                    withTopDivider = false
                )

                //endregion

                //region Delivery distance

                CustomExpandableCard1(
                    title = {
                        Text(
                            text = stringResource(id = R.string.strDeliveryDistance),
                            modifier = Modifier.weight(1.0f),
                            color = MaterialTheme.colors.onBackground,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            style = MaterialTheme.typography.subtitle2
                        )
                    },
                    body = {
                        Column(modifier = Modifier.padding(horizontal = AppMargin.dim24)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = stringResource(id = R.string.strFrom),
                                    color = MaterialTheme.colors.onBackground.copy(alpha = 0.5f),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    style = MaterialTheme.typography.body1
                                )
                                Spacer(modifier = Modifier.weight(1.0f))
                                Text(
                                    text = "23280 Ebraska St, Frebraska",
                                    color = MaterialTheme.colors.primary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    style = MaterialTheme.typography.body1
                                )
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = stringResource(id = R.string.strDeliveryTo),
                                    color = MaterialTheme.colors.onBackground.copy(alpha = 0.5f),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    style = MaterialTheme.typography.body1
                                )
                                Spacer(modifier = Modifier.weight(1.0f))
                                Text(
                                    text = "23280 Ebraska St, Frebraska",
                                    color = MaterialTheme.colors.primary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    style = MaterialTheme.typography.body1
                                )
                            }
                            Spacer(modifier = Modifier.padding(AppMargin.dim8))
                        }
                    },
                    withTopDivider = false
                )
                //endregion

                //region Payment Details

                CustomExpandableCard1(
                    title = {
                        Text(
                            text = stringResource(id = R.string.strPaymentDetails),
                            modifier = Modifier.weight(1.0f),
                            color = MaterialTheme.colors.onBackground,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            style = MaterialTheme.typography.subtitle2
                        )
                    },
                    body = {
                        Column(modifier = Modifier.padding(horizontal = AppMargin.dim24)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = stringResource(id = R.string.strPaymentWay),
                                    color = MaterialTheme.colors.onBackground.copy(alpha = 0.5f),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    style = MaterialTheme.typography.body1
                                )
                                Spacer(modifier = Modifier.weight(1.0f))
                                Text(
                                    text = "Cash",
                                    color = MaterialTheme.colors.onBackground.copy(alpha = 0.5f),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    style = MaterialTheme.typography.body1
                                )
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = stringResource(id = R.string.strServiceFees) + ":",
                                    color = MaterialTheme.colors.onBackground.copy(alpha = 0.5f),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    style = MaterialTheme.typography.body1
                                )
                                Spacer(modifier = Modifier.weight(1.0f))
                                Text(
                                    text = "$ 0.50",
                                    color = MaterialTheme.colors.onBackground.copy(alpha = 0.5f),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    style = MaterialTheme.typography.body1
                                )
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = stringResource(id = R.string.strDeliveryFees) + ":",
                                    color = MaterialTheme.colors.onBackground.copy(alpha = 0.5f),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    style = MaterialTheme.typography.body1
                                )
                                Spacer(modifier = Modifier.padding(AppMargin.dim2))
                                Text(
                                    text = "2.3Km",
                                    color = MaterialTheme.colors.primary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    style = MaterialTheme.typography.body1
                                )
                                Spacer(modifier = Modifier.weight(1.0f))
                                Text(
                                    text = "$ 0.50",
                                    color = MaterialTheme.colors.onBackground.copy(alpha = 0.5f),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    style = MaterialTheme.typography.body1
                                )
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = stringResource(id = R.string.strTips) + ":",
                                    color = MaterialTheme.colors.onBackground.copy(alpha = 0.5f),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    style = MaterialTheme.typography.body1
                                )
                                Spacer(modifier = Modifier.weight(1.0f))
                                Text(
                                    text = "$ 0.50",
                                    color = MaterialTheme.colors.onBackground.copy(alpha = 0.5f),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    style = MaterialTheme.typography.body1
                                )
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = stringResource(id = R.string.strTips) + ":",
                                    color = MaterialTheme.colors.onBackground.copy(alpha = 0.5f),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    style = MaterialTheme.typography.body1
                                )
                                Spacer(modifier = Modifier.weight(1.0f))
                                Text(
                                    text = "$ 0.50",
                                    color = MaterialTheme.colors.onBackground.copy(alpha = 0.5f),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    style = MaterialTheme.typography.body1
                                )
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = stringResource(id = R.string.strTotal) + ":",
                                    color = MaterialTheme.colors.onBackground,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    style = MaterialTheme.typography.body1,
                                    fontWeight = FontWeight.W500
                                )
                                Spacer(modifier = Modifier.weight(1.0f))
                                Text(
                                    text = "$ 0.50",
                                    color = MaterialTheme.colors.onBackground,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    style = MaterialTheme.typography.body1,
                                    fontWeight = FontWeight.W500
                                )
                            }
                            Spacer(modifier = Modifier.padding(AppMargin.dim8))
                        }
                    }
                )
                //endregion
            }

            //region Button

            Spacer(modifier = Modifier.padding(AppMargin.dim8))

            CustomRectangleButton(
                onClick = {
                    mainViewModel.currentBottomSheet.value =
                        AppBottomSheet.ConfirmOrderBottomSheet.route
                    scope.launch {
                        sheetState.show()
                    }
                },
                text = stringResource(id = R.string.strConfirm)
            )

            Spacer(modifier = Modifier.padding(AppMargin.dim8))

            //endregion

        }
    }
}
