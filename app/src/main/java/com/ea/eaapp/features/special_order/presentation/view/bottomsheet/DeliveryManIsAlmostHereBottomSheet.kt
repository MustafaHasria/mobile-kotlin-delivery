package com.ea.eaapp.features.special_order.presentation.view.bottomsheet

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.component.button.rectangle.CustomRectangleButton
import com.ea.eaapp.core.component.divider.CustomDivider
import com.ea.eaapp.core.component.expanded.CustomExpandableCard1
import com.ea.eaapp.core.theme.*
import com.ea.eaapp.features.special_order.presentation.component.OrderWhatYouNeed
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun DeliveryManIsAlmostHereBottomSheet(
    navController: NavController,
    sheetState: ModalBottomSheetState,
    scope: CoroutineScope
) {
    Content()
}

@Composable
private fun Content() {
    Surface(
        color = MaterialTheme.colors.background,
        modifier = Modifier
            .wrapContentHeight()
            .fillMaxWidth()
    ) {
        Column(
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start,
        ) {
            Spacer(modifier = Modifier.padding(AppMargin.dim4))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Box(
                    modifier = Modifier
                        .width(AppMargin.dim50)
                        .height(AppMargin.dim4)
                        .background(color = colorSilver)
                )
            }

            Spacer(modifier = Modifier.padding(AppMargin.dim8))

            Text(
                text = stringResource(id = R.string.strDeliveryManIsAlmostHere),
                style = MaterialTheme.typography.subtitle2,
                fontWeight = FontWeight.W600,
                color = MaterialTheme.colors.onBackground,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = AppMargin.dim16)
            )

            Spacer(modifier = Modifier.padding(AppMargin.dim4))

            CustomDivider()

            Spacer(modifier = Modifier.padding(AppMargin.dim4))

            //region Order What You Need

            OrderWhatYouNeed()

            //endregion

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

            //region Timer

            Timer()

            //endregion

            //region Button

            Spacer(modifier = Modifier.padding(AppMargin.dim8))
            CustomRectangleButton(
                onClick = { /*TODO*/ },
                text = stringResource(id = R.string.strTrackYourOrder)
            )
            Spacer(modifier = Modifier.padding(AppMargin.dim8))

            //endregion
        }
    }
}

@Composable
private fun Timer() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = AppMargin.dim16),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(id = R.string.strEstimatedTimeRemaining),
            style = MaterialTheme.typography.body1,
            color = colorSilver
        )

        CircleProgress()
    }
}

@Composable
private fun CircleProgress() {
    var ticks by remember { mutableStateOf(300) }
    LaunchedEffect(Unit) {
        while (ticks != 0) {
            delay(1000)
            ticks--
        }
    }
    Box {
        CircularProgressIndicator(
            progress = 1.0f,
            modifier = Modifier.size(size = AppSize.size100),
            color = colorSilver,
            strokeWidth = 6.dp
        )

        CircularProgressIndicator(
            progress = ticks * (1.0f / 300.0f),
            modifier = Modifier.size(size = AppSize.size100),
            color = MaterialTheme.colors.primary,
            strokeWidth = 6.dp
        )
        Column(
            modifier = Modifier.align(Alignment.Center),
        ) {
            Row {
                val min = if ((ticks / 60) in 0..9) "0${ticks / 60}" else "${ticks / 60}"
                Text(
                    text = min,
                    color = MaterialTheme.colors.onBackground,
                    style = MaterialTheme.typography.body1
                )
                Text(
                    text = " : ",
                    color = MaterialTheme.colors.onBackground,
                    style = MaterialTheme.typography.body1
                )
                val sec = if ((ticks % 60) in 0..9) "0${ticks % 60}" else "${ticks % 60}"
                Text(
                    text = sec,
                    style = MaterialTheme.typography.body1,
                    color = MaterialTheme.colors.onBackground
                )
            }
            Row {
                Text(
                    text = "Min",
                    style = MaterialTheme.typography.body1,
                    color = colorSilver
                )
                Spacer(modifier = Modifier.padding(AppMargin.dim4))
                Text(
                    text = "Sec",
                    style = MaterialTheme.typography.body1,
                    color = colorSilver
                )
            }
        }
    }
}
