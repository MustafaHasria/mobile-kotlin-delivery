package com.ea.eaapp.core.component.appbar

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import com.ea.eaapp.R
import com.ea.eaapp.core.component.button.circle.CustomCircleButton
import com.ea.eaapp.core.theme.AppCornerShape
import com.ea.eaapp.core.theme.AppElevation
import com.ea.eaapp.core.theme.AppMargin

/*
* App bar with two button
*/
@Composable
fun CustomAppBarSecondFigure(
    title: String = "",
    leadingPainter: Painter = painterResource(id = R.drawable.ic_back),
    trailingIconPainter: Painter = painterResource(id = R.drawable.ic_notification),
    leadingColor: Color = MaterialTheme.colors.onBackground,
    trailingColor: Color = MaterialTheme.colors.onBackground,
    leadingOnClick: () -> Unit,
    trailingOnClick: () -> Unit,
    isBackButton: Boolean = true,
    withNotification: Boolean = true
) {
    Card(
        elevation = AppElevation.elevation8,
        shape = RoundedCornerShape(
            bottomEnd = AppCornerShape.corner16,
            bottomStart = AppCornerShape.corner16
        ),
        backgroundColor = MaterialTheme.colors.secondary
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
                iconColor = leadingColor,
                onClick = { leadingOnClick() },
                withBorder = 1,
                isBackButton = isBackButton
            )
            Spacer(modifier = Modifier.padding(AppMargin.dim4))
            Text(
                text = title,
                style = MaterialTheme.typography.subtitle1,
                modifier = Modifier.weight(1.0f),
                color = MaterialTheme.colors.onBackground,
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.padding(AppMargin.dim4))
            if (withNotification) {
                CustomCircleButton(
                    painter = trailingIconPainter,
                    iconColor = trailingColor,
                    onClick = { trailingOnClick() },
                    withBorder = 1
                )
            }
        }
    }
}