package com.ea.eaapp.features.meal.presentation.component.item

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.ea.eaapp.core.theme.AppCornerShape
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.features.meal.domain.model.ProductSize

@Composable
fun ItemSize(
    item: ProductSize,
    onClick: () -> Unit
) {
    Column {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = AppMargin.dim16)
                .clip(RoundedCornerShape(AppCornerShape.corner8))
                .clickable { onClick() },
            backgroundColor = MaterialTheme.colors.surface,
            shape = RoundedCornerShape(AppCornerShape.corner8),
            border = if (item.isSelected) {
                BorderStroke(width = 1.dp, color = MaterialTheme.colors.primary)
            } else {
                null
            },
            elevation = 0.dp
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = AppMargin.dim16)
                    .padding(horizontal = AppMargin.dim12)
            ) {
                Text(
                    text = item.name,
                    style = MaterialTheme.typography.h1,
                    color = if (item.isSelected) {
                        MaterialTheme.colors.primary
                    } else {
                        MaterialTheme.colors.onSurface.copy(alpha = 0.7f)
                    },
                    modifier = Modifier.weight(1.0f)
                )
                Spacer(modifier = Modifier.padding(AppMargin.dim4))
                Text(
                    text = item.price.toString(),
                    style = MaterialTheme.typography.h1,
                    color = if (item.isSelected) {
                        MaterialTheme.colors.primary
                    } else {
                        MaterialTheme.colors.onSurface.copy(alpha = 0.7f)
                    },
                )
            }
        }

        Spacer(modifier = Modifier.padding(AppMargin.dim4))
    }

}