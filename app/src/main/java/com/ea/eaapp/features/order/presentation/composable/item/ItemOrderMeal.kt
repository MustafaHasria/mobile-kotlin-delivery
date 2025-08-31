package com.ea.eaapp.features.order.presentation.composable.item

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import coil.request.ImageRequest
import com.ea.eaapp.R
import com.ea.eaapp.core.app.Constants
import com.ea.eaapp.core.theme.*

@Composable
fun ItemOrderMeal(
    mealName: String,
    quantity: Int,
    total: Int,
    imageUrl: String
) {
    val configuration = LocalConfiguration.current
    val context = LocalContext.current
    val image = rememberAsyncImagePainter(
        model = ImageRequest.Builder(context)
            .diskCacheKey(Constants.IMAGE_PATH_MARKET_PRODUCT + imageUrl)
            .memoryCacheKey(Constants.IMAGE_PATH_MARKET_PRODUCT + imageUrl)
            .data(Constants.IMAGE_PATH_MARKET_PRODUCT + imageUrl)
            .build(),
        placeholder = painterResource(id = R.drawable.img_restaurant_place_holder),
        error = painterResource(id = R.drawable.img_restaurant_place_holder),
    )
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
//                navController.navigate(AppScreen.marketDetailScreen.route)
            },
        elevation = AppElevation.elevation8,
        backgroundColor = MaterialTheme.colors.surface,
        shape = RoundedCornerShape(AppCornerShape.corner16),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height((getWidth(configuration) / 4f).dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Image
            Box(
                modifier = Modifier
                    .size((getWidth(configuration) / 3.3f).dp)
            ) {
                Image(
                    painter = image,
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxHeight()
                    .padding(horizontal = AppMargin.dim16),
                verticalArrangement = Arrangement.Center,

            ) {

                //Name market

                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = mealName,
                        style = MaterialTheme.typography.h1,
                        color = MaterialTheme.colors.primary,
                        modifier = Modifier.fillMaxWidth(),
                        overflow = TextOverflow.Ellipsis,
                        maxLines = 1
                    )
                }

                Spacer(modifier = Modifier.padding(AppMargin.dim4))

                Row(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "QTY: ",
                        style = MaterialTheme.typography.body1,
                        color = MaterialTheme.colors.onBackground,
                        overflow = TextOverflow.Ellipsis,
                        maxLines = 1
                    )
                    Text(
                        text = quantity.toString(),
                        style = MaterialTheme.typography.body1,
                        color = MaterialTheme.colors.primary,
                        modifier = Modifier.fillMaxWidth(),
                        overflow = TextOverflow.Ellipsis,
                        maxLines = 1
                    )
                }

                Spacer(modifier = Modifier.padding(AppMargin.dim4))

                Row(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "Total: ",
                        style = MaterialTheme.typography.body1,
                        color = MaterialTheme.colors.onBackground,
                        overflow = TextOverflow.Ellipsis,
                        maxLines = 1
                    )
                    Text(
                        text = total.toString(),
                        style = MaterialTheme.typography.body1,
                        color = MaterialTheme.colors.primary,
                        modifier = Modifier.fillMaxWidth(),
                        overflow = TextOverflow.Ellipsis,
                        maxLines = 1
                    )
                }

            }
        }
    }
}


