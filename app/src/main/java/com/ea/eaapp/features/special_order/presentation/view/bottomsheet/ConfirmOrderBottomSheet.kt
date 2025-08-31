package com.ea.eaapp.features.special_order.presentation.view.bottomsheet

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.component.button.CustomTwoButtonLarge
import com.ea.eaapp.core.component.divider.CustomDivider
import com.ea.eaapp.core.component.expanded.CustomExpandableCard1
import com.ea.eaapp.core.theme.*
import com.ea.eaapp.features.special_order.presentation.component.OrderWhatYouNeed
import kotlinx.coroutines.CoroutineScope

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun ConfirmOrderBottomSheet(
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
                text = stringResource(id = R.string.strConfirmYourOrder),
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

            Spacer(modifier = Modifier.padding(AppMargin.dim4))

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

            //region Button

            Spacer(modifier = Modifier.padding(AppMargin.dim8))

            CustomTwoButtonLarge(
                onClick1 = { },
                onClick2 = { },
                text1 = stringResource(id = R.string.strConfirm),
                text2 = stringResource(id = R.string.strCancel)
            )

            Spacer(modifier = Modifier.padding(AppMargin.dim8))

            //endregion
        }
    }
}
