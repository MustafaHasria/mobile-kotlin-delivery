package com.ea.eaapp.core.component.appbar

import androidx.compose.foundation.layout.*
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import com.ea.eaapp.R
import com.ea.eaapp.core.component.button.circle.CustomCircleButton
import com.ea.eaapp.core.theme.AppMargin

@Composable
fun CustomAppBarWithoutBackground(
    leadingPainter: Painter = painterResource(id = R.drawable.ic_back),
    trailingIconPainter: Painter = painterResource(id = R.drawable.ic_share),
    leadingOnClick: () -> Unit,
    trailingOnClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = AppMargin.dim16, vertical = AppMargin.dim8)
            .statusBarsPadding(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        CustomCircleButton(
            painter = leadingPainter,
            iconColor = MaterialTheme.colors.onBackground,
            onClick = leadingOnClick,
            withBorder = 1,
            isBackButton = true
        )
        Spacer(modifier = Modifier.weight(1.0f))
        CustomCircleButton(
            painter = trailingIconPainter,
            iconColor = MaterialTheme.colors.onBackground,
            onClick = trailingOnClick,
            withBorder = 1
        )
    }
}