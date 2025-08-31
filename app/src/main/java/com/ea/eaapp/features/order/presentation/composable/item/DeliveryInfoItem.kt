package com.ea.eaapp.features.order.presentation.composable.item

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material.SnackbarDefaults.backgroundColor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import coil.request.ImageRequest
import com.ea.eaapp.R
import com.ea.eaapp.core.app.Constants
import com.ea.eaapp.core.component.button.circle.CustomCircleButton
import com.ea.eaapp.core.functions.routate
import com.ea.eaapp.core.theme.*
import com.ea.eaapp.features.restaurant.presentation.restaurant_details.view.avatarPadding
import com.ea.eaapp.features.restaurant.presentation.restaurant_details.view.avatarSize

@Composable
fun DeliveryInfoItem(
    imageUrl: String,
    deliveryName: String
) {
    val configuration = LocalConfiguration.current
    val context = LocalContext.current
    val url = Constants.IMAGE_PATH_USER + imageUrl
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
            .padding(AppMargin.dim4),
        backgroundColor = MaterialTheme.colors.surface,
        shape = RoundedCornerShape(AppCornerShape.corner16)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {

            Row(
                Modifier
                    .padding(
                        start = AppMargin.dim12,
                        end = AppMargin.dim12,
                        top = AppMargin.dim8,
                        bottom = AppMargin.dim4
                    )
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    contentScale = ContentScale.FillBounds,
                    painter = image,
                    contentDescription = null,
                    modifier = Modifier
                        .size(90.dp)
                        .clip(CircleShape)
                        .border(
                            width = avatarPadding,
                            color = MaterialTheme.colors.surface,
                            shape = CircleShape
                        )
                )
                Spacer(modifier = Modifier.padding(AppMargin.dim6))
                Column(
                    verticalArrangement = Arrangement.Top,
                    horizontalAlignment = Alignment.Start,
                    modifier = Modifier.weight(1.0f)
                ) {

                    Text(
                        text = deliveryName,
                        style = MaterialTheme.typography.h1,
                        color = MaterialTheme.colors.onBackground,
                        overflow = TextOverflow.Ellipsis,
                        textAlign = TextAlign.Start,
                        maxLines = 1,
                    )

                    Spacer(modifier = Modifier.padding(AppMargin.dim4))

                    Text(
                        text = "10 min on The Way",
                        style = MaterialTheme.typography.h2,
                        color = colorSilver,
                        maxLines = 1
                    )

                }
                Column(
                    verticalArrangement = Arrangement.Top,
                    horizontalAlignment = Alignment.End
                ) {

                    Row() {

                        CustomCircleButton(
                            painter = painterResource(id = R.drawable.ic_phone)
                        )

                        Spacer(modifier = Modifier.padding(AppMargin.dim8))

                        CustomCircleButton(
                            painter = painterResource(id = R.drawable.ic_message)
                        )

                    }

                }
            }
            Row(
                Modifier
                    .padding(AppMargin.dim12)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = { },
                    shape = RoundedCornerShape(AppCornerShape.corner16),
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = MaterialTheme.colors.primary
                    ),
                    modifier = Modifier.width(getWidth(configuration).dp / 2)
                ) {
                    Text(
                        text = stringResource(id = R.string.strPayTips),
                        style = MaterialTheme.typography.h2,
                        color = colorWhite,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Composable
private fun CustomCircleButton(
    painter: Painter,
) {
    Card(
        backgroundColor = MaterialTheme.colors.surface,
        shape = CircleShape,
        border = BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colors.primary,
        ),
        modifier = Modifier
            .shadow(
                elevation = AppElevation.elevation4,
                shape = CircleShape
            )
            .size(AppSize.size40)
            .clip(CircleShape)
            .clickable {

            },
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                painter = painter,
                contentDescription = "",
                modifier = Modifier
                    .size(AppSize.size15),
                tint = MaterialTheme.colors.primary
            )
        }
    }
}
