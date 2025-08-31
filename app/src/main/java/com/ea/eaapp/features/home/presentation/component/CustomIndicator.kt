package com.ea.eaapp.features.home.presentation.component

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize

@Composable
fun CustomIndicator(count: Int, index: Int) {
    Column {
        Row(
            modifier = Modifier.wrapContentWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            for (i in 0..count) {
                CustomCircularPoint(
                    backgroundColor = if (i == index) Color.White else Color.White.copy(0.7f),
                    size = if (i == index) AppSize.size15 else AppSize.size10,
                    isBorder = true,
                    borderColor = Color(0xFF6C70FE)
                )
                Spacer(modifier = Modifier.padding(AppMargin.dim2))
            }
        }
        Spacer(modifier = Modifier.padding(AppMargin.dim4))
    }
}
