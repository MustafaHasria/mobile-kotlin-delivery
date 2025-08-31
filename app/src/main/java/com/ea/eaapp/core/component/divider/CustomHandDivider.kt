package com.ea.eaapp.core.component.divider

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.ea.eaapp.core.theme.AppMargin

@Composable
fun CustomHandDivider() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .width(AppMargin.dim50)
                .height(AppMargin.dim4)
                .background(color = Color(0XFF1A676767))
        )
    }
}