package com.ea.eaapp.core.component.button.circle

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.Card
import androidx.compose.material.Icon
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.ea.eaapp.core.functions.routate
import com.ea.eaapp.core.theme.AppElevation
import com.ea.eaapp.core.theme.AppSize

/*
* This button use inside app bar for
*  notification button,
*  back button,
*  share button......
*/
@Composable
fun CustomCircleButton(
    painter: Painter,
    iconColor: Color? = null,
    onClick: () -> Unit,
    iconSize: Dp = AppSize.size15,
    size: Dp = AppSize.size40,
    backgroundColor: Color = MaterialTheme.colors.secondary,
    withBorder: Int = 2, // 0 -> with border 100%, 1 -> with border 10%, 2 -> without border
    isBackButton: Boolean = false
) {
    Card(
        backgroundColor = backgroundColor,
        shape = CircleShape,
        border = BorderStroke(
            width = 1.dp,
            color = when (withBorder) {
                0 -> MaterialTheme.colors.primary
                1 -> MaterialTheme.colors.primary.copy(alpha = 0.1f)
                else -> backgroundColor
            },
        ),
        modifier = Modifier
            .shadow(
                elevation = AppElevation.elevation4,
                shape = CircleShape
            )
            .size(size)
            .clip(CircleShape)
            .clickable { onClick() },
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                painter = painter,
                contentDescription = "",
                tint = iconColor!!,
                modifier = Modifier
                    .size(iconSize)
                    .routate(isBackButton)
            )
        }
    }
}