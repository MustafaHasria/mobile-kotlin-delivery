package com.ea.eaapp.features.special_order.presentation.view.screen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.ea.eaapp.R
import com.ea.eaapp.core.component.appbar.CustomAppBarSecondFigure
import com.ea.eaapp.core.component.divider.CustomDivider
import com.ea.eaapp.core.component.textfield.CustomTextFieldApp
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.AppCornerShape
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize
import com.ea.eaapp.core.theme.colorWhite
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.search.presentation.search.viewmodel.SearchViewModel
import com.ea.eaapp.features.special_order.presentation.view.dialog.OrderCancelDialog

@Composable
fun ReceivedOffersScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    viewModel: SearchViewModel = hiltViewModel(),
    paddingValues: PaddingValues
) {
    Content(navController, viewModel, paddingValues)
}

@Composable
private fun Content(
    navController: NavController,
    viewModel: SearchViewModel,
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
            CustomAppBarSecondFigure(
                title = stringResource(id = R.string.strReceivedOffers),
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
            ) {
                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                //region Tips

                RowTitle(title = stringResource(id = R.string.strTips))

                Spacer(modifier = Modifier.padding(AppMargin.dim4))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(horizontal = AppMargin.dim16)
                ) {
                    Box(modifier = Modifier.weight(1.0f)) {
                        CustomTextFieldApp(
                            placeholder = stringResource(id = R.string.strAddTipsHere),
                            padding = 0.dp,
                            isText = true,
                            isDone = false
                        )
                    }
                    Spacer(modifier = Modifier.padding(AppMargin.dim4))
                    Button(
                        onClick = { },
                        colors = ButtonDefaults.buttonColors(
                            backgroundColor = MaterialTheme.colors.primary
                        ),
                        shape = RoundedCornerShape(AppCornerShape.corner8),
                        modifier = Modifier
                            .wrapContentWidth()
                            .height(AppSize.size48)
                    ) {
                        Text(
                            text = stringResource(id = R.string.strAddTips),
                            color = colorWhite,
                            style = MaterialTheme.typography.caption
                        )
                    }
                }

                //endregion

                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                //region Divider

                CustomDivider()

                //endregion

                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                //region Received Offers

                RowTitle(title = stringResource(id = R.string.strReceivedOffers))

                Spacer(modifier = Modifier.padding(AppMargin.dim4))

                ItemReceivedOffers(navController)
                ItemReceivedOffers(navController)
                ItemReceivedOffers(navController)
                ItemReceivedOffers(navController)
                ItemReceivedOffers(navController)

                //endregion
            }

        }
    }
}

@Composable
private fun RowTitle(title: String) {
    Text(
        text = title,
        color = MaterialTheme.colors.onBackground,
        style = MaterialTheme.typography.subtitle2,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = AppMargin.dim16),
        maxLines = 1,
        overflow = TextOverflow.Ellipsis
    )
}

@Composable
private fun ItemReceivedOffers(navController: NavController) {
    val showDialog = remember { mutableStateOf(false) }

    if (showDialog.value) {
        OrderCancelDialog(
            setShowDialog = { showDialog.value = it }) {
        }
    }
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = AppMargin.dim16)
            .padding(bottom = AppMargin.dim16),
        backgroundColor = MaterialTheme.colors.surface,
        shape = RoundedCornerShape(AppCornerShape.corner16),
    ) {
        Row(modifier = Modifier.padding(AppMargin.dim12)) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(20.dp))
                    .size(AppSize.size48)
            ) {
                AsyncImage(
                    model = "",
                    contentScale = ContentScale.Crop,
                    contentDescription = "",
                    modifier = Modifier.fillMaxSize()
                )
            }
            Spacer(modifier = Modifier.padding(AppMargin.dim6))
            Column(modifier = Modifier.weight(1.0f)) {

                //region Title

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "Guy Hawkins",
                        color = MaterialTheme.colors.primary,
                        maxLines = 1,
                        style = MaterialTheme.typography.h1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim4))
                    Icon(
                        painter = painterResource(id = R.drawable.ic_star),
                        contentDescription = null,
                        modifier = Modifier.size(AppSize.size15),
                        tint = MaterialTheme.colors.primary
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim2))
                    Text(
                        text = "4.5",
                        color = MaterialTheme.colors.onBackground,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                //endregion

                //region Info

                Spacer(modifier = Modifier.padding(AppMargin.dim4))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Row(
                        modifier = Modifier.weight(1.0f),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_delevary),
                            contentDescription = null,
                            modifier = Modifier.size(AppSize.size15),
                            tint = MaterialTheme.colors.primary
                        )
                        Spacer(modifier = Modifier.padding(AppMargin.dim2))
                        Text(
                            text = "10 EGP",
                            style = MaterialTheme.typography.h2,
                            color = MaterialTheme.colors.onBackground,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    Row(
                        modifier = Modifier.weight(1.0f),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_outline_location),
                            contentDescription = null,
                            modifier = Modifier.size(AppSize.size15),
                            tint = MaterialTheme.colors.primary
                        )
                        Spacer(modifier = Modifier.padding(AppMargin.dim2))
                        Text(
                            text = "1.1 Km away",
                            style = MaterialTheme.typography.h2,
                            color = MaterialTheme.colors.onBackground,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    Row(
                        modifier = Modifier.weight(1.0f),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_time),
                            contentDescription = null,
                            modifier = Modifier.size(AppSize.size15),
                            tint = MaterialTheme.colors.primary
                        )
                        Spacer(modifier = Modifier.padding(AppMargin.dim2))
                        Text(
                            text = "20 min",
                            style = MaterialTheme.typography.h2,
                            color = MaterialTheme.colors.onBackground,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
                Spacer(modifier = Modifier.padding(AppMargin.dim4))

                //endregion

                //region Buttons

                Row {
                    Button(
                        onClick = {
                            showDialog.value = true
                        },
                        modifier = Modifier.weight(1.0f),
                        shape = RoundedCornerShape(AppCornerShape.corner8),
                        colors = ButtonDefaults.buttonColors(
                            backgroundColor = MaterialTheme.colors.secondary,
                            contentColor = MaterialTheme.colors.onBackground
                        ),
                        border = BorderStroke(
                            width = 1.dp,
                            color = MaterialTheme.colors.primary,
                        ),
                        elevation = ButtonDefaults.elevation(
                            defaultElevation = 0.dp
                        )
                    ) {
                        Text(
                            text = stringResource(id = R.string.strReject),
                            style = MaterialTheme.typography.caption
                        )
                    }
                    Spacer(modifier = Modifier.padding(AppMargin.dim4))
                    Button(
                        onClick = {
                            navController.navigate(AppScreen.OrderDetailsScreen.route)
                        },
                        modifier = Modifier.weight(1.0f),
                        colors = ButtonDefaults.buttonColors(
                            backgroundColor = MaterialTheme.colors.primary,
                            contentColor = colorWhite
                        ),
                        shape = RoundedCornerShape(AppCornerShape.corner8),
                        elevation = ButtonDefaults.elevation(
                            defaultElevation = 0.dp
                        )
                    ) {
                        Text(
                            text = stringResource(id = R.string.strAccept),
                            style = MaterialTheme.typography.caption
                        )
                    }
                }

                //endregion
            }
        }
    }
}


