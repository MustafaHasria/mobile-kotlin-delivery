package com.ea.eaapp.core.component.expanded

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import com.ea.eaapp.core.theme.AppMargin

@Composable
fun CustomExpandedCard(
    title: String,
    icon: @Composable () -> Unit = {},
    isExpanded: Boolean,
    padding: Dp = AppMargin.dim16,
    body: @Composable () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = padding)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = title,
                style = MaterialTheme.typography.body2,
                fontWeight = FontWeight.W500,
                modifier = Modifier.weight(1.0f),
                color = MaterialTheme.colors.onBackground,
                overflow = TextOverflow.Ellipsis,
                maxLines = 1,
            )
            icon()
        }
        if (isExpanded) {
            body()
        }
    }
}