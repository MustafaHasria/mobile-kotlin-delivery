package com.ea.eaapp.features.meal.presentation.component.item

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.features.meal.domain.model.ProductAddition

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun ItemAddition(
    item: ProductAddition,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = AppMargin.dim16),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        CompositionLocalProvider(LocalMinimumTouchTargetEnforcement provides false) {
            Checkbox(
                checked = item.isSelected,
                onCheckedChange = {
                    onClick()
                    item.isSelected = it
//                    val state = viewModel.formState.rememberMe
//                    viewModel.onEvent(SignInEvent.RememberMeChange(!state))
                },
                colors = CheckboxDefaults.colors(
                    checkedColor = MaterialTheme.colors.primary,
                    uncheckedColor = MaterialTheme.colors.primary
                )
            )
        }
        Spacer(modifier = Modifier.padding(AppMargin.dim2))
        Text(
            text = item.name,
            style = MaterialTheme.typography.h1,
            color = MaterialTheme.colors.onSurface.copy(alpha = 0.7f),
            overflow = TextOverflow.Ellipsis,
            maxLines = 1,
            modifier = Modifier.weight(1.0f)
        )

        Spacer(modifier = Modifier.padding(AppMargin.dim2))
        if (item.price != 0) {
            Text(
                text = item.price.toString(),
                style = MaterialTheme.typography.h1,
                color = MaterialTheme.colors.onSurface.copy(alpha = 0.7f),
                overflow = TextOverflow.Ellipsis,
                maxLines = 1
            )
        }
    }
}