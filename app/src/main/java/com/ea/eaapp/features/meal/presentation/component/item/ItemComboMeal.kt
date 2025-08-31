package com.ea.eaapp.features.meal.presentation.component.item

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.Icon
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.ea.eaapp.core.app.Constants
import com.ea.eaapp.core.theme.*
import com.ea.eaapp.features.combo.domain.model.ComboCategory
import com.ea.eaapp.R

@Composable
fun ItemComboCategory(
    item: ComboCategory,
    onClick: () -> Unit,
) {
    val context = LocalContext.current
//    val image = rememberAsyncImagePainter(
//        model = ImageRequest.Builder(context)
//            .diskCacheKey(url)
//            .memoryCacheKey(url)
//            .data(url)
//            .build(),
//        placeholder = painterResource(id = R.drawable.img_restaurant_place_holder),
//        error = painterResource(id = R.drawable.img_restaurant_place_holder),
//    )

    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = item.categoryName,
            style = MaterialTheme.typography.subtitle2,
            color = MaterialTheme.colors.onBackground,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = AppMargin.dim16)
        )

        Spacer(modifier = Modifier.padding(AppMargin.dim4))

        item.products.forEach {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = AppMargin.dim16)
                    .padding(bottom = AppMargin.dim16)
                    .clip(RoundedCornerShape(AppCornerShape.corner16))
                    .clickable { onClick() },
                shape = RoundedCornerShape(AppCornerShape.corner16),
                border = if (it.isSelected) BorderStroke(
                    width = 1.dp,
                    color = MaterialTheme.colors.primary
                ) else null,
                backgroundColor = MaterialTheme.colors.surface
            ) {
                val url = Constants.IMAGE_PATH_PRODUCT + it.imageUrl
                Row(modifier = Modifier.fillMaxWidth()) {
                    Box(
                        modifier = Modifier
                            .height(AppSize.size100)
                            .width(AppSize.size125)
                    ) {
                        AsyncImage(
                            model = url,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop,
                            contentDescription = null
                        )
                    }

                    Column(modifier = Modifier
                        .weight(1.0f)
                        .padding(
                            horizontal = AppMargin.dim8,
                            vertical = AppMargin.dim16
                        )
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = it.name,
                                style = MaterialTheme.typography.h1,
                                color = MaterialTheme.colors.primary,
                                maxLines = 1,
                                modifier = Modifier.weight(1.0f)
                            )
                            Spacer(modifier = Modifier.padding(AppMargin.dim2))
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
                                color = MaterialTheme.colors.onSurface.copy(alpha = 0.7f),
                                maxLines = 1,
                            )
                        }

                        Spacer(modifier = Modifier.padding(AppMargin.dim4))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_order),
                                contentDescription = null,
                                tint = MaterialTheme.colors.primary,
                                modifier = Modifier.size(AppSize.size15)
                            )
                            Spacer(modifier = Modifier.padding(AppMargin.dim2))
                            Text(
                                text = it.numOfOrders.toString() + " " + stringResource(id = R.string.strOrders),
                                style = MaterialTheme.typography.h2,
                                color = MaterialTheme.colors.onSurface.copy(alpha = 0.7f),
                                maxLines = 1,
                            )
                        }

                        Spacer(modifier = Modifier.padding(AppMargin.dim4))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_fire),
                                contentDescription = null,
                                tint = MaterialTheme.colors.primary,
                                modifier = Modifier.size(AppSize.size15)
                            )
                            Spacer(modifier = Modifier.padding(AppMargin.dim2))
                            Text(
                                text = it.cal.toString() + " " + stringResource(id = R.string.strKCAL),
                                style = MaterialTheme.typography.h2,
                                color = MaterialTheme.colors.onSurface.copy(alpha = 0.7f),
                                maxLines = 1,
                            )
                        }
                    }
                }
            }
        }
    }

}