package com.ea.eaapp.core.component.button.circle

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.FloatingActionButton
import androidx.compose.material.Icon
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.ea.eaapp.core.theme.AppSize

/*
* background is secondary
*/
@Composable
fun CustomFloatActionButton(
    painter: Painter,
    iconColor: Color? = null,
    onClick: () -> Unit,
    iconSize: Dp = AppSize.size25,
    size: Dp = AppSize.size48,
    backgroundColor: Color = MaterialTheme.colors.secondary,
    withBorder: Int = 2 // 0 -> with border 100%, 1 -> with border 10%, 2 -> without border
) {
    FloatingActionButton(
        onClick = onClick,
        shape = CircleShape,
        backgroundColor = backgroundColor,
        contentColor = backgroundColor,
        modifier = Modifier
            .size(size)
            .border(
                width = 1.dp,
                shape = CircleShape,
                color = when (withBorder) {
                    0 -> MaterialTheme.colors.primary
                    1 -> MaterialTheme.colors.primary.copy(alpha = 0.1f)
                    else -> backgroundColor
                }
            )
    ) {
        if (iconColor == null) {
            Image(
                painter = painter,
                contentDescription = "",
                modifier = Modifier.size(iconSize)
            )
        } else {
            Icon(
                painter = painter,
                contentDescription = "",
                tint = iconColor,
                modifier = Modifier.size(iconSize)
            )
        }

    }
}