package com.ea.eaapp.features.payment.presentation.view.bottomsheet

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import coil.compose.AsyncImage
import com.ea.eaapp.R
import com.ea.eaapp.core.component.button.rectangle.CustomRectangleButton
import com.ea.eaapp.core.theme.*

@Composable
fun DrinkBottomSheet() {
    Card(
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.padding(AppMargin.dim4))
            Box(
                modifier = Modifier
                    .width(AppMargin.dim50)
                    .height(AppMargin.dim4)
                    .background(color = colorBlack)
            )
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = AppMargin.dim16),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start
            ) {
                Text(
                    text = stringResource(id = R.string.strChooseYourDrink),
                    color = colorBlack
                )
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(AppSize.size200)
                    .padding(AppMargin.dim16)
                    .background(
                        shape = RoundedCornerShape(
                            topStart = AppCornerShape.corner8,
                            topEnd = AppCornerShape.corner8,
                            bottomStart = AppCornerShape.corner8,
                            bottomEnd = AppCornerShape.corner8,
                        ),
                        color = colorBlack
                    )
            ) {
                AsyncImage(
                    model = "https://i.ytimg.com/vi/Ux8_zmLSnNk/maxresdefault.jpg",
                    contentScale = ContentScale.Crop,
                    contentDescription = "",
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(AppCornerShape.corner8))                       // clip to the circle shape
                )
            }

            Counter()

            Spacer(modifier = Modifier.padding(AppMargin.dim8))
            //Add To Card Button
            CustomRectangleButton(
                {},
                stringResource(id = R.string.strAddToMeal), AppMargin.dim20
            )
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
        }
    }
}

@Composable
private fun Counter() {
    val count = remember {
        mutableStateOf(1)
    }
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
//        CustomCircularButtonWithBorderApp(
//            onClick = { count.value-- },
//            painter = painterResource(id = R.drawable.ic_minus),
//            tint = MaterialTheme.colors.primary,
//        )
        Spacer(modifier = Modifier.padding(AppMargin.dim4))
        Text(
            text = count.value.toString(),
            color = colorBlack
        )
        Spacer(modifier = Modifier.padding(AppMargin.dim4))
//        CustomCircularButtonWithBorderApp(
//            onClick = { count.value++ },
//            painter = painterResource(id = R.drawable.ic_add),
//            tint = MaterialTheme.colors.primary,
//        )
    }
}