package com.ea.eaapp.features.restaurant.presentation.view.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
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
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.component.button.circle.CustomFloatActionButton
import com.ea.eaapp.core.component.expanded.CustomExpandableCard
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize
import com.ea.eaapp.core.theme.colorSilver
import com.ea.eaapp.features.order.presentation.composable.item.CaptionWithPriceItem
import com.ea.eaapp.features.order.presentation.composable.item.OrderHistoryItem
import com.ea.eaapp.features.order.presentation.composable.style.textStyleOrderHistoryTextAppBar
import com.ea.eaapp.features.restaurant.presentation.restaurants.viewmodel.RestaurantsViewModel


@Composable
fun RateRestaurantScreen(
    navController: NavController,
    viewModel: RestaurantsViewModel = hiltViewModel(),
    paddingValues: PaddingValues,
) {
    Surface(
        color = MaterialTheme.colors.background,
        modifier = Modifier.fillMaxSize()
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(AppMargin.dim16)
                .statusBarsPadding(),

            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                Column {
                    AppBar()
                    Spacer(modifier = Modifier.height(AppSize.size15))
                }
            }
            item {
                Column {
//                    OrderHistoryItem()
                }
                Spacer(modifier = Modifier.height(AppSize.size30))
                Divider(
                    modifier = Modifier.fillMaxWidth(),
                    color = colorSilver,
                )
                CustomExpandableCard(
                    stringResource(id = R.string.orderItems),
                )
                Divider(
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
                            price = "10.2$",
                            placeholder = "(3 Meals)",
                            withPlaceholder = true
                        )
                        Spacer(modifier = Modifier.padding(AppMargin.dim8))

                        CaptionWithPriceItem(
                            stringResource(id = R.string.strDelivery),
                            price = "10.2$",
                            withIcon = true
                        )

                        Spacer(modifier = Modifier.padding(AppMargin.dim8))

                        CaptionWithPriceItem(
                            stringResource(id = R.string.strServiceTax),
                            price = "10.2$",
                            withIcon = true
                        )

                        Spacer(modifier = Modifier.padding(AppMargin.dim8))

                        CaptionWithPriceItem(
                            stringResource(id = R.string.strDigitalPaymentTax),
                            price = "10.2$",
                            withIcon = true
                        )
                        Spacer(modifier = Modifier.padding(AppMargin.dim8))

                        CaptionWithPriceItem(
                            stringResource(id = R.string.strTotal),
                            price = "10.2$",
                        )
                    }
                }
                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                Divider(
                    modifier = Modifier.fillMaxWidth(),
                    color = colorSilver,
                )

            }
            item {
                Spacer(modifier = Modifier.padding(paddingValues))
            }

        }
    }

}

@Composable
private fun AppBar() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        CustomFloatActionButton(
            painter = painterResource(id = R.drawable.ic_back),
            iconColor = MaterialTheme.colors.onBackground,
            iconSize = AppSize.size15,
            onClick = {},
            withBorder = 1
        )
        Text(
            text = "Completed Order",
            style = textStyleOrderHistoryTextAppBar,
            color = MaterialTheme.colors.onBackground,
        )
        CustomFloatActionButton(
            painter = painterResource(id = R.drawable.ic_notification),
            iconColor = MaterialTheme.colors.onBackground,
            onClick = {},
            withBorder = 1
        )
    }
}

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

