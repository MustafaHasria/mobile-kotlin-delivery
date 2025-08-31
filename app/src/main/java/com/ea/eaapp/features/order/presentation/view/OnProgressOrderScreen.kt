package com.ea.eaapp.features.order.presentation.view

import android.util.Log
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.material.TabRowDefaults.Divider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.ea.eaapp.R
import com.ea.eaapp.core.component.ComposableLifecycle
import com.ea.eaapp.core.component.appbar.CustomAppBarSecondFigure
import com.ea.eaapp.core.component.button.circle.CustomFloatActionButton
import com.ea.eaapp.core.component.expanded.CustomExpandableCard
import com.ea.eaapp.core.component.shimmer.AnimatedShimmer
import com.ea.eaapp.core.component.shimmer.ShimmerMarketInfo
import com.ea.eaapp.core.component.shimmer.ShimmerOnProgressOrder
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.*
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.markets.presentation.market_details.viewmodel.MarketDetailsEvent
import com.ea.eaapp.features.markets.presentation.market_work_time.view.MarketWorkTimeBottomSheet
import com.ea.eaapp.features.order.domain.model.*
import com.ea.eaapp.features.order.presentation.composable.item.*
import com.ea.eaapp.features.order.presentation.composable.style.textStyleOnProgressButton
import com.ea.eaapp.features.order.presentation.composable.style.textStyleOrderHistoryTextAppBar
import com.ea.eaapp.features.order.presentation.order_qr_code.view.QRCodeBottomSheet
import com.ea.eaapp.features.order.presentation.viewmodel.DeliveredOrderOnEvent
import com.ea.eaapp.features.order.presentation.viewmodel.DeliveredOrderViewModel
import com.ea.eaapp.features.order.presentation.viewmodel.OnProgressOrderOnEvent
import com.ea.eaapp.features.order.presentation.viewmodel.OnProgressOrderViewModel
import com.ea.eaapp.features.restaurant.presentation.restaurants.viewmodel.RestaurantsViewModel


@Composable
fun OnProgressOrderScreen(
    navController: NavController,
    viewModel: OnProgressOrderViewModel = hiltViewModel(),
    paddingValues: PaddingValues,
    mainViewModel: MainViewModel,
    orderId:String
) {
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))

    ComposableLifecycle { source, event ->
        when (event) {
            Lifecycle.Event.ON_CREATE -> {
                viewModel.onEvent(OnProgressOrderOnEvent.GetOnProgressOrderDetails(orderId = orderId))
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
                viewModel.onEvent(OnProgressOrderOnEvent.QRCodeBottomSheetChange(it))
            },
            returnValue = {},
            orderId = orderId,
            orderNumber = viewModel.formState.orderNumber
        )
    }

    content(
        navController,
        viewModel,
        paddingValues,
        mainViewModel,
        orderId
    )


}


@Composable
private fun content(
    navController: NavController,
    viewModel: OnProgressOrderViewModel,
    paddingValues: PaddingValues,
    mainViewModel: MainViewModel,
    orderId: String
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
                title = stringResource(id = R.string.strOnProgressOrder),
                leadingPainter = painterResource(id = R.drawable.ic_back),
                trailingIconPainter = painterResource(id = R.drawable.ic_notification),
                leadingOnClick = {
                    navController.popBackStack()
                },
                trailingOnClick = {
                    navController.navigate(AppScreen.NotificationsScreen.route)

                },
                isBackButton = true
            )

            //endregion

            Column(
                Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                val onProgressOrderDetails = viewModel.onProgressOrderDetailsState.value

                when (onProgressOrderDetails) {
                    is DataState.Loading -> {
                        AnimatedShimmer {
                            ShimmerOnProgressOrder(brush = it)
                        }
                    }
                    is DataState.Success -> {

                        screenDetails(
                            onProgressOrderDetails = onProgressOrderDetails.data,
                            orderId = orderId,
                            viewModel = viewModel
                        )
                        viewModel.onEvent(OnProgressOrderOnEvent.SetOrderNumber(onProgressOrderDetails.data.orderNumber))

                    }
                    is DataState.Failure -> {
                    }
                }
            }
        }
    }
}

@Composable
private fun screenDetails(
    onProgressOrderDetails: OnProgressOrderDetails,
    orderId: String,
    viewModel: OnProgressOrderViewModel,
    ) {
    val invoiceSummary: CanceledInvoiceSummary = onProgressOrderDetails.invoiceSummary
    val products: List<CanceledProduct> = onProgressOrderDetails.products
    val currency = onProgressOrderDetails.currency
    Spacer(modifier = Modifier.padding(AppMargin.dim8))

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(AppMargin.dim12)
    ) {

        //region order Card



            OrderHistoryItem(
                orderHistory = OrderHistory(
                    status = onProgressOrderDetails.status,
                    productsCount = onProgressOrderDetails.productsCount,
                    facilityName = onProgressOrderDetails.facilityName,
                    facilityImageUrl = onProgressOrderDetails.imageUrl,
                    date = onProgressOrderDetails.date,
                    deliveryCost = invoiceSummary.deliveryCost,
                    orderNumber = onProgressOrderDetails.orderNumber,
                    isRated = onProgressOrderDetails.isDeliveryRated,
                    orderId = orderId
                ),
                onClick = {},
                onClickRate = {

                },
                setShowBottomSheet = {
                    viewModel.onEvent(OnProgressOrderOnEvent.QRCodeBottomSheetChange(it))
                }
            )

        //endregion

        Spacer(modifier = Modifier.padding(AppMargin.dim12))

        Text(
            text = stringResource(id = R.string.strDeliveryManInformation),
            style = MaterialTheme.typography.h2,
            color = MaterialTheme.colors.onBackground,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(AppMargin.dim8)
        )

        Spacer(modifier = Modifier.padding(AppMargin.dim4))

        DeliveryInfoItem(
            imageUrl = onProgressOrderDetails.deliveryImageUrl,
            deliveryName = onProgressOrderDetails.deliveryName
        )
    }

    Spacer(modifier = Modifier.padding(AppMargin.dim8))

    Divider(
        modifier = Modifier.fillMaxWidth(),
        color = colorSilver,
    )

    //region Product

    CustomExpandableCard(
        stringResource(id = R.string.orderItems),
    ) {
        products.forEach {
            ItemOrderMeal(
                mealName = it.name,
                quantity = 4,
                total = 100,
                imageUrl = it.imageUrl
            )
        }

    }

    //endregion

    Divider(
        modifier = Modifier.fillMaxWidth(),
        color = colorSilver,
    )

    //region Invoice Summary

    CustomExpandableCard(
        stringResource(id = R.string.invoiceSummary),
    ) {
        Column(
            modifier = Modifier.padding(start = AppMargin.dim16, end = AppMargin.dim28)
        ) {
            CaptionWithPriceItem(
                stringResource(id = R.string.strSubtotal),
                price = "${invoiceSummary.subTotal} " + currency,
                placeholder = "(${onProgressOrderDetails.productsCount} Meals)",
                withPlaceholder = true
            )
            Spacer(modifier = Modifier.padding(AppMargin.dim8))

            CaptionWithPriceItem(
                stringResource(id = R.string.strDelivery),
                price = "${invoiceSummary.deliveryCost} " + currency,
                withIcon = true
            )

            Spacer(modifier = Modifier.padding(AppMargin.dim8))

            CaptionWithPriceItem(
                stringResource(id = R.string.strServiceTax),
                price = "${invoiceSummary.serviceTax} " + currency,
                withIcon = true
            )
            if (invoiceSummary.digitalPaymentTax != 0.0) {

                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                CaptionWithPriceItem(
                    stringResource(id = R.string.strDigitalPaymentTax),
                    price = "${invoiceSummary.digitalPaymentTax} " + currency,
                    withIcon = true
                )

            }

            Spacer(modifier = Modifier.padding(AppMargin.dim8))

            CaptionWithPriceItem(
                stringResource(id = R.string.strTotal),
                price = "${invoiceSummary.total} " + currency,
            )
        }
    }

    //endregion

    //region Buttons

    Column(
        modifier = Modifier.fillMaxWidth()
            .padding(AppMargin.dim24)
    ) {

        Button(
            onClick = { },
            shape = RoundedCornerShape(AppCornerShape.corner16),
            colors = ButtonDefaults.buttonColors(
                backgroundColor = MaterialTheme.colors.primary
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = stringResource(id = R.string.strContactTechnicalSupport),
                style = MaterialTheme.typography.h1,
                color = colorWhite,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(AppMargin.dim4)
            )
        }

        Spacer(modifier = Modifier.padding(AppMargin.dim8))

        Button(
            onClick = { },
            shape = RoundedCornerShape(AppCornerShape.corner16),
            colors = ButtonDefaults.buttonColors(
                backgroundColor = MaterialTheme.colors.surface
            ),
            border = BorderStroke(
                width = 1.dp,
                color = MaterialTheme.colors.primary
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = stringResource(id = R.string.strCancelOrder),
                style = MaterialTheme.typography.h1,
                color = MaterialTheme.colors.onBackground,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(AppMargin.dim4)
            )
        }

    }

    //endregion
}
