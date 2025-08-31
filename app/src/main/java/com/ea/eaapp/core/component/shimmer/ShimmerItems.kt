package com.ea.eaapp.core.component.shimmer

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import com.ea.eaapp.core.theme.*

@Composable
fun ShimmerItemRestaurant(brush: Brush) {
    val configuration = LocalConfiguration.current
    Box(
        modifier = Modifier
            .height(getWidth(configuration).dp / 2)
            .fillMaxWidth()
            .padding(
                bottom = AppMargin.dim16,
                start = AppMargin.dim16,
                end = AppMargin.dim16
            )
            .clip(RoundedCornerShape(AppCornerShape.corner8))
            .background(brush),
    )
}

@Composable
fun ShimmerPersonalInformation(brush: Brush) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.padding(AppMargin.dim16))
        Box(
            modifier = Modifier
                .clip(CircleShape)
                .size(AppSize.size150)
                .background(brush),
        )

        Spacer(modifier = Modifier.padding(AppMargin.dim16))

        Row(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .weight(1.0f)
                    .padding(start = AppMargin.dim16, end = AppMargin.dim4)
                    .height(AppSize.size48)
                    .clip(RoundedCornerShape(AppCornerShape.corner8))
                    .background(brush)
            )
            Box(
                modifier = Modifier
                    .weight(1.0f)
                    .padding(end = AppMargin.dim16, start = AppMargin.dim4)
                    .height(AppSize.size48)
                    .clip(RoundedCornerShape(AppCornerShape.corner8))
                    .background(brush)
            )
        }

        repeat(4) {
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = AppMargin.dim16)
                    .height(AppSize.size48)
                    .clip(RoundedCornerShape(AppCornerShape.corner8))
                    .background(brush)
            )
        }

    }
}

@Composable
fun ShimmerHomePage(brush: Brush) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ShimmerHomeAppBar(brush)

        Spacer(modifier = Modifier.padding(AppMargin.dim8))

        ShimmerItemCard(brush)

        Spacer(modifier = Modifier.padding(AppMargin.dim8))

        ShimmerService(brush)

        Spacer(modifier = Modifier.padding(AppMargin.dim8))

        repeat(4) {
            ShimmerItemCard(brush)
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
        }

    }
}

@Composable
fun ShimmerHomeAppBar(brush: Brush) {
    Card(
        elevation = AppElevation.elevation8,
        backgroundColor = MaterialTheme.colors.secondary,
        shape = RoundedCornerShape(
            bottomEnd = AppCornerShape.corner16,
            bottomStart = AppCornerShape.corner16
        )
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(
                        start = AppMargin.dim16,
                        end = AppMargin.dim16,
                        top = AppMargin.dim8,
                        bottom = AppMargin.dim16
                    ),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(AppSize.size48)
                        .clip(CircleShape)
                        .background(brush)
                )

                Column(modifier = Modifier.weight(1.0f)) {
                    Box(
                        modifier = Modifier
                            .height(AppSize.size15)
                            .fillMaxWidth()
                            .padding(horizontal = AppMargin.dim16)
                            .clip(RoundedCornerShape(AppCornerShape.corner4))
                            .background(brush)
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim2))
                    Box(
                        modifier = Modifier
                            .height(AppSize.size15)
                            .fillMaxWidth()
                            .padding(horizontal = AppMargin.dim16)
                            .clip(RoundedCornerShape(AppCornerShape.corner4))
                            .background(brush)
                    )
                }

                Box(
                    modifier = Modifier
                        .size(AppSize.size48)
                        .clip(CircleShape)
                        .background(brush)
                )
            }
        }
    }
}

@Composable
fun ShimmerItemCard(brush: Brush) {
    val configuration = LocalConfiguration.current
    Box(
        modifier = Modifier
            .height(getWidth(configuration).dp / 2)
            .fillMaxWidth()
            .padding(
                start = AppMargin.dim16,
                end = AppMargin.dim16
            )
            .clip(RoundedCornerShape(AppCornerShape.corner8))
            .background(brush),
    )
}

@Composable
fun ShimmerService(brush: Brush) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = AppMargin.dim16)
    ) {
        Row(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .weight(1.0f)
                    .height(AppSize.size125)
                    .clip(RoundedCornerShape(AppCornerShape.corner8))
                    .background(brush)
            )
            Spacer(modifier = Modifier.padding(AppMargin.dim4))
            Box(
                modifier = Modifier
                    .weight(1.0f)
                    .height(AppSize.size125)
                    .clip(RoundedCornerShape(AppCornerShape.corner8))
                    .background(brush)
            )
        }
        Spacer(modifier = Modifier.padding(AppMargin.dim4))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(AppSize.size125)
                .clip(RoundedCornerShape(AppCornerShape.corner8))
                .background(brush)
        )
    }
}

@Composable
fun ShimmerItemVideo(brush: Brush) {
    val configuration = LocalConfiguration.current
    Box(
        modifier = Modifier
            .padding(horizontal = AppMargin.dim8)
            .width((getWidth(configuration) * 0.33f).dp)
            .height(getWidth(configuration).dp / 2)
            .clip(RoundedCornerShape(AppCornerShape.corner16))
            .background(brush),
    )
}

@Composable
fun ShimmerItemReviewRestaurant(brush: Brush) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = AppMargin.dim16),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .background(brush)
                    .size(AppSize.size24)
            )
            Spacer(modifier = Modifier.padding(AppMargin.dim4))
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.5f)
                    .height(AppSize.size15)
                    .clip(RoundedCornerShape(AppCornerShape.corner4))
                    .background(brush)
            )
            Spacer(modifier = Modifier.padding(AppMargin.dim4))
            Box(
                modifier = Modifier
                    .width(AppSize.size24)
                    .height(AppSize.size15)
                    .background(
                        brush = brush,
                        shape = RoundedCornerShape(AppCornerShape.corner4)
                    )
            )
        }
        Spacer(modifier = Modifier.padding(AppMargin.dim8))
    }
}

@Composable
fun ShimmerItemWorkTime(brush: Brush) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = AppMargin.dim16),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(AppCornerShape.corner4))
                    .background(brush)
                    .height(AppSize.size15)
                    .weight(1.0f)
            )
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(AppCornerShape.corner4))
                    .background(brush)
                    .height(AppSize.size15)
                    .weight(1.0f)
            )
        }
        Spacer(modifier = Modifier.padding(AppMargin.dim2))
    }
}

@Composable
fun ShimmerRestaurantInfo(brush: Brush) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Box(
            modifier = Modifier
                .height(AppSize.size175)
                .fillMaxWidth()
                .background(brush),
        )

        Spacer(modifier = Modifier.padding(AppMargin.dim8))

        Row(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .weight(1.0f)
                    .padding(horizontal = AppMargin.dim16)
                    .height(AppSize.size20)
                    .clip(RoundedCornerShape(AppCornerShape.corner4))
                    .background(brush)
            )
            Box(
                modifier = Modifier
                    .weight(1.0f)
                    .padding(horizontal = AppMargin.dim16)
                    .height(AppSize.size20)
                    .clip(RoundedCornerShape(AppCornerShape.corner4))
                    .background(brush)
            )
        }

        Spacer(modifier = Modifier.padding(AppMargin.dim8))

        Row(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .weight(1.0f)
                    .padding(horizontal = AppMargin.dim16)
                    .height(AppSize.size20)
                    .clip(RoundedCornerShape(AppCornerShape.corner4))
                    .background(brush)
            )
            Box(
                modifier = Modifier
                    .weight(1.0f)
                    .padding(horizontal = AppMargin.dim16)
                    .height(AppSize.size20)
                    .clip(RoundedCornerShape(AppCornerShape.corner4))
                    .background(brush)
            )
        }

        Spacer(modifier = Modifier.padding(AppMargin.dim8))

        Row(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .weight(1.0f)
                    .padding(horizontal = AppMargin.dim16)
                    .height(AppSize.size20)
                    .clip(RoundedCornerShape(AppCornerShape.corner4))
                    .background(brush)
            )
            Box(
                modifier = Modifier
                    .weight(1.0f)
                    .padding(horizontal = AppMargin.dim16)
                    .height(AppSize.size20)
                    .clip(RoundedCornerShape(AppCornerShape.corner4))
                    .background(brush)
            )
        }

        Spacer(modifier = Modifier.padding(AppMargin.dim8))

        ShimmerRestaurantCategories(brush)
        
        Spacer(modifier = Modifier.padding(AppMargin.dim4))

        repeat(3) {
            ShimmerRestaurantProducts(brush)
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
        }
    }
}

@Composable
fun ShimmerRestaurantCategories(brush: Brush) {
    Row(modifier = Modifier.fillMaxWidth()) {
        Box(
            modifier = Modifier
                .weight(1.0f)
                .padding(horizontal = AppMargin.dim16)
                .height(AppSize.size20)
                .clip(RoundedCornerShape(AppCornerShape.corner4))
                .background(brush)
        )
        Box(
            modifier = Modifier
                .weight(1.0f)
                .padding(horizontal = AppMargin.dim16)
                .height(AppSize.size20)
                .clip(RoundedCornerShape(AppCornerShape.corner4))
                .background(brush)
        )
        Box(
            modifier = Modifier
                .weight(1.0f)
                .padding(horizontal = AppMargin.dim16)
                .height(AppSize.size20)
                .clip(RoundedCornerShape(AppCornerShape.corner4))
                .background(brush)
        )
        Box(
            modifier = Modifier
                .weight(1.0f)
                .padding(horizontal = AppMargin.dim16)
                .height(AppSize.size20)
                .clip(RoundedCornerShape(AppCornerShape.corner4))
                .background(brush)
        )

    }
}

@Composable
fun ShimmerRestaurantProducts(brush: Brush) {
    val configuration = LocalConfiguration.current
    Box(
        modifier = Modifier
            .height(getWidth(configuration).dp / 2)
            .fillMaxWidth()
            .padding(horizontal = AppMargin.dim16)
            .background(brush)
            .clip(RoundedCornerShape(AppCornerShape.corner8))
    )
}

//region Market

@Composable
fun ShimmerMarketInfo(brush: Brush) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Box(
            modifier = Modifier
                .height(AppSize.size175)
                .fillMaxWidth()
                .background(brush),
        )

        Spacer(modifier = Modifier.padding(AppMargin.dim8))

        Row(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .weight(1.0f)
                    .padding(horizontal = AppMargin.dim16)
                    .height(AppSize.size20)
                    .clip(RoundedCornerShape(AppCornerShape.corner4))
                    .background(brush)
            )
            Box(
                modifier = Modifier
                    .weight(1.0f)
                    .padding(horizontal = AppMargin.dim16)
                    .height(AppSize.size20)
                    .clip(RoundedCornerShape(AppCornerShape.corner4))
                    .background(brush)
            )
        }

        Spacer(modifier = Modifier.padding(AppMargin.dim8))

        Row(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .weight(1.0f)
                    .padding(horizontal = AppMargin.dim16)
                    .height(AppSize.size20)
                    .clip(RoundedCornerShape(AppCornerShape.corner4))
                    .background(brush)
            )
            Box(
                modifier = Modifier
                    .weight(1.0f)
                    .padding(horizontal = AppMargin.dim16)
                    .height(AppSize.size20)
                    .clip(RoundedCornerShape(AppCornerShape.corner4))
                    .background(brush)
            )
        }

        Spacer(modifier = Modifier.padding(AppMargin.dim8))

        Row(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .weight(1.0f)
                    .padding(horizontal = AppMargin.dim16)
                    .height(AppSize.size20)
                    .clip(RoundedCornerShape(AppCornerShape.corner4))
                    .background(brush)
            )
            Box(
                modifier = Modifier
                    .weight(1.0f)
                    .padding(horizontal = AppMargin.dim16)
                    .height(AppSize.size20)
                    .clip(RoundedCornerShape(AppCornerShape.corner4))
                    .background(brush)
            )
        }

        Spacer(modifier = Modifier.padding(AppMargin.dim8))

        ShimmerMarketCategories(brush)

        Spacer(modifier = Modifier.padding(AppMargin.dim4))

        repeat(3) {
            ShimmerRestaurantProducts(brush)
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
        }
    }
}


@Composable
fun ShimmerMarketCategories(brush: Brush) {
    Row(modifier = Modifier.fillMaxWidth()) {
        Box(
            modifier = Modifier
                .weight(1.0f)
                .padding(horizontal = AppMargin.dim16)
                .height(AppSize.size20)
                .clip(RoundedCornerShape(AppCornerShape.corner4))
                .background(brush)
        )
        Box(
            modifier = Modifier
                .weight(1.0f)
                .padding(horizontal = AppMargin.dim16)
                .height(AppSize.size20)
                .clip(RoundedCornerShape(AppCornerShape.corner4))
                .background(brush)
        )
        Box(
            modifier = Modifier
                .weight(1.0f)
                .padding(horizontal = AppMargin.dim16)
                .height(AppSize.size20)
                .clip(RoundedCornerShape(AppCornerShape.corner4))
                .background(brush)
        )
        Box(
            modifier = Modifier
                .weight(1.0f)
                .padding(horizontal = AppMargin.dim16)
                .height(AppSize.size20)
                .clip(RoundedCornerShape(AppCornerShape.corner4))
                .background(brush)
        )

    }
}

//endregion

//region History Order

@Composable
fun ShimmerCanceledOrder(brush: Brush) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Box(
            modifier = Modifier
                .height(AppSize.size175)
                .fillMaxWidth()
                .background(brush),
        )

        Spacer(modifier = Modifier.padding(AppMargin.dim8))


            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = AppMargin.dim16)
                    .height(AppSize.size20)
                    .clip(RoundedCornerShape(AppCornerShape.corner4))
                    .background(brush)
            )


        Spacer(modifier = Modifier.padding(AppMargin.dim8))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = AppMargin.dim16)
                .height(AppSize.size20)
                .clip(RoundedCornerShape(AppCornerShape.corner4))
                .background(brush)
        )

        Spacer(modifier = Modifier.padding(AppMargin.dim8))


        repeat(3) {
            ShimmerRestaurantProducts(brush)
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
        }
    }
}


@Composable
fun ShimmerOnProgressOrder(brush: Brush) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Box(
            modifier = Modifier
                .height(AppSize.size175)
                .fillMaxWidth()
                .background(brush),
        )

        Spacer(modifier = Modifier.padding(AppMargin.dim8))

        Row(modifier = Modifier.fillMaxWidth()) {

            Box(
                modifier = Modifier
                    .weight(0.5f)
                    .padding(horizontal = AppMargin.dim16)
                    .height(AppSize.size20)
                    .clip(RoundedCornerShape(AppCornerShape.corner4))
                    .background(brush)
            )

        }

        Spacer(modifier = Modifier.padding(AppMargin.dim8))

        Box(
            modifier = Modifier
                .height(AppSize.size175)
                .fillMaxWidth()
                .background(brush),
        )

        Spacer(modifier = Modifier.padding(AppMargin.dim8))


        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = AppMargin.dim16)
                .height(AppSize.size20)
                .clip(RoundedCornerShape(AppCornerShape.corner4))
                .background(brush)
        )

        Spacer(modifier = Modifier.padding(AppMargin.dim8))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = AppMargin.dim16)
                .height(AppSize.size20)
                .clip(RoundedCornerShape(AppCornerShape.corner4))
                .background(brush)
        )

        Spacer(modifier = Modifier.padding(AppMargin.dim8))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = AppMargin.dim16)
                .height(AppSize.size20)
                .clip(RoundedCornerShape(AppCornerShape.corner4))
                .background(brush)
        )

        Spacer(modifier = Modifier.padding(AppMargin.dim8))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = AppMargin.dim16)
                .height(AppSize.size20)
                .clip(RoundedCornerShape(AppCornerShape.corner4))
                .background(brush)
        )

        Spacer(modifier = Modifier.padding(AppMargin.dim8))

        repeat(3) {
            ShimmerRestaurantProducts(brush)
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
        }
    }
}


@Composable
fun ShimmerRateScreen(brush: Brush) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Box(
            modifier = Modifier
                .height(AppSize.size175)
                .fillMaxWidth()
                .background(brush),
        )

        Spacer(modifier = Modifier.padding(AppMargin.dim8))

        Row(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .weight(1.0f)
                    .padding(horizontal = AppMargin.dim16)
                    .height(AppSize.size20)
                    .clip(RoundedCornerShape(AppCornerShape.corner4))
                    .background(brush)
            )
            Box(
                modifier = Modifier
                    .weight(1.0f)
                    .padding(horizontal = AppMargin.dim16)
                    .height(AppSize.size20)
                    .clip(RoundedCornerShape(AppCornerShape.corner4))
                    .background(brush)
            )
        }

        Spacer(modifier = Modifier.padding(AppMargin.dim8))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = AppMargin.dim50)
                .height(AppSize.size20)
                .clip(RoundedCornerShape(AppCornerShape.corner4))
                .background(brush)
        )
        Spacer(modifier = Modifier.padding(AppMargin.dim8))

        Row(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .weight(1.0f)
                    .padding(horizontal = AppMargin.dim16)
                    .height(AppSize.size20)
                    .clip(RoundedCornerShape(AppCornerShape.corner4))
                    .background(brush)
            )
            Box(
                modifier = Modifier
                    .weight(1.0f)
                    .padding(horizontal = AppMargin.dim16)
                    .height(AppSize.size20)
                    .clip(RoundedCornerShape(AppCornerShape.corner4))
                    .background(brush)
            )
            Box(
                modifier = Modifier
                    .weight(1.0f)
                    .padding(horizontal = AppMargin.dim16)
                    .height(AppSize.size20)
                    .clip(RoundedCornerShape(AppCornerShape.corner4))
                    .background(brush)
            )
        }

        Spacer(modifier = Modifier.padding(AppMargin.dim8))

        Row(modifier = Modifier.fillMaxWidth()
            .padding(AppMargin.dim28)) {
            Box(
                modifier = Modifier
                    .weight(1.0f)
                    .padding(horizontal = AppMargin.dim16)
                    .height(AppSize.size20)
                    .clip(RoundedCornerShape(AppCornerShape.corner4))
                    .background(brush)
            )
            Box(
                modifier = Modifier
                    .weight(1.0f)
                    .padding(horizontal = AppMargin.dim16)
                    .height(AppSize.size20)
                    .clip(RoundedCornerShape(AppCornerShape.corner4))
                    .background(brush)
            )
        }


        Spacer(modifier = Modifier.padding(AppMargin.dim8))

        Box(
            modifier = Modifier
                .width(AppSize.size75)
                .padding(horizontal = AppMargin.dim16)
                .height(AppSize.size20)
                .clip(RoundedCornerShape(AppCornerShape.corner4))
                .background(brush)
        )
        Spacer(modifier = Modifier.padding(AppMargin.dim8))

        Box(
            modifier = Modifier
                .height(AppSize.size75)
                .fillMaxWidth()
                .background(brush),
        )

        Spacer(modifier = Modifier.padding(AppMargin.dim8))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = AppMargin.dim16)
                .height(AppSize.size20)
                .clip(RoundedCornerShape(AppCornerShape.corner4))
                .background(brush)
        )

        Spacer(modifier = Modifier.padding(AppMargin.dim8))


        repeat(3) {
            ShimmerRestaurantProducts(brush)
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
        }
    }
}

@Composable
fun ShimmerQRCode(brush: Brush) {
    Column(modifier = Modifier.fillMaxWidth()
        .height(AppSize.size75),
    horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .height(AppSize.size175)
                .fillMaxWidth()
                .background(brush),
        )

        Spacer(modifier = Modifier.padding(AppMargin.dim8))


        Box(
            modifier = Modifier
                .width(AppSize.size75)
                .padding(horizontal = AppMargin.dim50)
                .height(AppSize.size20)
                .clip(RoundedCornerShape(AppCornerShape.corner4))
                .background(brush)
        )

        Spacer(modifier = Modifier.padding(AppMargin.dim8))

        Box(
            modifier = Modifier
                .width(AppSize.size75)
                .padding(horizontal = AppMargin.dim50)
                .height(AppSize.size20)
                .clip(RoundedCornerShape(AppCornerShape.corner4))
                .background(brush)
        )

        Spacer(modifier = Modifier.padding(AppMargin.dim8))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = AppMargin.dim16)
                .height(AppSize.size20)
                .clip(RoundedCornerShape(AppCornerShape.corner4))
                .background(brush)
        )

        Spacer(modifier = Modifier.padding(AppMargin.dim8))


        repeat(3) {
            ShimmerRestaurantProducts(brush)
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
        }
    }
}

//endregion