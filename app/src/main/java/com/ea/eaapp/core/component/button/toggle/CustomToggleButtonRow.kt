package com.ea.eaapp.core.component.button.toggle

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.ea.eaapp.core.theme.AppCornerShape
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize
import com.ea.eaapp.core.theme.colorWhite

@Composable
fun CustomToggleButtonRow(
    state: Int,
    padding: Dp = AppMargin.dim16,
    onClickOne: () -> Unit,
    onClickTwo: () -> Unit,
    textOne: String,
    textTwo: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = padding)
            .background(
                shape = RoundedCornerShape(AppCornerShape.corner8),
                color = MaterialTheme.colors.surface
            )
            .border(
                width = 1.dp,
                color = MaterialTheme.colors.primary,
                shape = RoundedCornerShape(AppCornerShape.corner8)
            )
            .height(AppSize.size48)
    ) {
        Row(
            modifier = Modifier
                .weight(1.0f)
                .fillMaxSize()
                .background(
                    shape = RoundedCornerShape(AppCornerShape.corner8),
                    color = if (state == 1)
                        MaterialTheme.colors.primary
                    else
                        MaterialTheme.colors.surface
                )
                .clip(RoundedCornerShape(AppCornerShape.corner8))
                .clickable {
                    onClickTwo()
                },
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = textTwo,
                style = MaterialTheme.typography.subtitle2,
                color = if (state == 1)
                    colorWhite
                else
                    MaterialTheme.colors.primary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }

        Row(
            modifier = Modifier
                .weight(1.0f)
                .fillMaxSize()
                .background(
                    shape = RoundedCornerShape(AppCornerShape.corner8),
                    color = if (state == 0)
                        MaterialTheme.colors.primary
                    else
                        MaterialTheme.colors.surface
                )
                .clip(RoundedCornerShape(AppCornerShape.corner8))
                .clickable {
                    onClickOne()
                },
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = textOne,
                style = MaterialTheme.typography.subtitle2,
                color = if (state == 0)
                    colorWhite
                else
                    MaterialTheme.colors.primary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}
