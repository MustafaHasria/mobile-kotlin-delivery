package com.ea.eaapp.core.component.appbar

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import com.ea.eaapp.R
import com.ea.eaapp.core.component.button.circle.CustomCircleButton
import com.ea.eaapp.core.theme.AppCornerShape
import com.ea.eaapp.core.theme.AppElevation
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize

/*
* App bar with three button
*/
@Composable
fun CustomAppBarFirstFigure(
    title: String,
    firstPainter: Painter = painterResource(id = R.drawable.ic_filter),
    secondPainter: Painter = painterResource(id = R.drawable.ic_search),
    thirdPainter: Painter = painterResource(id = R.drawable.ic_notification),
    firstOnClick: () -> Unit,
    secondOnClick: () -> Unit,
    thirdOnClick: () -> Unit,
    isBackButton: Boolean = false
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
                painter = firstPainter,
                iconColor = MaterialTheme.colors.onBackground,
                onClick = { firstOnClick() },
                withBorder = 1,
                isBackButton = isBackButton
            )
            Spacer(modifier = Modifier.padding(AppMargin.dim4))
            Text(
                text = title,
                style = MaterialTheme.typography.subtitle1,
                color = MaterialTheme.colors.onBackground,
                modifier = Modifier.weight(1.0f),
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
            ) {
                CustomCircleButton(
                    painter = secondPainter,
                    iconColor = MaterialTheme.colors.onBackground,
                    onClick = { secondOnClick() },
                    withBorder = 1
                )
                Spacer(modifier = Modifier.width(AppSize.size8))
                CustomCircleButton(
                    painter = thirdPainter,
                    iconColor = MaterialTheme.colors.onBackground,
                    onClick = { thirdOnClick() },
                    withBorder = 1
                )
            }
        }
    }
}