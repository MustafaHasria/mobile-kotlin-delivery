package com.ea.eaapp.features.markets.presentation.composable.item

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyGridState
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import coil.request.ImageRequest
import com.ea.eaapp.R
import com.ea.eaapp.core.app.Constants
import com.ea.eaapp.core.theme.*
import com.ea.eaapp.features.markets.domain.model.MarketCardProductDetails
import com.ea.eaapp.features.markets.presentation.market_details.viewmodel.MarketDetailsEvent
import com.google.accompanist.flowlayout.FlowRow

@Composable
fun ItemProductMarket(
    product: MarketCardProductDetails,
    onClick: () -> Unit,
) {
    val context = LocalContext.current
    val configuration = LocalConfiguration.current
    val url = Constants.IMAGE_PATH_MARKET_PRODUCT + product.imageUrl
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
            .clip(RoundedCornerShape(AppCornerShape.corner16))
            .clickable {
                onClick()
            },
        elevation = AppElevation.elevation8,
        backgroundColor = MaterialTheme.colors.surface,
        shape = RoundedCornerShape(AppCornerShape.corner8),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .height(AppSize.size100)
                    .width(AppSize.size125)
            ) {
                Image(
                    painter = image,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop,
                    contentDescription = ""
                )
            }
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(AppMargin.dim16),
                verticalArrangement = Arrangement.Center,
            ) {
                Text(
                    text = product.name,
                    style = MaterialTheme.typography.subtitle2,
                    color = MaterialTheme.colors.primary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )

                Spacer(modifier = Modifier.padding(AppMargin.dim4))

                Text(
                    text = product.quantity,
                    style = MaterialTheme.typography.body1,
                    color = Color.Black,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )

                Spacer(modifier = Modifier.padding(AppMargin.dim4))
                if (product.offerPrice != 0) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Start
                    ) {

                        Text(
                            text = product.offerPrice.toString(),
                            style = MaterialTheme.typography.body1,
                            color = colorSilver,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            textDecoration = TextDecoration.LineThrough

                        )

                        Spacer(modifier = Modifier.padding(AppMargin.dim4))

                        Text(
                            text = product.price.toString(),
                            style = MaterialTheme.typography.subtitle2,
                            color = MaterialTheme.colors.primary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )

                    }
                } else {
                    Text(
                        text = product.price.toString(),
                        style = MaterialTheme.typography.subtitle2,
                        color = MaterialTheme.colors.primary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }
    }
}

@Composable
fun ItemGridMarketProduct(
    product: List<MarketCardProductDetails>,
    lazyGridScrollState: LazyGridState,
    onClick: (String) -> Unit
//    index: Int,
) {
    val configuration = LocalConfiguration.current
//    LazyVerticalGrid(
//        state = lazyGridScrollState,
//        modifier = Modifier.padding(horizontal = AppMargin.dim4),
//        columns = GridCells.Fixed(2),
//        content = {
//            items(product.size) {
//                val context = LocalContext.current
//                val url = Constants.IMAGE_PATH_MARKET_PRODUCT + product[it].imageUrl
//                val image = rememberAsyncImagePainter(
//                    model = ImageRequest.Builder(context)
//                        .diskCacheKey(url)
//                        .memoryCacheKey(url)
//                        .data(url)
//                        .build(),
//                    placeholder = painterResource(id = R.drawable.img_restaurant_place_holder),
//                    error = painterResource(id = R.drawable.img_restaurant_place_holder),
//                )
//                Column(
//                    modifier = Modifier
//                        .padding(vertical = AppMargin.dim2)
//                        .clip(CutCornerShape(AppCornerShape.corner8))
//                        .clickable {
//
//                        },
//                    horizontalAlignment = Alignment.CenterHorizontally,
//                    verticalArrangement = Arrangement.Center
//                ) {
//                    Box(
//                        modifier = Modifier
//                            .height(AppSize.size100)
//                            .fillMaxWidth()
//                    ) {
//                        Image(
//                            painter = image,
//                            contentScale = ContentScale.FillHeight,
//                            contentDescription = null,
//                            modifier = Modifier
//                                .fillMaxWidth()
//                                .height(AppSize.size100)
//                        )
//                    }
//
//                    Spacer(modifier = Modifier.padding(AppMargin.dim4))
//
//                    Text(
//                        text = product[it].name,
//                        color = MaterialTheme.colors.primary,
//                        style = MaterialTheme.typography.subtitle2,
//                        maxLines = 1,
//                        overflow = TextOverflow.Ellipsis
//                    )
//
//                    Spacer(modifier = Modifier.padding(AppMargin.dim4))
//
//                    Text(
//                        text = product[it].quantity,
//                        style = MaterialTheme.typography.body1,
//                        color = Color.Black,
//                        maxLines = 1,
//                        overflow = TextOverflow.Ellipsis,
//                    )
//
//                    Spacer(modifier = Modifier.padding(AppMargin.dim4))
//                    if (product[it].offerPrice != 0) {
//                        Row(
//                            verticalAlignment = Alignment.CenterVertically,
//                            horizontalArrangement = Arrangement.Start
//                        ) {
//
//                            Text(
//                                text = product[it].offerPrice.toString(),
//                                style = MaterialTheme.typography.body1,
//                                color = colorSilver,
//                                maxLines = 1,
//                                overflow = TextOverflow.Ellipsis,
//                                textDecoration = TextDecoration.LineThrough
//
//                            )
//
//                            Spacer(modifier = Modifier.padding(AppMargin.dim4))
//
//                            Text(
//                                text = product[it].price.toString(),
//                                style = MaterialTheme.typography.subtitle2,
//                                color = MaterialTheme.colors.primary,
//                                maxLines = 1,
//                                overflow = TextOverflow.Ellipsis,
//                            )
//
//                        }
//                    } else {
//                        Text(
//                            text = product[it].price.toString(),
//                            style = MaterialTheme.typography.subtitle2,
//                            color = MaterialTheme.colors.primary,
//                            maxLines = 1,
//                            overflow = TextOverflow.Ellipsis,
//                        )
//                    }
//
//                }
//            }
//        }
//    )
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(AppMargin.dim8)
    ) {

        FlowRow() {
            product.forEach {
                Card(
                    modifier = Modifier
                        .width(getWidth(configuration).dp / 2 - 8.dp)
                        .padding(AppMargin.dim4)
                        .clickable {
                            onClick(it.id)
                        }
                    .clip(RoundedCornerShape(AppCornerShape.corner16)),
                    elevation = AppElevation.elevation8,
                    backgroundColor = MaterialTheme.colors.surface,
                    shape = RoundedCornerShape(AppCornerShape.corner8),
                ) {


                    Column(
                        modifier = Modifier
                            .padding(vertical = AppMargin.dim2)
                            .clip(RoundedCornerShape(AppCornerShape.corner16)),
                        horizontalAlignment = Alignment.Start,
                        verticalArrangement = Arrangement.Center
                    ) {
                        val context = LocalContext.current
                        val url = Constants.IMAGE_PATH_MARKET_PRODUCT + it.imageUrl
                        val image = rememberAsyncImagePainter(
                            model = ImageRequest.Builder(context)
                                .diskCacheKey(url)
                                .memoryCacheKey(url)
                                .data(url)
                                .build(),
                            placeholder = painterResource(id = R.drawable.img_restaurant_place_holder),
                            error = painterResource(id = R.drawable.img_restaurant_place_holder),
                        )
                        Box(
                            modifier = Modifier
                                .height(AppSize.size100)
                                .fillMaxWidth()
                        ) {
                            Image(
                                painter = image,
                                contentScale = ContentScale.FillBounds,
                                contentDescription = null,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(AppSize.size100)
                            )
                        }

                        Spacer(modifier = Modifier.padding(AppMargin.dim4))

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = AppMargin.dim8)
                        ) {


                            Text(
                                text = it.name,
                                color = MaterialTheme.colors.primary,
                                style = MaterialTheme.typography.subtitle2,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )

                            Spacer(modifier = Modifier.padding(AppMargin.dim4))

                            Text(
                                text = it.quantity,
                                style = MaterialTheme.typography.body1,
                                color = Color.Black,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )

                            Spacer(modifier = Modifier.padding(AppMargin.dim4))

                            if (it.offerPrice != 0) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.Start
                                ) {

                                    Text(
                                        text = it.offerPrice.toString() + "EGP",
                                        style = MaterialTheme.typography.body1,
                                        color = colorSilver,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                        textDecoration = TextDecoration.LineThrough

                                    )

                                    Spacer(modifier = Modifier.padding(AppMargin.dim4))

                                    Text(
                                        text = it.price.toString() + "EGP",
                                        style = MaterialTheme.typography.subtitle2,
                                        color = MaterialTheme.colors.primary,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                    )

                                }
                            } else {
                                Text(
                                    text = it.price.toString() + "EGP",
                                    style = MaterialTheme.typography.subtitle2,
                                    color = MaterialTheme.colors.primary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                            Spacer(modifier = Modifier.padding(AppMargin.dim8))
                        }
                    }
                }
            }
        }
    }
}



