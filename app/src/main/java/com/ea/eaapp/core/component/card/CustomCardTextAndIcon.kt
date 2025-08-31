package com.ea.eaapp.core.component.card

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.Icon
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.ea.eaapp.core.theme.AppCornerShape
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize

@Composable
fun CustomCardTextAndIcon(
    text: String,
    painter: Painter,
    padding: Dp = AppMargin.dim16
) {
    Card(
        modifier = Modifier.padding(horizontal = padding),
        backgroundColor = MaterialTheme.colors.surface,
        elevation = 0.dp,
        shape = RoundedCornerShape(AppCornerShape.corner8),
    ) {
        Column {
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = AppMargin.dim8)
            ) {
                Text(
                    text = text,
                    color = MaterialTheme.colors.onBackground,
                    style = MaterialTheme.typography.body1,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.weight(1.0f))
                Icon(
                    painter = painter,
                    contentDescription = null,
                    tint = MaterialTheme.colors.primary,
                    modifier = Modifier.size(AppSize.size15)
                )
            }
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
        }

    }
}