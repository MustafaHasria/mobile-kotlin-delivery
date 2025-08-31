package com.ea.eaapp.features.favorite.presentation.component

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.Icon
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.ea.eaapp.R
import com.ea.eaapp.core.app.Constants
import com.ea.eaapp.core.component.image.CustomImage
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.*
import com.ea.eaapp.features.favorite.domain.model.Restaurant


@Composable
fun ItemFavoriteRestaurant(
    restaurant: Restaurant,
    navController: NavController,
    onClick: (String) -> Unit,
    favoriteOnClick: (Boolean) -> Unit,

    ) {
    var isFavoriteRestaurant by remember {
        mutableStateOf(restaurant.isFavorite)
    }
    val configuration = LocalConfiguration.current
    val url = Constants.IMAGE_PATH_RESTAURANT + restaurant.imageUrl

    Card(
        modifier = Modifier
            .height(getWidth(configuration).dp / 2)
            .fillMaxWidth()
            .padding(
                bottom = AppMargin.dim16,
                start = AppMargin.dim16,
                end = AppMargin.dim16
            )
            .clip(RoundedCornerShape(AppCornerShape.corner8))
            .clickable {
                navController.navigate(AppScreen.RestaurantDetailsScreen.route + "/${restaurant.resturantId}")
            },
        elevation = AppElevation.elevation8,
        shape = RoundedCornerShape(AppCornerShape.corner8),
    ) {
        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            CustomImage(
                url = url,
                painter = null,
                placeHolder = R.drawable.img_restaurant_place_holder,
                contentScale = ContentScale.Crop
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
                    Icon(
                        painter = if (restaurant.isOpen)painterResource(id = R.drawable.ic_open) else painterResource(
                            id = R.drawable.ic_close
                        ),
                        contentDescription = stringResource(id = R.string.strClose),
                        tint = MaterialTheme.colors.primary,
                        modifier = Modifier.size(AppSize.size15)
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim2))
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
                Spacer(modifier = Modifier.padding(AppMargin.dim2))
                Text(
                    text = restaurant.serviceDesc,
                    color = colorWhite,
                    modifier = Modifier.fillMaxWidth(),
                    maxLines = 1,
                    style = MaterialTheme.typography.h2,
                    textDecoration = TextDecoration.Underline,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.padding(AppMargin.dim2))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Start
                ) {
                    //region location
                    Icon(
                        painter = painterResource(id = R.drawable.ic_outline_location),
                        contentDescription = "location",
                        tint = colorGolden,
                        modifier = Modifier.size(AppSize.size15)
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim2))
                    Text(
                        text = "${restaurant.distance} km",
                        style = MaterialTheme.typography.h2,
                        color = colorWhite,
                    )
                    //endregion

                    //region Time

                    Spacer(modifier = Modifier.padding(AppMargin.dim6))

                    Icon(
                        painter = painterResource(id = R.drawable.ic_time),
                        contentDescription = "time",
                        tint = colorGolden,
                        modifier = Modifier.size(AppSize.size15)
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim2))
                    Text(
                        text = "${restaurant.duration} min",
                        style = MaterialTheme.typography.h2,
                        color = colorWhite
                    )

                    //endregion

                    //region Order
                    Spacer(modifier = Modifier.padding(AppMargin.dim6))

                    Icon(
                        painter = painterResource(id = R.drawable.ic_order),
                        contentDescription = "location",
                        tint = colorGolden,
                        modifier = Modifier.size(AppSize.size15)
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim2))
                    Text(
                        text = "${restaurant.noOfOrders} Order",
                        style = MaterialTheme.typography.h2,
                        color = colorWhite,
                        textAlign = TextAlign.Center
                    )
                    //endregion

                    //region Del
                    Spacer(modifier = Modifier.padding(AppMargin.dim6))

                    Icon(
                        painter = painterResource(id = R.drawable.ic_delevary),
                        contentDescription = "location",
                        tint = colorGolden,
                        modifier = Modifier.size(AppSize.size15)
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim2))
                    Text(
                        text = restaurant.priceToDeliver.toString(),
                        style = MaterialTheme.typography.h2,
                        color = colorWhite
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim2))
                    Text(
                        text = restaurant.currency,
                        style = MaterialTheme.typography.h2,
                        color = colorWhite
                    )
                    //endregion
                }
            }

            Box(
                modifier = Modifier
                    .padding(AppMargin.dim16)
                    .background(
                        color = MaterialTheme.colors.surface,
                        shape = CircleShape
                    )
                    .clip(CircleShape)
                    .align(Alignment.TopEnd)
                    .clickable {
                        favoriteOnClick(isFavoriteRestaurant)
                        restaurant.isFavorite = !restaurant.isFavorite
                        isFavoriteRestaurant = restaurant.isFavorite
                    }

            ) {
                    Icon(
                        painter = if (isFavoriteRestaurant)
                            painterResource(id = R.drawable.ic_love1)
                        else
                            painterResource(id = R.drawable.ic_love),
                        contentDescription = "",
                        tint = MaterialTheme.colors.error,
                        modifier = Modifier.padding((AppMargin.dim8))
                    )
            }
        }
    }
}

@Composable
fun ItemFavoriteList(
    restaurant: Restaurant,
    navController: NavController
) {
    val isFavorite = true
    Card(
        modifier = Modifier
            .wrapContentHeight()
            .padding(
                bottom = AppMargin.dim16,
                start = AppMargin.dim16,
                end = AppMargin.dim16
            )
            .clip(RoundedCornerShape(AppCornerShape.corner16))
            .clickable {
                navController.navigate(AppScreen.RestaurantDetailsScreen.route + "/${restaurant.id}")
            },
        elevation = AppElevation.elevation8,
        backgroundColor = MaterialTheme.colors.surface,
        shape = RoundedCornerShape(AppCornerShape.corner16),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            // Image
            Box(
                modifier = Modifier
                    .height(AppSize.size100)
                    .width(AppSize.size125)
            ) {
                AsyncImage(
                    model = Constants.IMAGE_PATH_RESTAURANT + restaurant.imageUrl + ".jpg",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop,
                    contentDescription = ""
                )
            }

            Row {
                Spacer(modifier = Modifier.padding(AppMargin.dim6))
                // Column Info
                Column(modifier = Modifier.weight(1.0f)) {
                    Spacer(modifier = Modifier.padding(AppMargin.dim4))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_close),
                            contentDescription = stringResource(id = R.string.strClose),
                            tint = MaterialTheme.colors.primary,
                            modifier = Modifier.size(AppSize.size15)
                        )
                        Spacer(modifier = Modifier.padding(AppMargin.dim2))
                        Text(
                            text = restaurant.name,
                            style = MaterialTheme.typography.h1,
                            color = MaterialTheme.colors.primary,
                            overflow = TextOverflow.Ellipsis,
                            maxLines = 1
                        )
                        Spacer(modifier = Modifier.weight(1.0f))
                        Icon(
                            painter = painterResource(id = R.drawable.ic_star),
                            contentDescription = null,
                            tint = MaterialTheme.colors.primary,
                            modifier = Modifier.size(AppSize.size15)
                        )
                        Spacer(modifier = Modifier.padding(AppMargin.dim2))
                        Text(
                            text = "4.5",
                            style = MaterialTheme.typography.h1,
                            color = MaterialTheme.colors.primary,
                            overflow = TextOverflow.Ellipsis,
                            maxLines = 1,
                        )
                        Spacer(modifier = Modifier.padding(AppMargin.dim6))
                    }
                    Spacer(modifier = Modifier.padding(AppMargin.dim2))

                    //Name Restaurant
                    Text(
                        text = "Pizza, Chickens, Burger..",
                        color = MaterialTheme.colors.onBackground,
                        modifier = Modifier
                            .fillMaxWidth(),
                        maxLines = 1,
                        style = MaterialTheme.typography.h2,
                        textDecoration = TextDecoration.Underline,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim2))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(modifier = Modifier.weight(1.0f)) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_outline_location),
                                contentDescription = stringResource(id = R.string.strClose),
                                tint = MaterialTheme.colors.onBackground,
                                modifier = Modifier.size(AppSize.size15)
                            )
                            Spacer(modifier = Modifier.padding(AppMargin.dim2))
                            Text(
                                text = "1.1km",
                                style = MaterialTheme.typography.h2,
                                color = MaterialTheme.colors.onBackground,
                                modifier = Modifier.fillMaxWidth(),
                                overflow = TextOverflow.Ellipsis,
                                maxLines = 1
                            )
                        }
                        Row(modifier = Modifier.weight(1.0f)) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_time),
                                contentDescription = stringResource(id = R.string.strClose),
                                tint = MaterialTheme.colors.onBackground,
                                modifier = Modifier.size(AppSize.size15)
                            )
                            Spacer(modifier = Modifier.padding(AppMargin.dim2))
                            Text(
                                text = "20 min",
                                style = MaterialTheme.typography.h2,
                                color = MaterialTheme.colors.onBackground,
                                modifier = Modifier.fillMaxWidth(),
                                overflow = TextOverflow.Ellipsis,
                                maxLines = 1
                            )
                        }
                    }

                    Spacer(modifier = Modifier.padding(AppMargin.dim2))

                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(modifier = Modifier.weight(1.0f)) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_order),
                                contentDescription = stringResource(id = R.string.strClose),
                                tint = MaterialTheme.colors.onBackground,
                                modifier = Modifier.size(AppSize.size15)
                            )
                            Spacer(modifier = Modifier.padding(AppMargin.dim2))
                            Text(
                                text = "+20 Order",
                                style = MaterialTheme.typography.h2,
                                color = MaterialTheme.colors.onBackground,
                                modifier = Modifier.fillMaxWidth(),
                                overflow = TextOverflow.Ellipsis,
                                maxLines = 1
                            )
                        }
                        Row(modifier = Modifier.weight(1.0f)) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_delevary),
                                contentDescription = stringResource(id = R.string.strClose),
                                tint = MaterialTheme.colors.onBackground,
                                modifier = Modifier.size(AppSize.size15)
                            )
                            Spacer(modifier = Modifier.padding(AppMargin.dim2))
                            Text(
                                text = "10 EGP",
                                style = MaterialTheme.typography.h2,
                                color = MaterialTheme.colors.onBackground,
                                modifier = Modifier.fillMaxWidth(),
                                overflow = TextOverflow.Ellipsis,
                                maxLines = 1
                            )
                            Spacer(modifier = Modifier.weight(1.0f))
                            Icon(
                                painter = if (isFavorite) painterResource(id = R.drawable.ic_love)
                                else painterResource(id = R.drawable.ic_love1),
                                contentDescription = null,
                                modifier = Modifier.size(AppSize.size20)
                            )
                            Spacer(modifier = Modifier.padding(AppMargin.dim6))
                        }
                    }
                }
            }
        }
    }
}
