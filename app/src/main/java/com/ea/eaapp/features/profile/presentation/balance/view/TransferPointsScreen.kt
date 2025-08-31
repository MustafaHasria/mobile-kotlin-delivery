package com.ea.eaapp.features.profile.presentation.balance.view

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import com.ea.eaapp.R
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.ea.eaapp.core.component.appbar.CustomAppBarSecondFigure
import com.ea.eaapp.core.component.button.rectangle.CustomRectangleButton
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.*
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.profile.presentation.balance.component.CustomText
import com.ea.eaapp.features.profile.presentation.balance.viewmodel.TransferPointsViewModel
import com.skydoves.orchestra.spinner.Spinner
import com.skydoves.orchestra.spinner.SpinnerProperties

@Composable
fun TransferPointsScreen(
    navController: NavController,
    viewModel: TransferPointsViewModel = hiltViewModel(),
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
) {


    content(
        navController = navController,
        viewModel = viewModel,
        mainViewModel = mainViewModel,
        paddingValues = paddingValues
    )

}


@Composable
private fun content(
    navController: NavController,
    viewModel: TransferPointsViewModel,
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
                title = stringResource(id = R.string.strTransferPoints),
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
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally

            ) {
                Spacer(modifier = androidx.compose.ui.Modifier.padding(AppMargin.dim8))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = AppMargin.dim16)
                ) {
                    Box(modifier = Modifier.weight(0.5f)) {

                        CardInfo(
                            viewModel = viewModel,
                            title = stringResource(id = R.string.strLoyaltyPoint),
                            value = "200",
                            currency = stringResource(id = R.string.strPoint),
                            color = MaterialTheme.colors.onBackground,
                            start = 0.dp,
                            end = AppMargin.dim8
                        )
                    }
                    Box(modifier = Modifier.weight(0.5f)) {

                        CardInfo(
                            viewModel = viewModel,
                            title = stringResource(id = R.string.strBalance),
                            value = "1200",
                            currency = "Aed",
                            color = MaterialTheme.colors.primary,
                            start = AppMargin.dim8,
                            end = 0.dp
                        )

                    }
                }

                Spacer(modifier = androidx.compose.ui.Modifier.padding(AppMargin.dim8))

                Values("150")


                Spacer(modifier = androidx.compose.ui.Modifier.padding(AppMargin.dim16))



                CustomRectangleButton(
                    onClick = {
                        navController.popBackStack()
                    },
                    text = stringResource(id = R.string.strConfirmTransfer),
                    AppMargin.dim20
                )


                Spacer(modifier = androidx.compose.ui.Modifier.padding(AppMargin.dim8))

                Divider(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = AppMargin.dim12), color = colorSilver
                )


                Spacer(modifier = androidx.compose.ui.Modifier.padding(AppMargin.dim8))

                Text(
                    text = stringResource(id = R.string.strPointsPackages),
                    style = MaterialTheme.typography.body2,
                    fontWeight = FontWeight.W500,
                    color = MaterialTheme.colors.onBackground,
                    modifier = Modifier
                        .padding(start = AppMargin.dim16, end = AppMargin.dim16)
                        .align(Alignment.Start),
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1,
                )

                Spacer(modifier = androidx.compose.ui.Modifier.padding(AppMargin.dim8))


                PackageItem(points = "100", balance = "10")
                PackageItem(points = "200", balance = "25")
                PackageItem(points = "300", balance = "35")
                PackageItem(points = "400", balance = "40")
                PackageItem(points = "500", balance = "60")


            }
        }
    }

}


@Composable
private fun CardInfo(
    viewModel: TransferPointsViewModel,
    title: String,
    value: String,
    currency: String,
    color: Color,
    start: Dp,
    end: Dp,
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = start, end = end, top = AppMargin.dim16, bottom = AppMargin.dim16),
        backgroundColor = MaterialTheme.colors.surface,
        shape = RoundedCornerShape(AppCornerShape.corner8),
        elevation = AppElevation.elevation4
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = androidx.compose.ui.Modifier.padding(AppMargin.dim4))
            Text(
                text = title,
                style = MaterialTheme.typography.h1,
                fontWeight = FontWeight.W500,
                color = colorSilver,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = value,
                    style = TextStyle(
                        fontWeight = FontWeight.W700,
                        fontSize = AppText.dim18,
                        fontFamily = fontPoppins,
                        fontStyle = FontStyle.Normal
                    ),
                    color = MaterialTheme.colors.primary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Spacer(modifier = Modifier.padding(AppMargin.dim2))
                Text(
                    text = currency,
                    style = TextStyle(
                        fontWeight = FontWeight.W700,
                        fontSize = AppText.dim18,
                        fontFamily = fontPoppins,
                        fontStyle = FontStyle.Normal
                    ),
                    color = color,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }


            Spacer(modifier = Modifier.padding(AppMargin.dim4))
        }
    }
}


@Composable
private fun Values(value : String) {
    Row(modifier = Modifier.fillMaxWidth(),
    ) {

        Box(Modifier.weight(0.5f)) {

//            DropDownMenu(vehicleType, AppMargin.dim16, AppMargin.dim4)

        }


        Icon(
            painter = painterResource(id = R.drawable.ic_transaction),
            contentDescription = null,
            tint = MaterialTheme.colors.primary,
            modifier = androidx.compose.ui.Modifier
                .size(AppSize.size24)
                .align(Alignment.CenterVertically)
        )


        Box(Modifier.weight(0.5f)) {

            CustomText(text = value)

        }
    }
}


@Composable
private fun DropDownMenu(vehicleType: List<String>, paddingStart: Dp, paddingEnd: Dp) {
    var specimenText by remember { mutableStateOf(vehicleType[0]) }
    Card(
        shape = RoundedCornerShape(AppCornerShape.corner8),
        backgroundColor = MaterialTheme.colors.surface,
        modifier = Modifier
            .fillMaxWidth()
            .height(AppSize.size50)
            .clip(RoundedCornerShape(AppCornerShape.corner8))
            .padding(start = paddingStart, end = paddingEnd)
    ) {
        Box {
            Spinner(
                modifier = Modifier
                    .border(
                        width = 1.dp,
                        shape = RoundedCornerShape(AppCornerShape.corner8),
                        color = MaterialTheme.colors.primary.copy(alpha = 0.3f)
                    )
                    .fillMaxSize()
                    .background(
                        shape = RoundedCornerShape(AppCornerShape.corner8),
                        color = MaterialTheme.colors.surface
                    ),
                itemList = vehicleType,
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
                Spacer(modifier = androidx.compose.ui.Modifier.padding(AppMargin.dim4))
                Text(
                    text = specimenText,
                    color = colorSilver,
                    fontWeight = FontWeight.W600,
                    fontSize = AppText.dim11,
                    fontFamily = fontPoppins,
                    fontStyle = FontStyle.Normal
                )
                Spacer(modifier = Modifier.weight(1.0f))
                Icon(
                    painter = painterResource(id = R.drawable.ic_back),
                    contentDescription = "",
                    modifier = androidx.compose.ui.Modifier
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
private fun PackageItem(
    points: String,
    balance: String,
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = AppMargin.dim16)
            .clip(RoundedCornerShape(0.dp)),
        backgroundColor = MaterialTheme.colors.surface,
    ) {
        Column(modifier = Modifier
            .fillMaxWidth()) {


            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(AppMargin.dim8),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Box(Modifier.weight(0.5f)) {

                    Text(
                        text = "$points Point",
                        style = MaterialTheme.typography.subtitle2,
                        fontWeight = FontWeight.W500,
                        color = MaterialTheme.colors.onBackground,
                        modifier = Modifier.fillMaxWidth(),
                        overflow = TextOverflow.Ellipsis,
                        maxLines = 1,
                        textAlign = TextAlign.Center

                    )

                }

                Box(
                    Modifier.weight(0.5f),
                    Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_transaction),
                        contentDescription = null,
                        tint = MaterialTheme.colors.primary,
                    )
                }

                Box(Modifier.weight(0.5f)) {

                    Text(
                        text = "AED $balance",
                        style = MaterialTheme.typography.subtitle2,
                        fontWeight = FontWeight.W500,
                        color = MaterialTheme.colors.primary,
                        modifier = Modifier.fillMaxWidth(),
                        overflow = TextOverflow.Ellipsis,
                        maxLines = 1,
                        textAlign = TextAlign.Center
                    )

                }
            }
            Divider(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = AppMargin.dim18), color = colorSilver.copy(0.3f)
            )
        }
    }
}