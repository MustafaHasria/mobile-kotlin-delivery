package com.ea.eaapp.features.meal.presentation.component

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ea.eaapp.core.theme.*

//@Composable
//fun ItemSpecialInstruction(size: Size1) {
//    Button(
//        onClick = { size.isSelected = !(size.isSelected) },
//        shape = RoundedCornerShape(AppCornerShape.corner8),
//        colors = ButtonDefaults.buttonColors(
//            backgroundColor = colorWhite
//        ),
//        border = if (size.isSelected) BorderStroke(
//            width = 1.dp,
//            color = MaterialTheme.colors.primary
//        ) else null,
//        modifier = Modifier
//            .fillMaxWidth()
//            .padding(horizontal = AppMargin.dim16, vertical = AppMargin.dim8)
//            .height(AppSize.size50)
//    ) {
//        Row(
//            verticalAlignment = Alignment.CenterVertically,
//            horizontalArrangement = Arrangement.SpaceBetween
//        ) {
//            Spacer(modifier = Modifier.padding(AppMargin.dim4))
//            Text(
//                text = size.name,
//                color = colorBlack,
//            )
//            Spacer(modifier = Modifier.weight(1.0f))
//        }
//    }
//}