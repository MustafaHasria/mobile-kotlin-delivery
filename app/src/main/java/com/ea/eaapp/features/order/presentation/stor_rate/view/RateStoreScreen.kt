package com.ea.eaapp.features.order.presentation.stor_rate.view

import android.annotation.SuppressLint
import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.component.ComposableLifecycle
import com.ea.eaapp.core.component.appbar.CustomAppBarSecondFigure
import com.ea.eaapp.core.component.shimmer.AnimatedShimmer
import com.ea.eaapp.core.component.shimmer.ShimmerRateScreen
import com.ea.eaapp.core.component.textfield.CustomTextFieldAddNotes
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.*
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.order.domain.model.DeliveredOrderDetails
import com.ea.eaapp.features.order.domain.model.OrderHistory
import com.ea.eaapp.features.order.presentation.composable.item.OrderHistoryItem
import com.ea.eaapp.features.order.presentation.stor_rate.viewmodel.RateStoreEvent
import com.ea.eaapp.features.order.presentation.stor_rate.viewmodel.RateStoreViewModel
import com.gowtham.ratingbar.RatingBar
import com.gowtham.ratingbar.RatingBarConfig


@Composable
fun RateStoreScreen(
    navController: NavController,
    viewModel: RateStoreViewModel = hiltViewModel(),
    paddingValues: PaddingValues,
    mainViewModel: MainViewModel,
    orderId: String,

    ) {

    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))

    ComposableLifecycle { source, event ->
        when (event) {
            Lifecycle.Event.ON_CREATE -> {
                viewModel.onEvent(RateStoreEvent.GetOrderDetails(orderId = orderId))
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

@SuppressLint("UnrememberedMutableState")
@Composable
private fun content(
    navController: NavController,
    viewModel: RateStoreViewModel,
    paddingValues: PaddingValues,
    mainViewModel: MainViewModel,
    orderId: String,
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
                title =
                when (viewModel.formState.mode) {
                    0 -> stringResource(id = R.string.strRateStore)
                    else -> stringResource(id = R.string.strRateDelivery)
                },
                leadingPainter = painterResource(id = R.drawable.ic_back),
                trailingIconPainter = painterResource(id = R.drawable.ic_notification),
                leadingOnClick = {
                    if (viewModel.formState.mode == 1)
                        viewModel.onEvent(RateStoreEvent.StateChanged(0))
                    else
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

                Spacer(modifier = Modifier.padding(AppMargin.dim12))

                val orderDetails = viewModel.orderDetailsState.value

                when (orderDetails) {
                    is DataState.Loading -> {
                        AnimatedShimmer {
                            ShimmerRateScreen(brush = it)
                        }
                    }
                    is DataState.Success -> {

                        screenDetails(
                            orderDetails = orderDetails.data,
                            orderId = orderId,
                            viewModel = viewModel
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
    orderDetails: DeliveredOrderDetails,
    orderId: String,
    viewModel: RateStoreViewModel
){

    var storeRating by remember { mutableStateOf(0f) }
    var deliveryRating by remember { mutableStateOf(0f) }

    //region Card Info

    Box(modifier = Modifier.fillMaxWidth()
        .padding(horizontal = AppMargin.dim16)) {

        OrderHistoryItem(
            orderHistory = OrderHistory(
                status = orderDetails.status,
                productsCount = orderDetails.productsCount,
                facilityName = orderDetails.facilityName,
                facilityImageUrl = orderDetails.imageUrl,
                date = orderDetails.date,
                deliveryCost = orderDetails.invoiceSummary.deliveryCost,
                orderNumber = orderDetails.orderNumber,
                isRated = true,
                orderId = orderId
            ),
            onClick = {},
            onClickRate = {},
            setShowBottomSheet = {}
        )
    }

    //endregion

    Spacer(modifier = Modifier.padding(AppMargin.dim12))

    SwitchRate(viewModel)



    if (viewModel.formState.mode == 0) {

        //region Rate Store

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxSize()
        ) {

            Spacer(modifier = Modifier.padding(AppMargin.dim4))

            //region Stars

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center) {

                RatingBar(
                    value = storeRating,
                    onValueChange = {
                        if (it in 0f..5f)
                            storeRating = it
                    },
                    onRatingChanged = {},
                    config = RatingBarConfig()
                        .size(AppSize.size30)
                )

                Spacer(modifier = Modifier.height(AppMargin.dim4))

                Text(
                    text = stringResource(id = R.string.strStars),
                    modifier = Modifier
                        .align(Alignment.Bottom)
                        .padding(start = AppMargin.dim2),
                    style = MaterialTheme.typography.subtitle2,
                    color = MaterialTheme.colors.onBackground,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(AppMargin.dim4))

                Text(
                    text = storeRating.toString(),
                    modifier = Modifier.align(Alignment.Bottom),
                    style = MaterialTheme.typography.subtitle2,
                    color = MaterialTheme.colors.onBackground,
                    overflow = TextOverflow.Ellipsis
                )

            }

            //endregion

            Spacer(modifier = Modifier.padding(AppMargin.dim12))

            ConstantRateStoreWords(
                viewModel = viewModel,
                textOne = "Nice Store",
                textTwo = "Nice Meals",
                textThree = "Nice Product",
                textFour = "Nice Package",
                textFive = "Nice App"
            )

            Spacer(modifier = Modifier.padding(AppMargin.dim18))

            //region Review

            Box(modifier = Modifier.fillMaxWidth()) {

                Text(
                    text = stringResource(id = R.string.strReview),
                    modifier = Modifier.padding(start = AppMargin.dim16),
                    style = MaterialTheme.typography.subtitle1,
                    color = MaterialTheme.colors.onBackground,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.padding(AppMargin.dim6))

            CustomTextFieldAddNotes(
                placeholder = stringResource(id = R.string.strReviewWithDot),
                padding = AppMargin.dim16,
                height = AppMargin.dim80,
            )

            //endregion

            Spacer(modifier = Modifier.padding(AppMargin.dim6))

            Box(modifier = Modifier
                .fillMaxWidth()
                .padding(AppMargin.dim16)) {

                Button(
                    onClick = {
                        if (viewModel.formState.btn1 || viewModel.formState.btn2
                            || viewModel.formState.btn3 || viewModel.formState.btn4
                            || viewModel.formState.btn5 )
                            viewModel.onEvent(RateStoreEvent.StateChanged(1))
                        else{

                        }
                    },
                    shape = RoundedCornerShape(AppCornerShape.corner8),
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor =
                        if (viewModel.formState.btn1 || viewModel.formState.btn2
                            || viewModel.formState.btn3 || viewModel.formState.btn4
                            || viewModel.formState.btn5 )
                            MaterialTheme.colors.primary
                        else MaterialTheme.colors.surface
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = stringResource(id = R.string.strNext),
                        style = MaterialTheme.typography.h1,
                        color =
                        if(viewModel.formState.btn1)
                            colorWhite
                        else
                            MaterialTheme.colors.onBackground,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

            }

            Spacer(modifier = Modifier.padding(AppMargin.dim8))


        }
        //endregion

    }
    else {


        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxSize()
        ) {

            Spacer(modifier = Modifier.padding(AppMargin.dim4))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center) {

                RatingBar(
                    value = deliveryRating,
                    onValueChange = {
                        if (it in 0f..5f)
                            deliveryRating = it
                    },
                    onRatingChanged = {},
                    config = RatingBarConfig()
                        .size(AppSize.size30)
                )

                Spacer(modifier = Modifier.height(AppMargin.dim4))

                Text(
                    text = stringResource(id = R.string.strStars),
                    modifier = Modifier
                        .align(Alignment.Bottom)
                        .padding(start = AppMargin.dim2),
                    style = MaterialTheme.typography.subtitle2,
                    color = MaterialTheme.colors.onBackground,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(AppMargin.dim4))

                Text(
                    text = deliveryRating.toString(),
                    modifier = Modifier.align(Alignment.Bottom),
                    style = MaterialTheme.typography.subtitle2,
                    color = MaterialTheme.colors.onBackground,
                    overflow = TextOverflow.Ellipsis
                )

            }

            Spacer(modifier = Modifier.padding(AppMargin.dim12))

            ConstantRateDeliveryWords(
                viewModel = viewModel,
                textOne = "Nice Delivery",
                textTwo = "Very Fast",
                textThree = "Clean Clothes",
                textFour = "Committed",
                textFive = "Nice App"
            )

            Spacer(modifier = Modifier.padding(AppMargin.dim18))

            Box(modifier = Modifier.fillMaxWidth()) {

                Text(
                    text = stringResource(id = R.string.strReview),
                    modifier = Modifier.padding(start = AppMargin.dim16),
                    style = MaterialTheme.typography.subtitle1,
                    color = MaterialTheme.colors.onBackground,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.padding(AppMargin.dim6))

            CustomTextFieldAddNotes(
                placeholder = stringResource(id = R.string.strReviewWithDot),
                padding = AppMargin.dim16,
                height = AppMargin.dim80,
            )

            Spacer(modifier = Modifier.padding(AppMargin.dim6))

            Box(modifier = Modifier
                .fillMaxWidth()
                .padding(AppMargin.dim16)) {

                Button(
                    onClick = {
                        if(orderDetails.orderNumber.first() == 'R'){
                            if (viewModel.formState.btn6) viewModel.onEvent(RateStoreEvent.SetStoreReview("Nice Store"))
                            if (viewModel.formState.btn7) viewModel.onEvent(RateStoreEvent.SetStoreReview( "Nice Meals"))
                            if (viewModel.formState.btn8) viewModel.onEvent(RateStoreEvent.SetStoreReview("Nice Product"))
                            if (viewModel.formState.btn9) viewModel.onEvent(RateStoreEvent.SetStoreReview("Nice Package"))
                            if (viewModel.formState.btn10) viewModel.onEvent(RateStoreEvent.SetStoreReview("Nice App"))
//                            viewModel.onEvent(RateStoreEvent.AddRestaurantReview(
//                                "sdsdsd",
//                                storeRating.toInt(),
//                                "422bc56c-5b5a-4753-b704-a99e017faffa"))
                            Log.d("Tag",viewModel.formState.storeReview)
                            viewModel.formState.storeReview = ""
                                }
                                else if (orderDetails.orderNumber.first() == 'M'){

                                }
                                else{

                                }

                    },
                    shape = RoundedCornerShape(AppCornerShape.corner8),
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = MaterialTheme.colors.primary
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = stringResource(id = R.string.strSend),
                        style = MaterialTheme.typography.h1,
                        color =
                        if(viewModel.formState.btn1)
                            colorWhite
                        else
                            MaterialTheme.colors.onBackground,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

            }

            Spacer(modifier = Modifier.padding(AppMargin.dim8))

        }

    }

}

@Composable
fun ConstantRateDeliveryWords(
    viewModel: RateStoreViewModel,
    textOne: String,
    textTwo: String,
    textThree: String,
    textFour: String,
    textFive: String
) {
    Column(modifier = Modifier.fillMaxWidth()) {

        Row(
            modifier = Modifier
                .padding(AppMargin.dim8)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {


            Button(
                onClick = {
                    viewModel.onEvent(RateStoreEvent.BtnSixChanged(!viewModel.formState.btn6))
                },
                shape = RoundedCornerShape(AppCornerShape.corner8),
                colors = ButtonDefaults.buttonColors(
                    backgroundColor =
                    if(viewModel.formState.btn6)
                        MaterialTheme.colors.primary
                    else
                        MaterialTheme.colors.surface
                ),
                modifier = Modifier.wrapContentWidth()
            ) {
                Text(
                    text = textOne,
                    style = MaterialTheme.typography.h2,
                    color =
                    if(viewModel.formState.btn6)
                        colorWhite
                    else
                        MaterialTheme.colors.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.padding(AppMargin.dim8))

            Button(
                onClick = {
                    viewModel.onEvent(RateStoreEvent.BtnSevenChanged(!viewModel.formState.btn7))
                },
                shape = RoundedCornerShape(AppCornerShape.corner8),
                colors = ButtonDefaults.buttonColors(
                    backgroundColor =
                    if(viewModel.formState.btn7)
                        MaterialTheme.colors.primary
                    else
                        MaterialTheme.colors.surface
                ),
                modifier = Modifier.wrapContentWidth()
            ) {
                Text(
                    text = textTwo,
                    style = MaterialTheme.typography.h2,
                    color =
                    if(viewModel.formState.btn7)
                        colorWhite
                    else
                        MaterialTheme.colors.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.padding(AppMargin.dim8))

            Button(
                onClick = {
                    viewModel.onEvent(RateStoreEvent.BtnEightChanged(!viewModel.formState.btn8))
                },
                shape = RoundedCornerShape(AppCornerShape.corner8),
                colors = ButtonDefaults.buttonColors(
                    backgroundColor =
                    if(viewModel.formState.btn8)
                        MaterialTheme.colors.primary
                    else
                        MaterialTheme.colors.surface
                ),
                modifier = Modifier.wrapContentWidth()
            ) {
                Text(
                    text = textThree,
                    style = MaterialTheme.typography.h2,
                    color =
                    if(viewModel.formState.btn8)
                        colorWhite
                    else
                        MaterialTheme.colors.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

        }


        Row(
            modifier = Modifier
                .padding(AppMargin.dim8)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {

            Button(
                onClick = {
                    viewModel.onEvent(RateStoreEvent.BtnNineChanged(!viewModel.formState.btn9))
                },
                shape = RoundedCornerShape(AppCornerShape.corner8),
                colors = ButtonDefaults.buttonColors(
                    backgroundColor =
                    if(viewModel.formState.btn9)
                        MaterialTheme.colors.primary
                    else
                        MaterialTheme.colors.surface
                ),
                modifier = Modifier.wrapContentWidth()
            ) {
                Text(
                    text = textFour,
                    style = MaterialTheme.typography.h2,
                    color =
                    if(viewModel.formState.btn9)
                        colorWhite
                    else
                        MaterialTheme.colors.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.padding(AppMargin.dim8))

            Button(
                onClick = {
                    viewModel.onEvent(RateStoreEvent.BtnTenChanged(!viewModel.formState.btn10))
                },
                shape = RoundedCornerShape(AppCornerShape.corner8),
                colors = ButtonDefaults.buttonColors(
                    backgroundColor =
                    if(viewModel.formState.btn10)
                        MaterialTheme.colors.primary
                    else
                        MaterialTheme.colors.surface
                ),
                modifier = Modifier.wrapContentWidth()
            ) {
                Text(
                    text = textFive,
                    style = MaterialTheme.typography.h2,
                    color =
                    if(viewModel.formState.btn10)
                        colorWhite
                    else
                        MaterialTheme.colors.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }


        }

    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {

}


@Composable
private fun SwitchRate(
    viewModel: RateStoreViewModel,
) {

    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = AppMargin.dim4),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(modifier = Modifier
                .weight(1.0f)) {
                Column(modifier = Modifier.align(Alignment.Center)) {
                    Text(
                        text = stringResource(id = R.string.strRateStore),
                        color = if (viewModel.formState.mode == 0) MaterialTheme.colors.primary else MaterialTheme.colors.onBackground,
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.subtitle1,
                        fontWeight = if (viewModel.formState.mode == 0) FontWeight.W700 else FontWeight.W400
                    )
                    Spacer(modifier = Modifier.padding(top = AppMargin.dim4))
                }
            }
            Box(modifier = Modifier
                .weight(1.0f)) {
                Column(modifier = Modifier.align(Alignment.Center)) {
                    Text(
                        text = stringResource(id = R.string.strRateDelivery),
                        color = if (viewModel.formState.mode == 1) MaterialTheme.colors.primary else MaterialTheme.colors.onBackground,
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.subtitle1,
                        fontWeight = if (viewModel.formState.mode == 1) FontWeight.W700 else FontWeight.W400
                    )
                    Spacer(modifier = Modifier.padding(top = AppMargin.dim4))
                }
            }
        }

        Divider(color = colorSilver, modifier = Modifier.fillMaxWidth())
    }
}

@Composable
private fun ConstantRateStoreWords(
    viewModel: RateStoreViewModel,
    textOne: String,
    textTwo: String,
    textThree: String,
    textFour: String,
    textFive: String,
){
    Column(modifier = Modifier.fillMaxWidth()) {

        Row(
            modifier = Modifier
                .padding(AppMargin.dim8)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {


            Button(
                onClick = {
                    viewModel.onEvent(RateStoreEvent.BtnOneChanged(!viewModel.formState.btn1))
                },
                shape = RoundedCornerShape(AppCornerShape.corner8),
                colors = ButtonDefaults.buttonColors(
                    backgroundColor =
                    if(viewModel.formState.btn1)
                        MaterialTheme.colors.primary
                    else
                        MaterialTheme.colors.surface
                ),
                modifier = Modifier.wrapContentWidth()
            ) {
                Text(
                    text = textOne,
                    style = MaterialTheme.typography.h2,
                    color =
                    if(viewModel.formState.btn1)
                        colorWhite
                    else
                        MaterialTheme.colors.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.padding(AppMargin.dim8))

            Button(
                onClick = {
                    viewModel.onEvent(RateStoreEvent.BtnTwoChanged(!viewModel.formState.btn2))
                },
                shape = RoundedCornerShape(AppCornerShape.corner8),
                colors = ButtonDefaults.buttonColors(
                    backgroundColor =
                    if(viewModel.formState.btn2)
                        MaterialTheme.colors.primary
                    else
                        MaterialTheme.colors.surface
                ),
                modifier = Modifier.wrapContentWidth()
            ) {
                Text(
                    text = textTwo,
                    style = MaterialTheme.typography.h2,
                    color =
                    if(viewModel.formState.btn2)
                        colorWhite
                    else
                        MaterialTheme.colors.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.padding(AppMargin.dim8))

            Button(
                onClick = {
                    viewModel.onEvent(RateStoreEvent.BtnThreeChanged(!viewModel.formState.btn3))
                },
                shape = RoundedCornerShape(AppCornerShape.corner8),
                colors = ButtonDefaults.buttonColors(
                    backgroundColor =
                    if(viewModel.formState.btn3)
                        MaterialTheme.colors.primary
                    else
                        MaterialTheme.colors.surface
                ),
                modifier = Modifier.wrapContentWidth()
            ) {
                Text(
                    text = textThree,
                    style = MaterialTheme.typography.h2,
                    color =
                    if(viewModel.formState.btn3)
                        colorWhite
                    else
                        MaterialTheme.colors.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

        }


        Row(
            modifier = Modifier
                .padding(AppMargin.dim8)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {

            Button(
                onClick = {
                    viewModel.onEvent(RateStoreEvent.BtnFourChanged(!viewModel.formState.btn4))
                },
                shape = RoundedCornerShape(AppCornerShape.corner8),
                colors = ButtonDefaults.buttonColors(
                    backgroundColor =
                    if(viewModel.formState.btn4)
                        MaterialTheme.colors.primary
                    else
                        MaterialTheme.colors.surface
                ),
                modifier = Modifier.wrapContentWidth()
            ) {
                Text(
                    text = textFour,
                    style = MaterialTheme.typography.h2,
                    color =
                    if(viewModel.formState.btn4)
                        colorWhite
                    else
                        MaterialTheme.colors.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.padding(AppMargin.dim8))

            Button(
                onClick = {
                    viewModel.onEvent(RateStoreEvent.BtnFiveChanged(!viewModel.formState.btn5))
                },
                shape = RoundedCornerShape(AppCornerShape.corner8),
                colors = ButtonDefaults.buttonColors(
                    backgroundColor =
                    if(viewModel.formState.btn5)
                        MaterialTheme.colors.primary
                    else
                        MaterialTheme.colors.surface
                ),
                modifier = Modifier.wrapContentWidth()
            ) {
                Text(
                    text = textFive,
                    style = MaterialTheme.typography.h2,
                    color =
                    if(viewModel.formState.btn5)
                        colorWhite
                    else
                        MaterialTheme.colors.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }


        }

    }
}
