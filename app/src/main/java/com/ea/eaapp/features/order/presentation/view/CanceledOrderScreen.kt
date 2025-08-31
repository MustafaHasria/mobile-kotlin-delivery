package com.ea.eaapp.features.order.presentation.view


import android.util.Log
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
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
import com.ea.eaapp.core.component.expanded.CustomExpandableCard
import com.ea.eaapp.core.component.shimmer.AnimatedShimmer
import com.ea.eaapp.core.component.shimmer.ShimmerCanceledOrder
import com.ea.eaapp.core.component.shimmer.ShimmerMarketInfo
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.*
import com.ea.eaapp.features.common.state_render.ContentScreen
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.markets.presentation.market_details.view.LargeAppBar
import com.ea.eaapp.features.order.domain.model.CanceledInvoiceSummary
import com.ea.eaapp.features.order.domain.model.CanceledOrderDetails
import com.ea.eaapp.features.order.domain.model.CanceledProduct
import com.ea.eaapp.features.order.domain.model.OrderHistory
import com.ea.eaapp.features.order.presentation.composable.item.CaptionWithPriceItem
import com.ea.eaapp.features.order.presentation.composable.item.ItemOrderMeal
import com.ea.eaapp.features.order.presentation.composable.item.OrderHistoryItem
import com.ea.eaapp.features.order.presentation.viewmodel.CanceledOrderOnEvent
import com.ea.eaapp.features.order.presentation.viewmodel.CanceledOrderViewModel
import com.ea.eaapp.features.order.presentation.viewmodel.OrderHistoryOnEvent
import com.ea.eaapp.features.order.presentation.viewmodel.OrderHistoryViewModel

@Composable
fun CanceledOrderScreen(
    navController: NavController,
    viewModel: CanceledOrderViewModel = hiltViewModel(),
    paddingValues: PaddingValues,
    mainViewModel: MainViewModel,
    orderId:String
) {

    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))

    ComposableLifecycle { source, event ->
        when (event) {
            Lifecycle.Event.ON_CREATE -> {
                viewModel.onEvent(CanceledOrderOnEvent.GetCanceledOrderDetails(orderId = orderId))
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
    viewModel: CanceledOrderViewModel,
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
            horizontalAlignment = Alignment.CenterHorizontally,

            ) {
            //region Appbar

            CustomAppBarSecondFigure(
                title = stringResource(id = R.string.strCanceledOrder),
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

                val canceledOrderDetails = viewModel.canceledOrderDetailsState.value

                when (canceledOrderDetails) {
                    is DataState.Loading -> {
                        AnimatedShimmer {
                            ShimmerCanceledOrder(brush = it)
                        }
                    }
                    is DataState.Success -> {

                        screenDetails(
                            canceledOrderDetails = canceledOrderDetails.data,
                            orderId = orderId
                        )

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
    canceledOrderDetails: CanceledOrderDetails,
    orderId: String
) {
    val invoiceSummary: CanceledInvoiceSummary = canceledOrderDetails.invoiceSummary
    Spacer(modifier = Modifier.padding(AppMargin.dim8))

    Box(
        modifier = Modifier.fillMaxWidth()
            .padding(horizontal = AppMargin.dim16)
    ) {

        OrderHistoryItem(
            orderHistory = OrderHistory(
                status = canceledOrderDetails.status,
                productsCount = canceledOrderDetails.productsCount,
                facilityName = canceledOrderDetails.facilityName,
                facilityImageUrl = canceledOrderDetails.imageUrl,
                date = canceledOrderDetails.date,
                deliveryCost = invoiceSummary.deliveryCost,
                orderNumber = canceledOrderDetails.orderNumber,
                isRated = false,
                orderId = orderId
            ),
            onClick = {},
            onClickRate = {},
            setShowBottomSheet = {}
        )
    }

    Spacer(modifier = Modifier.padding(AppMargin.dim8))

    Divider(
        modifier = Modifier.fillMaxWidth(),
        color = colorSilver,
    )

    val products: List<CanceledProduct> = canceledOrderDetails.products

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

    TabRowDefaults.Divider(
        modifier = Modifier.fillMaxWidth(),
        color = colorSilver,
    )




    CustomExpandableCard(
        stringResource(id = R.string.invoiceSummary),
    ) {
        Column(
            modifier = Modifier.padding(start = AppMargin.dim16, end = AppMargin.dim28)
        ) {
            CaptionWithPriceItem(
                stringResource(id = R.string.strSubtotal),
                price = "${invoiceSummary.subTotal} $",
                placeholder = "(${canceledOrderDetails.productsCount} Meals)",
                withPlaceholder = true
            )
            Spacer(modifier = Modifier.padding(AppMargin.dim8))

            CaptionWithPriceItem(
                stringResource(id = R.string.strDelivery),
                price = "${invoiceSummary.deliveryCost} $",
                withIcon = true
            )

            Spacer(modifier = Modifier.padding(AppMargin.dim8))

            CaptionWithPriceItem(
                stringResource(id = R.string.strServiceTax),
                price = "${invoiceSummary.serviceTax} $",
                withIcon = true
            )
            if (invoiceSummary.digitalPaymentTax != 0.0) {

                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                CaptionWithPriceItem(
                    stringResource(id = R.string.strDigitalPaymentTax),
                    price = "${invoiceSummary.digitalPaymentTax} $",
                    withIcon = true
                )

            }

            Spacer(modifier = Modifier.padding(AppMargin.dim8))

            CaptionWithPriceItem(
                stringResource(id = R.string.strTotal),
                price = "10.2$",
            )
        }
    }
}

