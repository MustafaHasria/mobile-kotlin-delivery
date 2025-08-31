package com.ea.eaapp.core.component.button.withtext

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Icon
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import com.ea.eaapp.core.theme.AppCornerShape
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize
import com.ea.eaapp.core.theme.colorWhite

@Composable
fun CustomButtonWithEndText(
    onClick: () -> Unit,
    painter: Painter,
    text: String,
) {
    Box(
        modifier = Modifier
            .clickable {
                onClick()
            }) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = AppMargin.dim16),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                modifier = Modifier
                    .size(AppSize.size35)
                    .background(
                        shape = RoundedCornerShape(AppCornerShape.corner8),
                        color = MaterialTheme.colors.primary
                    ),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Icon(
                    painter = painter,
                    contentDescription = text,
                    modifier = Modifier.size(AppSize.size15),
                    tint = colorWhite
                )
            }

            Spacer(modifier = Modifier.padding(AppMargin.dim4))

            Text(
                text = text,
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colors.onBackground,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                style = MaterialTheme.typography.body1,
                fontWeight = FontWeight.W600
            )

        }
    }
}