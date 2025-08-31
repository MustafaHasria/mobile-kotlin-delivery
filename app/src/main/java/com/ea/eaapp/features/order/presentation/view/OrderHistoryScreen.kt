package com.ea.eaapp.features.order.presentation.view

import android.util.Log
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.component.ComposableLifecycle
import com.ea.eaapp.core.component.appbar.CustomAppBarSecondFigure
import com.ea.eaapp.core.component.shimmer.AnimatedShimmer
import com.ea.eaapp.core.component.shimmer.ShimmerItemRestaurant
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.features.common.state_render.ContentScreen
import com.ea.eaapp.features.common.state_render.CustomEmptyState
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.order.domain.model.OrderHistory
import com.ea.eaapp.features.order.presentation.composable.CustomToggleButtonRowHistory
import com.ea.eaapp.features.order.presentation.composable.item.OrderHistoryItem
import com.ea.eaapp.features.order.presentation.order_qr_code.view.QRCodeBottomSheet
import com.ea.eaapp.features.order.presentation.viewmodel.OnProgressOrderOnEvent
import com.ea.eaapp.features.order.presentation.viewmodel.OrderHistoryOnEvent
import com.ea.eaapp.features.order.presentation.viewmodel.OrderHistoryViewModel
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.SwipeRefreshState

@Composable
fun OrderHistoryScreen(
    navController: NavController,
    viewModel: OrderHistoryViewModel = hiltViewModel(),
    paddingValues: PaddingValues,
    mainViewModel: MainViewModel,
) {
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(true))
    mainViewModel.onEvent(MainEvent.IndexBottomNavigationChange(3))
    BackHandler(true) {
        navController.navigate(AppScreen.HomeScreen.route)
    }
    ComposableLifecycle { source, event ->
        when (event) {
            Lifecycle.Event.ON_CREATE -> {
                viewModel.onEvent(OrderHistoryOnEvent.getOrderHistory)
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

    if (viewModel.formState.isQRCodeBottomSheet) {
        QRCodeBottomSheet(
            navController = navController,
            setShowBottomSheet = {
                viewModel.onEvent(OrderHistoryOnEvent.QRCodeBottomSheetChange(it))
            },
            returnValue = {},
            orderId = viewModel.formState.orderId,
            orderNumber = viewModel.formState.orderNumber
        )
    }


    content(
        navController,
        viewModel,
        paddingValues,
        mainViewModel
    )
}


@Composable
private fun content(
    navController: NavController,
    viewModel: OrderHistoryViewModel,
    paddingValues: PaddingValues,
    mainViewModel: MainViewModel,
) {
    Surface(
        color = MaterialTheme.colors.background,
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            //region Appbar

            CustomAppBarSecondFigure(
                title = stringResource(id = R.string.strOrderHistory),
                leadingPainter = painterResource(id = R.drawable.ic_back),
                trailingIconPainter = painterResource(id = R.drawable.ic_notification),
                leadingOnClick = {
                    navController.navigate(AppScreen.HomeScreen.route)
                },
                trailingOnClick = {
                    navController.navigate(AppScreen.NotificationsScreen.route)
                },
                isBackButton = true
            )

            //endregion
            Spacer(modifier = Modifier.padding(AppMargin.dim4))

            CustomToggleButtonRowHistory(
                state = viewModel.formState.mode,
                onClickOne = { if (viewModel.formState.mode != 0)viewModel.onEvent(OrderHistoryOnEvent.ModeChanged(0)) },
                onClickTwo = { if (viewModel.formState.mode != 1)viewModel.onEvent(OrderHistoryOnEvent.ModeChanged(1))},
                onClickThree = { if (viewModel.formState.mode != 2)viewModel.onEvent(OrderHistoryOnEvent.ModeChanged(2))},
                onClickFour = {if (viewModel.formState.mode != 3)viewModel.onEvent(OrderHistoryOnEvent.ModeChanged(3)) },
                textOne = stringResource(id = R.string.strAll),
                textTwo = stringResource(id = R.string.strInProgress),
                textThree = stringResource(id = R.string.strDelivered),
                textFour = stringResource(id = R.string.strCanceled)
            )


                Spacer(modifier = Modifier.padding(AppMargin.dim4))
                SwipeRefresh(
                    modifier = Modifier.weight(1.0f),
                    state = SwipeRefreshState(viewModel.formState.isRefresh),
                    onRefresh = { viewModel.onEvent(OrderHistoryOnEvent.RefreshData) },
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize(),

                        ) {
                        when (viewModel.formState.mode) {
                            0 -> {
                                viewModel.orderHistoryState.value.ContentScreen(
                                    returnIsDone = {
                                        viewModel.onEvent(OrderHistoryOnEvent.StopRefresh)
                                    },
                                    returnIsError = {
                                        viewModel.onEvent(OrderHistoryOnEvent.StopRefresh)
                                    },
                                    loading = {
                                        Column {
                                            repeat(5) {
                                                AnimatedShimmer(
                                                    shimmerItem = {
                                                        ShimmerItemRestaurant(brush = it)
                                                    }
                                                )
                                            }
                                        }
                                    }
                                ) {

                                    val listOrderHistory =
                                        if (it == null) listOf() else it as List<OrderHistory>
                                    if (listOrderHistory.isEmpty()) {
                                        CustomEmptyState(stringResource(id = R.string.strNoHistoryYet))
                                    } else {
                                        ListContent(
                                            navController = navController,
                                            orderHistory = listOrderHistory,
                                            viewModel = viewModel
                                        )

                                    }

                                }
                            }
                            1 -> {
                                viewModel.orderHistoryState.value.ContentScreen(
                                    returnIsDone = {
                                        viewModel.onEvent(OrderHistoryOnEvent.StopRefresh)
                                    },
                                    returnIsError = {
                                        viewModel.onEvent(OrderHistoryOnEvent.StopRefresh)
                                    },
                                    loading = {
                                        Column {
                                            repeat(5) {
                                                AnimatedShimmer(
                                                    shimmerItem = {
                                                        ShimmerItemRestaurant(brush = it)
                                                    }
                                                )
                                            }
                                        }
                                    }
                                ) {

                                    val listOrderHistory =
                                        if (it == null) listOf() else it as List<OrderHistory>
                                    if (listOrderHistory.isEmpty()) {
                                        CustomEmptyState(stringResource(id = R.string.strNoHistoryYet))
                                    } else {
                                        ListContent(
                                            navController = navController,
                                            orderHistory = listOrderHistory,
                                            viewModel = viewModel
                                        )

                                    }

                                }

                            }
                            2 -> {
                                viewModel.orderHistoryState.value.ContentScreen(
                                    returnIsDone = {
                                        viewModel.onEvent(OrderHistoryOnEvent.StopRefresh)
                                    },
                                    returnIsError = {
                                        viewModel.onEvent(OrderHistoryOnEvent.StopRefresh)
                                    },
                                    loading = {
                                        Column {
                                            repeat(5) {
                                                AnimatedShimmer(
                                                    shimmerItem = {
                                                        ShimmerItemRestaurant(brush = it)
                                                    }
                                                )
                                            }
                                        }
                                    }
                                ) {

                                    val listOrderHistory =
                                        if (it == null) listOf() else it as List<OrderHistory>
                                    if (listOrderHistory.isEmpty()) {
                                        CustomEmptyState(stringResource(id = R.string.strNoHistoryYet))
                                    } else {
                                        ListContent(
                                            navController = navController,
                                            orderHistory = listOrderHistory,
                                            viewModel = viewModel
                                        )
                                    }

                                }
                            }
                            3 -> {
                                viewModel.orderHistoryState.value.ContentScreen(
                                    returnIsDone = {
                                        viewModel.onEvent(OrderHistoryOnEvent.StopRefresh)
                                    },
                                    returnIsError = {
                                        viewModel.onEvent(OrderHistoryOnEvent.StopRefresh)
                                    },
                                    loading = {
                                        Column {
                                            repeat(5) {
                                                AnimatedShimmer(
                                                    shimmerItem = {
                                                        ShimmerItemRestaurant(brush = it)
                                                    }
                                                )
                                            }
                                        }
                                    }
                                ) {

                                    val listOrderHistory =
                                        if (it == null) listOf() else it as List<OrderHistory>
                                    if (listOrderHistory.isEmpty()) {
                                        CustomEmptyState(stringResource(id = R.string.strNoHistoryYet))
                                    } else {
                                        ListContent(
                                            navController = navController,
                                            orderHistory = listOrderHistory,
                                            viewModel = viewModel
                                        )
                                    }

                                }

                            }
                        }
                        Spacer(modifier = Modifier.padding(paddingValues))

                    }
                }
            Spacer(modifier = Modifier.padding(paddingValues))
            }
        }
    }


@Composable
private fun ListContent(
    navController: NavController,
    orderHistory: List<OrderHistory>,
    viewModel: OrderHistoryViewModel
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize()
            .padding(horizontal = AppMargin.dim16),
    )  {
        item {
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
        }
        items(orderHistory.size) { it ->
            if (orderHistory[it].status == 0 || orderHistory[it].status == 1)
            OrderHistoryItem(
                orderHistory = orderHistory[it],
                onClick = {
                        navController.navigate(AppScreen.OnProgressScreen.route +  "/${it}")

                },
                onClickRate = {

                },
                setShowBottomSheet = {
                    viewModel.onEvent(OrderHistoryOnEvent.QRCodeBottomSheetChange(it))
                }
            )
            else if (orderHistory[it].status == 2)
                OrderHistoryItem(
                    orderHistory = orderHistory[it],
                    onClick = {
                        navController.navigate(AppScreen.DeliveredOrderScreen.route +  "/${it}")

                    },
                    onClickRate = {
                        navController.navigate(AppScreen.RateRestaurantScreen.route + "/${it}")
                    },
                    setShowBottomSheet = {}
                )
            else
                OrderHistoryItem(
                    orderHistory = orderHistory[it],
                    onClick = {
                        navController.navigate(AppScreen.CanceledOrderScreen.route +  "/${it}")

                    },
                    onClickRate = {},
                    setShowBottomSheet = {}
                )
        }
        item {
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
        }
    }
}
