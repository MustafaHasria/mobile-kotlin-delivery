package com.ea.eaapp.features.meal.presentation.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import coil.compose.AsyncImage
import com.ea.eaapp.core.theme.*

//@Composable
//fun ItemDrink(drink: Drink) {
//    Card(
//        elevation = AppElevation.elevation4,
//        shape = RoundedCornerShape(AppCornerShape.corner16),
//        modifier = Modifier
//            .wrapContentHeight()
//            .width(AppSize.size100)
//            .padding(horizontal = AppMargin.dim4, vertical = AppMargin.dim8)
//    ) {
//        Column(horizontalAlignment = Alignment.CenterHorizontally) {
//            Box(
//                modifier = Modifier
//                    .height(AppSize.size100)
//                    .background(MaterialTheme.colors.background),
//            ) {
//                AsyncImage(
//                    model = drink.image,
//                    contentScale = ContentScale.Crop,
//                    contentDescription = "",
//                    modifier = Modifier.fillMaxSize()
//                )
//            }
//
//            Text(
//                text = drink.name,
//                color = MaterialTheme.colors.primary
//            )
//            Text(text = drink.price, color = colorBlack)
//        }
//    }
//}