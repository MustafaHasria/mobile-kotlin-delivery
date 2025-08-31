package com.ea.eaapp.core.component.item.combooffer

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.Icon
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.ea.eaapp.R
import com.ea.eaapp.core.theme.*
import com.ea.eaapp.features.restaurant.domain.model.Restaurant

@Composable
fun ItemComboOfferCard(
    restaurant: Restaurant
) {
    val configuration = LocalConfiguration.current
    Card(
        modifier = Modifier
            .height(getWidth(configuration).dp / 2)
            .fillMaxWidth()
            .padding(
                bottom = AppMargin.dim16,
                start = AppMargin.dim16,
                end = AppMargin.dim16
            ),
        elevation = AppElevation.elevation8,
        shape = RoundedCornerShape(AppCornerShape.corner8),
    ) {
        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            AsyncImage(
                model = restaurant.imageUrl,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.FillBounds,
                contentDescription = ""
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                colorBlack.copy(alpha = 0.1f),
                                colorBlack.copy(alpha = 0.2f),
                                colorBlack.copy(alpha = 0.3f),
                                colorBlack.copy(alpha = 0.4f),
                                colorBlack.copy(alpha = 0.5f),
                                colorBlack.copy(alpha = 0.6f),
                            )
                        )
                    )
            )
            Column(
                modifier = Modifier
                    .wrapContentHeight()
                    .fillMaxWidth()
                    .padding(AppMargin.dim16)
                    .align(Alignment.BottomStart)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Start
                ) {
                    Text(
                        text = restaurant.name,
                        style = MaterialTheme.typography.h1,
                        color = colorGolden
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim4))
                    Icon(
                        painter = painterResource(id = R.drawable.ic_star),
                        contentDescription = "Star",
                        tint = colorGolden,
                        modifier = Modifier.size(AppSize.size15)
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim2))
                    Text(
                        text = restaurant.rating.toString(),
                        style = MaterialTheme.typography.h1,
                        color = colorWhite
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Start
                ) {
                    //region Order
                    Icon(
                        painter = painterResource(id = R.drawable.ic_order),
                        contentDescription = "order",
                        tint = colorGolden,
                        modifier = Modifier.size(AppSize.size15)
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim2))
                    Text(
                        text = "+20 Order",
                        style = MaterialTheme.typography.h2,
                        color = colorWhite
                    )
                    //endregion

                    //region Del
                    Spacer(modifier = Modifier.padding(AppMargin.dim6))
                    Icon(
                        painter = painterResource(id = R.drawable.ic_fire),
                        contentDescription = "fire",
                        tint = colorGolden,
                        modifier = Modifier.size(AppSize.size15)
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim2))
                    Text(
                        text = "125 KCAL",
                        style = MaterialTheme.typography.h2,
                        color = colorWhite
                    )
                    //endregion
                }
            }

            Box(
                modifier = Modifier
                    .background(
                        color = MaterialTheme.colors.surface,
                        shape = RoundedCornerShape(topStart = AppCornerShape.corner4)
                    )
                    .align(Alignment.BottomEnd)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(AppMargin.dim4)
                ) {
                    Text(
                        text = "20%",
                        style = MaterialTheme.typography.h2,
                        color = MaterialTheme.colors.onBackground
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim2))
                    Text(
                        text = stringResource(id = R.string.strOffer),
                        style = MaterialTheme.typography.h2,
                        color = MaterialTheme.colors.onBackground
                    )
                }
            }
        }
    }
}

@Composable
fun ItemComboOfferList(
    restaurant: Restaurant
) {
    val configuration = LocalConfiguration.current
    Card(
        modifier = Modifier
            .wrapContentHeight()
            .padding(
                bottom = AppMargin.dim16,
                start = AppMargin.dim16,
                end = AppMargin.dim16
            ),
        elevation = AppElevation.elevation8,
        backgroundColor = MaterialTheme.colors.surface,
        shape = RoundedCornerShape(AppCornerShape.corner16),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Image
            Box(
                modifier = Modifier
                    .height(AppSize.size100)
                    .width(AppSize.size125)
            ) {
                AsyncImage(
                    model = restaurant.imageUrl,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop,
                    contentDescription = ""
                )
            }

            Column(
                modifier = Modifier
                    .weight(1.0f)
                    .fillMaxHeight()
                    .padding(AppMargin.dim12),
                verticalArrangement = Arrangement.Center
            ) {
                Spacer(modifier = Modifier.padding(AppMargin.dim6))
                //Name Restaurant And Rate
                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = restaurant.name,
                        style = MaterialTheme.typography.h1,
                        color = MaterialTheme.colors.primary,
                        overflow = TextOverflow.Ellipsis,
                        maxLines = 1,
                        modifier = Modifier.weight(441.0f)
                    )
                    Row {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_star),
                            contentDescription = stringResource(id = R.string.strClose),
                            tint = MaterialTheme.colors.primary,
                            modifier = Modifier.size(AppSize.size15)
                        )
                        Spacer(modifier = Modifier.padding(AppMargin.dim2))
                        Text(
                            text = "4.5",
                            color = MaterialTheme.colors.onBackground,
                            style = MaterialTheme.typography.h1,
                            overflow = TextOverflow.Ellipsis,
                            maxLines = 1
                        )
                    }
                }

                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(modifier = Modifier.weight(1.0f)) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_order),
                            contentDescription = stringResource(id = R.string.strClose),
                            tint = MaterialTheme.colors.primary,
                            modifier = Modifier.size(AppSize.size15)
                        )
                        Spacer(modifier = Modifier.padding(AppMargin.dim2))
                        Text(
                            text = "+20 Order",
                            color = MaterialTheme.colors.onBackground,
                            style = MaterialTheme.typography.h2,
                            modifier = Modifier.fillMaxWidth(),
                            overflow = TextOverflow.Ellipsis,
                            maxLines = 1
                        )
                    }
                    Row(modifier = Modifier.weight(1.0f)) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_fire),
                            contentDescription = stringResource(id = R.string.strClose),
                            tint = MaterialTheme.colors.primary,
                            modifier = Modifier.size(AppSize.size15)
                        )
                        Spacer(modifier = Modifier.padding(AppMargin.dim2))
                        Text(
                            text = "125 KCAL",
                            style = MaterialTheme.typography.h2,
                            color = MaterialTheme.colors.onBackground,
                            modifier = Modifier.fillMaxWidth(),
                            overflow = TextOverflow.Ellipsis,
                            maxLines = 1
                        )
                    }
                }
            }
        }
    }
}