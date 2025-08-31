package com.ea.eaapp.features.profile.presentation.component.item

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.Icon
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import com.ea.eaapp.R
import com.ea.eaapp.core.functions.routate
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize

@Composable
fun ItemOption(
    painter: Painter = painterResource(id = R.drawable.ic_add),
    text: String,
    onClick: () -> Unit,
    withArrow: Boolean = true,
    withIcon: Boolean = true,
) {
    Column(
        modifier = Modifier.clickable {
            onClick()
        }) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = AppMargin.dim16)
                .padding(vertical = AppMargin.dim4),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (withIcon) {
                Icon(
                    painter = painter,
                    contentDescription = "",
                    tint = MaterialTheme.colors.primary,
                    modifier = Modifier.size(AppSize.size25)
                )
            }
            Spacer(modifier = Modifier.padding(AppMargin.dim4))
            Text(
                text = text,
                modifier = Modifier
                    .weight(1.0f)
                    .padding(vertical = AppMargin.dim8),
                color = MaterialTheme.colors.onBackground,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                style = MaterialTheme.typography.subtitle2,
            )

            if (withArrow) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_left_arrow),
                    contentDescription = "",
                    tint = MaterialTheme.colors.primary,
                    modifier = Modifier
                        .routate(isBackButton = true)
                        .size(AppSize.size15)
                )
            }
        }
    }
}