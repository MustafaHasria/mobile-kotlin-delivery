package com.ea.eaapp.core.component.bottomsheet.location

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import com.ea.eaapp.R
import com.ea.eaapp.core.component.button.rectangle.CustomRectangleButton
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize
import com.ea.eaapp.core.theme.colorSilver
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun LocationBottomSheet(
    sheetState: ModalBottomSheetState,
    scope: CoroutineScope
) {
    Surface(
        color = MaterialTheme.colors.background,
        modifier = Modifier
            .wrapContentHeight()
            .fillMaxWidth()
    ) {
        Column(
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start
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

            Spacer(modifier = Modifier.padding(AppMargin.dim4))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = AppMargin.dim16),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_outline_location),
                        contentDescription = "location",
                        tint = MaterialTheme.colors.primary,
                        modifier = Modifier.size(AppSize.size20)
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim4))
                    Text(
                        text = stringResource(id = R.string.strLocation),
                        style = textStyleLocationTitle,
                        color = MaterialTheme.colors.onBackground,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Icon(
                    painter = painterResource(id = R.drawable.ic_add),
                    contentDescription = "close",
                    tint = MaterialTheme.colors.onBackground,
                    modifier = Modifier
                        .size(AppSize.size20)
                        .graphicsLayer {
                            rotationZ = 45f
                        }
                        .clickable {
                            scope.launch {
                                sheetState.hide()
                            }
                        }
                )

            }

            Spacer(modifier = Modifier.padding(AppMargin.dim8))

            //region Restaurant location

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.padding(horizontal = AppMargin.dim16)
            ) {
                Text(
                    text = stringResource(id = R.string.strRestaurantLocation),
                    color = MaterialTheme.colors.onBackground,
                    style = textStyleLocationItemName,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.weight(1.0f))
                Text(
                    text = "23280 Ebraska St",
                    color = MaterialTheme.colors.primary,
                    style = textStyleLocationItemValue,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.padding(AppMargin.dim2))

            //endregion

            //region Delivery to

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.padding(horizontal = AppMargin.dim16)
            ) {
                Text(
                    text = stringResource(id = R.string.strDeliveryTo),
                    color = MaterialTheme.colors.onBackground,
                    style = textStyleLocationItemName,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.weight(1.0f))
                Text(
                    text = "711-2880 Nulla St",
                    color = MaterialTheme.colors.primary,
                    style = textStyleLocationItemValue,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.padding(AppMargin.dim2))

            //endregion

            //region Distance

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.padding(horizontal = AppMargin.dim16)
            ) {
                Text(
                    text = stringResource(id = R.string.strDistance),
                    color = MaterialTheme.colors.onBackground,
                    style = textStyleLocationItemName,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.weight(1.0f))
                Text(
                    text = "1.2 K.M",
                    color = MaterialTheme.colors.primary,
                    style = textStyleLocationItemValue,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            //endregion

            //region Map

            Image(
                painter = painterResource(id = R.drawable.img_map),
                contentDescription = "",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(AppSize.size150)
                    .padding(
                        AppMargin.dim16
                    )
            )

            //endregion

            //region Button

            CustomRectangleButton(
                onClick = { },
                text = stringResource(id = R.string.strOpenRestaurantLocation)
            )
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
            //endregion

        }
    }
}