package com.ea.eaapp.features.restaurant.presentation.component.item

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.Icon
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.compose.rememberAsyncImagePainter
import coil.request.ImageRequest
import com.ea.eaapp.R
import com.ea.eaapp.core.app.AppPreferences
import com.ea.eaapp.core.app.Constants
import com.ea.eaapp.core.theme.*
import com.ea.eaapp.features.restaurant.domain.model.RestaurantMeal
import com.ea.eaapp.features.restaurant.domain.model.RestaurantProduct

@Composable
fun ItemRestaurantMealCard(
    item: RestaurantMeal,
    onClick: (RestaurantProduct) -> Unit
) {
    val configuration = LocalConfiguration.current

    Column(modifier = Modifier.fillMaxWidth()) {
        if (item.products.isNotEmpty()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = AppMargin.dim16),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = item.categoryName,
                    style = MaterialTheme.typography.h1,
                    color = MaterialTheme.colors.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.padding(AppMargin.dim4))

                Text(
                    text = "(${item.products.size} ${item.categoryName})",
                    style = MaterialTheme.typography.body1,
                    color = colorSilver,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Spacer(modifier = Modifier.padding(AppMargin.dim4))
            item.products.forEach {
                val url = Constants.IMAGE_PATH_PRODUCT + it.imageUrl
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
                        .clickable { onClick(it) },
                    elevation = AppElevation.elevation8,
                    shape = RoundedCornerShape(AppCornerShape.corner8),
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize()
                    ) {
                        AsyncImage(
                            model = url,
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
                                    text = it.name,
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
                                    text = it.rate.toString(),
                                    style = MaterialTheme.typography.h1,
                                    color = colorWhite
                                )
                            }
                            Spacer(modifier = Modifier.padding(AppMargin.dim2))
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Start
                            ) {
                                Icon(
                                    painter = painterResource(id = R.drawable.ic_order),
                                    contentDescription = "location",
                                    tint = colorGolden,
                                    modifier = Modifier.size(AppSize.size15)
                                )
                                Spacer(modifier = Modifier.padding(AppMargin.dim2))
                                Text(
                                    text = it.numOfOrders.toString() + " " + stringResource(id = R.string.strOrder),
                                    style = MaterialTheme.typography.h2,
                                    color = colorWhite,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )

                                Spacer(modifier = Modifier.padding(AppMargin.dim6))

                                Icon(
                                    painter = painterResource(id = R.drawable.ic_fire),
                                    contentDescription = "time",
                                    tint = colorGolden,
                                    modifier = Modifier.size(AppSize.size15)
                                )
                                Spacer(modifier = Modifier.padding(AppMargin.dim2))
                                Text(
                                    text = it.cal.toString() + " " +  stringResource(id = R.string.strKCAL),
                                    style = MaterialTheme.typography.h2,
                                    color = colorWhite,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )

                                Spacer(modifier = Modifier.weight(1.0f))
                                Text(
                                    text = "EGP ${it.price}",
                                    color = MaterialTheme.colors.primary,
                                    style = MaterialTheme.typography.h1,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ItemRestaurantMealList(
    item: RestaurantMeal,
    onClick: (RestaurantProduct) -> Unit
) {
    val context = LocalContext.current
    Column(modifier = Modifier.fillMaxWidth()) {
        if (item.products.isNotEmpty()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = AppMargin.dim16),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = item.categoryName,
                    style = MaterialTheme.typography.h1,
                    color = MaterialTheme.colors.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.padding(AppMargin.dim4))

                Text(
                    text = "(${item.products.size} ${item.categoryName})",
                    style = MaterialTheme.typography.body1,
                    color = colorSilver,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Spacer(modifier = Modifier.padding(AppMargin.dim4))
            item.products.forEach {
                val url = Constants.IMAGE_PATH_PRODUCT + it.imageUrl
                val image = rememberAsyncImagePainter(
                    model = ImageRequest.Builder(context)
                        .diskCacheKey(url)
                        .memoryCacheKey(url)
                        .data(url)
                        .build(),
                    placeholder = painterResource(id = R.drawable.img_restaurant_place_holder),
                    error = painterResource(id = R.drawable.img_restaurant_place_holder),
                )
                Card(
                    modifier = Modifier
                        .wrapContentHeight()
                        .fillMaxWidth()
                        .padding(
                            bottom = AppMargin.dim16,
                            start = AppMargin.dim16,
                            end = AppMargin.dim16
                        )
                        .clip(RoundedCornerShape(AppCornerShape.corner8))
                        .clickable { onClick(it) },
                    elevation = AppElevation.elevation8,
                    shape = RoundedCornerShape(AppCornerShape.corner8),
                ) {
                   Row(modifier = Modifier.fillMaxWidth()) {
                       // Image
                       Box(
                           modifier = Modifier
                               .height(AppSize.size100)
                               .width(AppSize.size125)
                       ) {
                           Image(
                               painter = image,
                               modifier = Modifier.fillMaxSize(),
                               contentScale = ContentScale.Crop,
                               contentDescription = null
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
                                   Text(
                                       text = it.name,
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
                                       text = it.rate.toString(),
                                       style = MaterialTheme.typography.h1,
                                       color = MaterialTheme.colors.primary,
                                       overflow = TextOverflow.Ellipsis,
                                       maxLines = 1,
                                   )
                                   Spacer(modifier = Modifier.padding(AppMargin.dim6))
                               }

                               Spacer(modifier = Modifier.padding(AppMargin.dim2))

                               Row(
                                   modifier = Modifier.weight(1.0f),
                                   verticalAlignment = Alignment.CenterVertically
                               ) {
                                   Icon(
                                       painter = painterResource(id = R.drawable.ic_order),
                                       contentDescription = null,
                                       tint = MaterialTheme.colors.onSurface,
                                       modifier = Modifier.size(AppSize.size15)
                                   )
                                   Spacer(modifier = Modifier.padding(AppMargin.dim2))
                                   Text(
                                       text = it.numOfOrders.toString() + " " + stringResource(id = R.string.strOrders),
                                       style = MaterialTheme.typography.h2,
                                       color = MaterialTheme.colors.onSurface,
                                       modifier = Modifier.weight(1.0f),
                                       overflow = TextOverflow.Ellipsis,
                                       maxLines = 1
                                   )
                               }

                               Spacer(modifier = Modifier.padding(AppMargin.dim2))

                               Row(
                                   modifier = Modifier.weight(1.0f),
                                   verticalAlignment = Alignment.CenterVertically
                               ) {
                                   Icon(
                                       painter = painterResource(id = R.drawable.ic_fire),
                                       contentDescription = null,
                                       tint = MaterialTheme.colors.onSurface,
                                       modifier = Modifier.size(AppSize.size15)
                                   )
                                   Spacer(modifier = Modifier.padding(AppMargin.dim2))
                                   Text(
                                       text = it.cal.toString() + " " + stringResource(id = R.string.strKCAL),
                                       style = MaterialTheme.typography.h2,
                                       color = MaterialTheme.colors.onSurface,
                                       modifier = Modifier.weight(1.0f),
                                       overflow = TextOverflow.Ellipsis,
                                       maxLines = 1
                                   )
                               }
                           }
                       }
                   }
                }
            }
        }
    }
}

//@Composable
//fun ItemProductRestaurant(
//    product: RestaurantProduct,
//    onClick:() -> Unit,
//    index: Int,
//    products: List<RestaurantProduct>
//) {
//    val configuration = LocalConfiguration.current
//    Column {
//        if (index == 0) {
//            CategoryName(product.categName, 3)
//            Spacer(modifier = Modifier.padding(AppMargin.dim4))
//        } else if (index > 0 && product.categName == products[index - 1].categName) {
//        } else {
//            CategoryName(product.categName,3)
//            Spacer(modifier = Modifier.padding(AppMargin.dim4))
//        }
//        Card(
//            modifier = Modifier
//                .height(getWidth(configuration).dp / 2)
//                .fillMaxWidth()
//                .padding(
//                    bottom = AppMargin.dim16,
//                    start = AppMargin.dim16,
//                    end = AppMargin.dim16
//                )
//                .clip(RoundedCornerShape(AppCornerShape.corner8))
//                .clickable { onClick() },
//            elevation = AppElevation.elevation8,
//            shape = RoundedCornerShape(AppCornerShape.corner8),
//        ) {
//            Box(
//                modifier = Modifier.fillMaxSize()
//            ) {
//                AsyncImage(
//                    model = product.imageUrl,
//                    modifier = Modifier.fillMaxSize(),
//                    contentScale = ContentScale.FillBounds,
//                    contentDescription = ""
//                )
//                Box(
//                    modifier = Modifier
//                        .fillMaxSize()
//                        .background(
//                            brush = Brush.verticalGradient(
//                                colors = listOf(
//                                    colorBlack.copy(alpha = 0.1f),
//                                    colorBlack.copy(alpha = 0.2f),
//                                    colorBlack.copy(alpha = 0.3f),
//                                    colorBlack.copy(alpha = 0.4f),
//                                    colorBlack.copy(alpha = 0.5f),
//                                    colorBlack.copy(alpha = 0.6f),
//                                )
//                            )
//                        )
//                )
//                Column(
//                    modifier = Modifier
//                        .wrapContentHeight()
//                        .fillMaxWidth()
//                        .padding(AppMargin.dim16)
//                        .align(Alignment.BottomStart)
//                ) {
//                    Row(
//                        verticalAlignment = Alignment.CenterVertically,
//                        horizontalArrangement = Arrangement.Start
//                    ) {
//                        Text(
//                            text = product.name,
//                            style = MaterialTheme.typography.h1,
//                            color = colorGolden
//                        )
//
//                        Spacer(modifier = Modifier.padding(AppMargin.dim4))
//
//                        Icon(
//                            painter = painterResource(id = R.drawable.ic_star),
//                            contentDescription = "Star",
//                            tint = colorGolden,
//                            modifier = Modifier.size(AppSize.size15)
//                        )
//                        Spacer(modifier = Modifier.padding(AppMargin.dim2))
//                        Text(
//                            text = product.rate.toString(),
//                            style = MaterialTheme.typography.h1,
//                            color = colorWhite
//                        )
//                    }
//                    Spacer(modifier = Modifier.padding(AppMargin.dim2))
//                    Row(
//                        verticalAlignment = Alignment.CenterVertically,
//                        horizontalArrangement = Arrangement.Start
//                    ) {
//                        Icon(
//                            painter = painterResource(id = R.drawable.ic_order),
//                            contentDescription = "location",
//                            tint = colorGolden,
//                            modifier = Modifier.size(AppSize.size15)
//                        )
//                        Spacer(modifier = Modifier.padding(AppMargin.dim2))
//                        Text(
//                            text = product.noOfOrders.toString() + stringResource(id = R.string.strOrder),
//                            style = MaterialTheme.typography.h2,
//                            color = colorWhite,
//                            maxLines = 1,
//                            overflow = TextOverflow.Ellipsis,
//                        )
//
//                        Spacer(modifier = Modifier.padding(AppMargin.dim6))
//
//                        Icon(
//                            painter = painterResource(id = R.drawable.ic_fire),
//                            contentDescription = "time",
//                            tint = colorGolden,
//                            modifier = Modifier.size(AppSize.size15)
//                        )
//                        Spacer(modifier = Modifier.padding(AppMargin.dim2))
//                        Text(
//                            text = "${product.cal} KCAL",
//                            style = MaterialTheme.typography.h2,
//                            color = colorWhite,
//                            maxLines = 1,
//                            overflow = TextOverflow.Ellipsis,
//                        )
//
//                        Spacer(modifier = Modifier.weight(1.0f))
//                        Text(
//                            text = "EGP ${product.price}",
//                            color = MaterialTheme.colors.primary,
//                            style = MaterialTheme.typography.h1,
//                            maxLines = 1,
//                            overflow = TextOverflow.Ellipsis,
//                        )
//                    }
//                }
//            }
//        }
//    }
//}

//@Composable
//fun ItemMealList(
//    meal: Meal,
//    navController: NavController,
//    index: Int,
//    meals: List<Meal>
//) {
//    if (index == 0) {
//        CategoryName(
//            meal.categoryName,
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(horizontal = AppMargin.dim16)
//                .padding(bottom = AppMargin.dim8)
//        )
//    } else if (index > 0 && meal.categoryId == meals[index - 1].categoryId) {
//    } else {
//        CategoryName(
//            meal.categoryName,
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(horizontal = AppMargin.dim16)
//                .padding(bottom = AppMargin.dim8)
//        )
//    }
//    Card(
//        modifier = Modifier
//            .wrapContentHeight()
//            .padding(
//                bottom = AppMargin.dim16,
//                start = AppMargin.dim16,
//                end = AppMargin.dim16
//            )
//            .clip(RoundedCornerShape(AppCornerShape.corner16))
//            .clickable {
////                navController.navigate(AppScreen.mealDetailScreen.route)
//            },
//        elevation = AppElevation.elevation8,
//        backgroundColor = MaterialTheme.colors.surface,
//        shape = RoundedCornerShape(AppCornerShape.corner16),
//    ) {
//        Row(
//            modifier = Modifier.fillMaxWidth()
//        ) {
//            // Image
//            Box(
//                modifier = Modifier
//                    .height(AppSize.size100)
//                    .width(AppSize.size125)
//            ) {
//                AsyncImage(
//                    model = meal.image,
//                    modifier = Modifier.fillMaxSize(),
//                    contentScale = ContentScale.Crop,
//                    contentDescription = ""
//                )
//            }
//
//            Column(
//                modifier = Modifier
//                    .weight(1.0f)
//                    .padding(AppMargin.dim6)
//            ) {
//                Spacer(modifier = Modifier.padding(AppMargin.dim4))
//                Row(
//                    verticalAlignment = Alignment.CenterVertically,
//                ) {
//                    Icon(
//                        painter = painterResource(id = R.drawable.ic_close),
//                        contentDescription = stringResource(id = R.string.strClose),
//                        tint = MaterialTheme.colors.primary,
//                        modifier = Modifier.size(AppSize.size15)
//                    )
//                    Spacer(modifier = Modifier.padding(AppMargin.dim4))
//                    Text(
//                        text = meal.name,
//                        style = MaterialTheme.typography.h1,
//                        color = MaterialTheme.colors.primary,
//                        overflow = TextOverflow.Ellipsis,
//                        maxLines = 1
//                    )
//                    Spacer(modifier = Modifier.weight(1.0f))
//                    Icon(
//                        painter = painterResource(id = R.drawable.ic_star),
//                        contentDescription = null,
//                        tint = MaterialTheme.colors.primary,
//                        modifier = Modifier.size(AppSize.size15)
//                    )
//                    Spacer(modifier = Modifier.padding(AppMargin.dim4))
//                    Text(
//                        text = meal.rate.toString(),
//                        style = MaterialTheme.typography.h1,
//                        color = MaterialTheme.colors.onBackground,
//                        overflow = TextOverflow.Ellipsis,
//                        maxLines = 1,
//                    )
//                    Spacer(modifier = Modifier.padding(AppMargin.dim6))
//                }
//
//                Spacer(modifier = Modifier.padding(AppMargin.dim2))
//
//                Row(
//                    verticalAlignment = Alignment.CenterVertically,
//                ) {
//                    Icon(
//                        painter = painterResource(id = R.drawable.ic_order),
//                        contentDescription = null,
//                        tint = MaterialTheme.colors.onBackground,
//                        modifier = Modifier.size(AppSize.size15)
//                    )
//                    Spacer(modifier = Modifier.padding(AppMargin.dim4))
//                    Text(
//                        text = "+20 order",
//                        style = MaterialTheme.typography.h2,
//                        color = MaterialTheme.colors.onBackground,
//                        modifier = Modifier.fillMaxWidth(),
//                        overflow = TextOverflow.Ellipsis,
//                        maxLines = 1
//                    )
//                }
//
//                Spacer(modifier = Modifier.padding(AppMargin.dim2))
//
//                Row(
//                    verticalAlignment = Alignment.CenterVertically,
//                ) {
//                    Icon(
//                        painter = painterResource(id = R.drawable.ic_fire),
//                        contentDescription = null,
//                        tint = MaterialTheme.colors.onBackground,
//                        modifier = Modifier.size(AppSize.size15)
//                    )
//                    Spacer(modifier = Modifier.padding(AppMargin.dim4))
//                    Text(
//                        text = "125 KCAL",
//                        style = MaterialTheme.typography.h2,
//                        color = MaterialTheme.colors.onBackground,
//                        overflow = TextOverflow.Ellipsis,
//                        maxLines = 1
//                    )
//                    Spacer(modifier = Modifier.weight(1.0f))
//                    Text(
//                        text = "EGP 100",
//                        style = MaterialTheme.typography.h1,
//                        color = MaterialTheme.colors.primary,
//                        overflow = TextOverflow.Ellipsis,
//                        maxLines = 1
//                    )
//                }
//            }
//        }
//    }
//}

@Composable
private fun CategoryName(
    name: String,
    count: Int
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = AppMargin.dim16),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = name,
            style = MaterialTheme.typography.h1,
            color = MaterialTheme.colors.onBackground,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )

        Spacer(modifier = Modifier.padding(AppMargin.dim4))

        Text(
            text = "($count $name)",
            style = MaterialTheme.typography.body1,
            color = colorSilver,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }

}