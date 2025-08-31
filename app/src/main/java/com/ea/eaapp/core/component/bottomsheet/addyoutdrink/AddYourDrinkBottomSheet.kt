package com.ea.eaapp.core.component.bottomsheet.addyoutdrink

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.ea.eaapp.R
import com.ea.eaapp.core.component.CustomCounter
import com.ea.eaapp.core.component.button.rectangle.CustomRectangleButton
import com.ea.eaapp.core.theme.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun AddYourDrinkBottomSheet(
    sheetState: ModalBottomSheetState,
    scope: CoroutineScope
) {
    val configuration = LocalConfiguration.current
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
                        painter = painterResource(id = R.drawable.ic_drink),
                        contentDescription = "",
                        tint = MaterialTheme.colors.primary,
                        modifier = Modifier.size(AppSize.size25)
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim4))
                    Text(
                        text = stringResource(id = R.string.strAddYourDrink),
                        style = textStyleAddYourDrinkBottomSheetTitle,
                        color = MaterialTheme.colors.onBackground,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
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

            Spacer(modifier = Modifier.padding(AppMargin.dim4))
            Box(
                modifier = Modifier
                    .height(1.dp)
                    .fillMaxWidth()
                    .padding(horizontal = AppMargin.dim16)
                    .background(color = colorSilver)
            )
            Spacer(modifier = Modifier.padding(AppMargin.dim8))

            //region Image & Info

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = AppMargin.dim16)
            ) {
                Card(
                    shape = RoundedCornerShape(AppCornerShape.corner8),
                    modifier = Modifier.size((getWidth(configuration) * 0.33).dp)
                ) {
                    AsyncImage(
                        model = pepsi,
                        contentDescription = "Drink",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                shape = RoundedCornerShape(AppCornerShape.corner8),
                                color = colorSilver
                            )
                    )
                }
                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                Column {
                    Text(
                        text = "Pepsi",
                        style = textStyleAddYourDrinkBottomSheetDrinkName,
                        color = MaterialTheme.colors.primary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_star),
                            contentDescription = "Star",
                            modifier = Modifier.size(AppSize.size15)
                        )
                        Spacer(modifier = Modifier.padding(AppMargin.dim2))
                        Text(
                            text = "4.5",
                            style = textStyleAddYourDrinkBottomSheetRateValue,
                            color = MaterialTheme.colors.onBackground,
                            overflow = TextOverflow.Ellipsis,
                            maxLines = 1,
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_fire),
                            contentDescription = "Fire",
                            modifier = Modifier.size(AppSize.size15)
                        )
                        Spacer(modifier = Modifier.padding(AppMargin.dim2))
                        Text(
                            text = "125 KCAL",
                            style = textStyleAddYourDrinkBottomSheetRateValue,
                            color = MaterialTheme.colors.onBackground,
                            overflow = TextOverflow.Ellipsis,
                            maxLines = 1,
                        )
                    }
                }
            }

            //endregion

            //region Add Note

            Spacer(modifier = Modifier.padding(AppMargin.dim8))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = AppMargin.dim16)
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_edit),
                    contentDescription = "Edit",
                    modifier = Modifier.size(AppSize.size20),
                    tint = MaterialTheme.colors.primary
                )
                Spacer(modifier = Modifier.padding(AppMargin.dim2))
                Text(
                    text = stringResource(id = R.string.strAddNote),
                    style = textStyleLocationAddNote,
                    textDecoration = TextDecoration.Underline,
                    color = MaterialTheme.colors.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Spacer(modifier = Modifier.padding(AppMargin.dim8))

            //endregion

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                CustomCounter()
            }

            Spacer(modifier = Modifier.padding(AppMargin.dim8))

            CustomRectangleButton(
                onClick = { },
                text = stringResource(id = R.string.strAddToCart)
            )

            Spacer(modifier = Modifier.padding(AppMargin.dim8))

        }
    }
}

//region todo remove it when connect with api

private val pepsi =
    "https://images.unsplash.com/photo-1629203851122-3726ecdf080e?ixlib=rb-4.0.3&ixid=MnwxMjA3fDB8MHxzZWFyY2h8MXx8cGVwc2l8ZW58MHx8MHx8&w=1000&q=80"
//endregion