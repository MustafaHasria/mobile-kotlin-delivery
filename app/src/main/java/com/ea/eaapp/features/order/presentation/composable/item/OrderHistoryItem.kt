package com.ea.eaapp.features.order.presentation.composable.item

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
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
import com.ea.eaapp.core.functions.getCurrentDate
import com.ea.eaapp.core.theme.*
import com.ea.eaapp.features.home.presentation.component.CustomCircularPoint
import com.ea.eaapp.features.order.domain.model.OrderHistory

@Composable
fun OrderHistoryItem(
        orderHistory: OrderHistory,
        onClick: (String) -> Unit,
        onClickRate: (String) -> Unit,
        setShowBottomSheet: (Boolean) -> Unit,

        ) {

    val context = LocalContext.current
    val url = if (orderHistory.orderNumber.first() == 'M')
        Constants.IMAGE_PATH_MARKET + orderHistory.facilityImageUrl+".jpg"
    else
        Constants.IMAGE_PATH_RESTAURANT + orderHistory.facilityImageUrl+".jpg"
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
            .padding(AppMargin.dim4)
            .clickable {
                onClick(orderHistory.orderId)
            },
        backgroundColor = MaterialTheme.colors.surface,
        shape = RoundedCornerShape(AppCornerShape.corner16)
    ) {
        Row(
            Modifier
                .padding(AppMargin.dim12)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.Start,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                modifier = Modifier
                    .size(AppSize.size75),
                contentScale = ContentScale.FillBounds,
                painter = image,
                contentDescription = null
            )
            Spacer(modifier = Modifier.padding(AppMargin.dim6))
            Column(
                verticalArrangement = Arrangement.Top,
                horizontalAlignment = Alignment.Start
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(modifier = Modifier.weight(1.0f)) {
                        Text(
                            text = if (orderHistory.orderNumber.first() == 'S')
                                stringResource(id = R.string.strOrderWhatYouNeed)
                            else {
                                orderHistory.facilityName
                            },
                            style = MaterialTheme.typography.h1,
                            color = MaterialTheme.colors.primary,
                            overflow = TextOverflow.Ellipsis,
                            textAlign = TextAlign.Start,
                            maxLines = 1,
                        )
                        Spacer(modifier = Modifier.padding(AppMargin.dim6))
                        Text(
                            text = "#" + orderHistory.orderNumber,
                            style = MaterialTheme.typography.h2,
                            color = colorSilver,
                            maxLines = 1
                        )
                    }
                    Spacer(modifier = Modifier.padding(AppMargin.dim2))
                    if (orderHistory.status == 1 || orderHistory.status == 0)
                        Image(
                            painter = painterResource(id = R.drawable.ic_qr_code),
                            contentDescription = "",
                            modifier = Modifier.clickable {
                                setShowBottomSheet(true)
                            }
                        )
                }
                Spacer(modifier = Modifier.padding(AppMargin.dim2))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Start
                ) {
                     if (orderHistory.orderNumber.first() == 'S')
                        Spacer(modifier = Modifier.padding(AppMargin.dim8))
                    else {
                         Text(
                             text = orderHistory.productsCount.toString(),
                             style = MaterialTheme.typography.h2,
                             color = MaterialTheme.colors.onBackground
                         )
                         Spacer(modifier = Modifier.padding(2.dp))
                         Text(
                             text = stringResource(id = R.string.strItems),
                             style = MaterialTheme.typography.h2,
                             color = MaterialTheme.colors.onBackground
                         )
                    }

                    Spacer(modifier = Modifier.padding(AppMargin.dim4))
                    CustomCircularPoint(
                        backgroundColor = MaterialTheme.colors.primary,
                        size = AppSize.size8
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim2))
                    Text(
                        text = " ${orderHistory.deliveryCost}",
                        style = MaterialTheme.typography.h2,
                        color = MaterialTheme.colors.onBackground
                    )
                    Spacer(modifier = Modifier.padding(2.dp))
//                    Text(
//                        text = stringResource(id = R.string.strDollar),
//                        style = MaterialTheme.typography.h2,
//                        color = MaterialTheme.colors.onBackground
//                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim4))
                    CustomCircularPoint(
                        backgroundColor = MaterialTheme.colors.primary,
                        size = AppSize.size8
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim2))
                    Text(
                        text = orderHistory.date.getCurrentDate(),
                        style = MaterialTheme.typography.h2,
                        color = MaterialTheme.colors.onBackground
                    )
                }
                Spacer(modifier = Modifier.padding(AppMargin.dim2))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Start
                ) {
                    CustomCircularPoint(
                        backgroundColor = if (orderHistory.status == 0 || orderHistory.status == 1)
                            colorBlue
                        else if (orderHistory.status == 2)
                            colorGreen
                        else colorRed,
                        size = AppSize.size8
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim2))
                    Text(
                        text = if (orderHistory.status == 0 || orderHistory.status == 1)
                            stringResource(id = R.string.strInProgress)
                        else if (orderHistory.status == 2)
                            stringResource(id = R.string.strDelivered)
                        else stringResource(id = R.string.strCanceled),
                        style = MaterialTheme.typography.h2,
                        color = if (orderHistory.status == 0 || orderHistory.status == 1)
                            colorBlue
                        else if (orderHistory.status == 2)
                            colorGreen
                        else colorRed,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                Row(
                    modifier = Modifier.padding(horizontal = AppMargin.dim8),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (orderHistory.status == 0 || orderHistory.status == 1) {
                        Button(
                            onClick = { },
                            shape = RoundedCornerShape(AppCornerShape.corner16),
                            colors = ButtonDefaults.buttonColors(
                                backgroundColor = MaterialTheme.colors.primary
                            ),
                            modifier = Modifier.weight(0.5f)
                        ) {
                            Text(
                                text = stringResource(id = R.string.strTrackOrder),
                                style = MaterialTheme.typography.h2,
                                color = colorWhite,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                    else{
                        Button(
                            onClick = { },
                            shape = RoundedCornerShape(AppCornerShape.corner16),
                            colors = ButtonDefaults.buttonColors(
                                backgroundColor = MaterialTheme.colors.primary
                            ),
                            modifier = Modifier.weight(0.5f)
                        ) {
                            Text(
                                text = stringResource(id = R.string.strReOrder),
                                style = MaterialTheme.typography.h2,
                                color = colorWhite,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }

                    if (!orderHistory.isRated && orderHistory.status == 2) {
                        Spacer(modifier = Modifier.padding(AppMargin.dim2))
                        Button(
                            onClick = {
                                onClickRate(orderHistory.orderId)
                            },
                            shape = RoundedCornerShape(AppCornerShape.corner16),
                            colors = ButtonDefaults.buttonColors(
                                backgroundColor = MaterialTheme.colors.surface
                            ),
                            border = BorderStroke(
                                width = 1.dp,
                                color = MaterialTheme.colors.primary
                            ),
                            modifier = Modifier.weight(0.5f)
                        ) {
                            Text(
                                text = stringResource(id = R.string.strRate),
                                style = MaterialTheme.typography.h2,
                                color = MaterialTheme.colors.onBackground,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                    else{
                        Box(modifier = Modifier.weight(0.5f))
                    }
                }

            }
        }
    }
}



