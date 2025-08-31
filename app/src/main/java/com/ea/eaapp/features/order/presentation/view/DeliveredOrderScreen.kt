package com.ea.eaapp.features.order.presentation.view

import android.util.Log
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.material.TabRowDefaults
import androidx.compose.material.TabRowDefaults.Divider
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.component.ComposableLifecycle
import com.ea.eaapp.core.component.appbar.CustomAppBarSecondFigure
import com.ea.eaapp.core.component.button.circle.CustomFloatActionButton
import com.ea.eaapp.core.component.expanded.CustomExpandableCard
import com.ea.eaapp.core.component.shimmer.AnimatedShimmer
import com.ea.eaapp.core.component.shimmer.ShimmerCanceledOrder
import com.ea.eaapp.core.component.shimmer.ShimmerMarketInfo
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize
import com.ea.eaapp.core.theme.colorSilver
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.order.domain.model.*
import com.ea.eaapp.features.order.presentation.composable.item.CaptionWithPriceItem
import com.ea.eaapp.features.order.presentation.composable.item.ItemOrderMeal
import com.ea.eaapp.features.order.presentation.composable.item.OrderHistoryItem
import com.ea.eaapp.features.order.presentation.composable.item.ReviewRatingItem
import com.ea.eaapp.features.order.presentation.composable.style.textStyleOrderHistoryTextAppBar
import com.ea.eaapp.features.order.presentation.viewmodel.CanceledOrderOnEvent
import com.ea.eaapp.features.order.presentation.viewmodel.CanceledOrderViewModel
import com.ea.eaapp.features.order.presentation.viewmodel.DeliveredOrderOnEvent
import com.ea.eaapp.features.order.presentation.viewmodel.DeliveredOrderViewModel
import com.ea.eaapp.features.restaurant.presentation.restaurants.viewmodel.RestaurantsViewModel


@Composable
fun DeliveredOrderScreen(
    navController: NavController,
    viewModel: DeliveredOrderViewModel = hiltViewModel(),
    paddingValues: PaddingValues,
    mainViewModel: MainViewModel,
    orderId:String
) {

    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))

    ComposableLifecycle { source, event ->
        when (event) {
            Lifecycle.Event.ON_CREATE -> {
                viewModel.onEvent(DeliveredOrderOnEvent.GetDeliveredOrderDetails(orderId = orderId))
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
    viewModel: DeliveredOrderViewModel,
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
                title = stringResource(id = R.string.strCompeletedOrder),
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

                val deliveredOrderDetails = viewModel.deliveredOrderDetailsState.value

                when (deliveredOrderDetails) {
                    is DataState.Loading -> {
                        AnimatedShimmer {
                            ShimmerCanceledOrder(brush = it)
                        }
                    }
                    is DataState.Success -> {

                        screenDetails(
                            deliveredOrderDetails = deliveredOrderDetails.data,
                            orderId = orderId,
                            navController = navController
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
    deliveredOrderDetails: DeliveredOrderDetails,
    orderId: String,
    navController: NavController,
) {
    val invoiceSummary: CanceledInvoiceSummary = deliveredOrderDetails.invoiceSummary
    Spacer(modifier = Modifier.padding(AppMargin.dim8))

    Box(modifier = Modifier.fillMaxWidth()
        .padding(horizontal = AppMargin.dim16)) {

        OrderHistoryItem(
            orderHistory = OrderHistory(
                status = deliveredOrderDetails.status,
                productsCount = deliveredOrderDetails.productsCount,
                facilityName = deliveredOrderDetails.facilityName,
                facilityImageUrl = deliveredOrderDetails.imageUrl,
                date = deliveredOrderDetails.date,
                deliveryCost = invoiceSummary.deliveryCost,
                orderNumber = deliveredOrderDetails.orderNumber,
                isRated = deliveredOrderDetails.isDeliveryRated,
                orderId = orderId
            ),
            onClick = {},
            onClickRate = {
                navController.navigate(AppScreen.RateRestaurantScreen.route  + "/${orderId}")
            },
            setShowBottomSheet = {}
        )
    }
    Spacer(modifier = Modifier.padding(AppMargin.dim8))

    androidx.compose.material.Divider(
        modifier = Modifier.fillMaxWidth(),
        color = colorSilver,
    )

    val products: List<CanceledProduct> = deliveredOrderDetails.products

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
                placeholder = "(${deliveredOrderDetails.productsCount} Meals)",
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

//
//    Surface(
//        color = MaterialTheme.colors.background,
//        modifier = Modifier.fillMaxSize()
//    ) {
//        LazyColumn(
//            modifier = Modifier
//                .fillMaxSize()
//                .padding(AppMargin.dim16)
//                .statusBarsPadding(),
//
//            verticalArrangement = Arrangement.Top,
//            horizontalAlignment = Alignment.CenterHorizontally
//        ) {
//            item {
//                Column {
//                    Spacer(modifier = Modifier.height(AppSize.size15))
//                }
//            }
//            item {
////                OrderHistoryItem()
//                Spacer(modifier = Modifier.height(AppSize.size30))
//                Divider(
//                    modifier = Modifier.fillMaxWidth(),
//                    color = colorSilver,
//                )
//                CustomExpandableCard(
//                    stringResource(id = R.string.orderItems),
//                ) {
////                    ItemOrderMeal(mealName = "Meal Name", quantity = 4, total = 100)
////                    ItemOrderMeal(mealName = "Meal Name", quantity = 4, total = 100)
////                    ItemOrderMeal(mealName = "Meal Name", quantity = 4, total = 100)
////                    ItemOrderMeal(mealName = "Meal Name", quantity = 4, total = 100)
//                }
//                Divider(
//                    modifier = Modifier.fillMaxWidth(),
//                    color = colorSilver,
//                )
//
//                CustomExpandableCard(
//                    stringResource(id = R.string.invoiceSummary),
//                ) {
//                    Column(
//                        modifier = Modifier.padding(start = AppMargin.dim16, end = AppMargin.dim28)
//                    ) {
//                        CaptionWithPriceItem(
//                            stringResource(id = R.string.strSubtotal),
//                            price = "10.2$",
//                            placeholder = "(3 Meals)",
//                            withPlaceholder = true
//                        )
//                        Spacer(modifier = Modifier.padding(AppMargin.dim8))
//
//                        CaptionWithPriceItem(
//                            stringResource(id = R.string.strDelivery),
//                            price = "10.2$",
//                            withIcon = true
//                        )
//
//                        Spacer(modifier = Modifier.padding(AppMargin.dim8))
//
//                        CaptionWithPriceItem(
//                            stringResource(id = R.string.strServiceTax),
//                            price = "10.2$",
//                            withIcon = true
//                        )
//
//                        Spacer(modifier = Modifier.padding(AppMargin.dim8))
//
//                        CaptionWithPriceItem(
//                            stringResource(id = R.string.strDigitalPaymentTax),
//                            price = "10.2$",
//                            withIcon = true
//                        )
//                        Spacer(modifier = Modifier.padding(AppMargin.dim8))
//
//                        CaptionWithPriceItem(
//                            stringResource(id = R.string.strTotal),
//                            price = "10.2$",
//                        )
//                    }
//                }
//                Spacer(modifier = Modifier.padding(AppMargin.dim8))
//
//                Divider(
//                    modifier = Modifier.fillMaxWidth(),
//                    color = colorSilver,
//                )
//                Spacer(modifier = Modifier.padding(AppMargin.dim8))
//                Column(
//                    modifier = Modifier.padding(start = AppMargin.dim16, end = AppMargin.dim16)
//                ) {
//                    Text(
//                        text = stringResource(id = R.string.strOrderRate),
//                        modifier = Modifier
//                            .align(alignment = Alignment.Start)
//                            .fillMaxWidth(),
//                    )
//                    Spacer(modifier = Modifier.padding(AppMargin.dim8))
//
//                    ReviewRatingItem(
//                        title = stringResource(id = R.string.strRestaurantRate),
//                        rate = "4.5",
//                        body = "Great food I like this place, I think best place of Colarodo. Chilling with Friends :)"
//                    )
//                    Spacer(modifier = Modifier.padding(AppMargin.dim12))
//
//                    ReviewRatingItem(
//                        title = stringResource(id = R.string.strMealRate),
//                        rate = "4.5",
//                        body = "Great food I like this place, I think best place of Colarodo. Chilling with Friends :)"
//                    )
//                    Spacer(modifier = Modifier.padding(AppMargin.dim12))
//
//                    ReviewRatingItem(
//                        title = stringResource(id = R.string.strDeliveryRate),
//                        rate = "4.5",
//                        body = "Great food I like this place, I think best place of Colarodo. Chilling with Friends :)"
//                    )
//                }
//
//            }
//            item {
//                Spacer(modifier = Modifier.padding(paddingValues))
//            }
//
//        }
//    }
//
//}

@Composable
private fun StepItem(title: String, enabled: Boolean) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.width(IntrinsicSize.Max)
    ) {
        if (enabled) {

            Text(
                text = title,
                style = TextStyle(
                    color = MaterialTheme.colors.primary,
                )
            )
            Spacer(modifier = Modifier.height(AppSize.size8))
            Divider(
                color = MaterialTheme.colors.primary,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
            )
        } else {
            Text(
                text = title,
                style = TextStyle(
                    color = MaterialTheme.colors.onBackground,
                )
            )
            Spacer(modifier = Modifier.height(AppSize.size8))
            Divider(
                color = colorSilver,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
            )
        }

    }
}

