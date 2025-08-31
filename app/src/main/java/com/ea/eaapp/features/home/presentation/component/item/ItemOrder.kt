package com.ea.eaapp.features.home.presentation.component.item

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.ea.eaapp.R
import com.ea.eaapp.core.theme.*
import com.ea.eaapp.features.home.presentation.component.CustomCircularPoint

@Composable
fun ItemOrder(
) {
    val configuration = LocalConfiguration.current
    Card(
        modifier = Modifier
            .wrapContentSize()
            .width((getWidth(configuration) / 1.7).dp)
            .padding(
                bottom = AppMargin.dim16,
                start = AppMargin.dim8,
                end = AppMargin.dim8
            ),
        elevation = AppElevation.elevation8,
        shape = RoundedCornerShape(AppCornerShape.corner8),
    ) {
        Column {
            Row(
                Modifier
                    .padding(AppMargin.dim12)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.Start
            ) {
                Image(
                    modifier = Modifier
                        .size(AppSize.size50),
                    contentScale = ContentScale.FillBounds,
                    painter = painterResource(id = R.drawable.img_pizza),
                    contentDescription = "image"
                )
                Spacer(modifier = Modifier.padding(AppMargin.dim6))
                Column(
                    verticalArrangement = Arrangement.Top,
                    horizontalAlignment = Alignment.Start
                ) {
                    Spacer(modifier = Modifier.padding(top = AppMargin.dim6))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "$15.00",
                            style = MaterialTheme.typography.h2,
                            color = MaterialTheme.colors.onBackground,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )

                        Spacer(modifier = Modifier.padding(AppMargin.dim6))
                        CustomCircularPoint(
                            backgroundColor = MaterialTheme.colors.primary,
                            size = AppSize.size8
                        )
                        Spacer(modifier = Modifier.padding(AppMargin.dim2))
                        Text(
                            text = "20 jun",
                            style = MaterialTheme.typography.h2,
                            color = MaterialTheme.colors.onBackground,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )

                    }
                    Spacer(modifier = Modifier.padding(AppMargin.dim2))
                    Text(
                        text = "Pizza Hut", //todo this text will be change.
                        style = MaterialTheme.typography.h1,
                        color = MaterialTheme.colors.onBackground,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "3 Item", //todo this text will be change.
                        style = MaterialTheme.typography.h2,
                        color = MaterialTheme.colors.onBackground,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            Row(
                modifier = Modifier.padding(horizontal = AppMargin.dim8),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = { },
                    shape = RoundedCornerShape(AppCornerShape.corner16),
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = MaterialTheme.colors.surface
                    ),
                    border = BorderStroke(width = 1.dp, color = MaterialTheme.colors.primary),
                    modifier = Modifier.weight(1.0f)
                ) {
                    Text(
                        text = "Rate",
                        style = MaterialTheme.typography.h2,
                        color = MaterialTheme.colors.onBackground,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Spacer(modifier = Modifier.padding(AppMargin.dim2))

                Button(
                    onClick = { },
                    shape = RoundedCornerShape(AppCornerShape.corner16),
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = MaterialTheme.colors.primary
                    ),
                    modifier = Modifier.weight(1.0f)
                ) {
                    Text(
                        text = "Re-Order",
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