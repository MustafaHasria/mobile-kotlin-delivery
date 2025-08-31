package com.ea.eaapp.core.component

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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.ea.eaapp.R
import com.ea.eaapp.core.app.UiText
import com.ea.eaapp.core.theme.AppCornerShape
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize
import com.ea.eaapp.core.theme.colorSilver


@Composable
fun CustomCardFiledWithTitle(
    padding: Dp = AppMargin.dim16,
    errorMessage: UiText? = null,
    isError: Boolean,
    text: String,
    placeholder: String,
    leadingIcon: @Composable (() -> Unit)? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    onClick: () -> Unit
) {
    Column {
        Text(
            text = placeholder,
            style = MaterialTheme.typography.body2,
            fontWeight = FontWeight.W500,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = AppMargin.dim16),
            color = MaterialTheme.colors.onBackground,
            overflow = TextOverflow.Ellipsis,
            maxLines = 1,
        )
        Spacer(modifier = Modifier.padding(AppMargin.dim2))
        CustomCardFiled(
            padding = padding,
            errorMessage = errorMessage,
            isError = isError,
            text = text,
            placeholder = placeholder,
            leadingIcon = leadingIcon,
            trailingIcon = trailingIcon,
            onClick = onClick
        )
    }
}

@Composable
fun CustomCardFiled(
    padding: Dp = AppMargin.dim16,
    errorMessage: UiText? = null,
    isError: Boolean,
    text: String,
    placeholder: String,
    leadingIcon: @Composable (() -> Unit)? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    onClick: () -> Unit
) {
    val context = LocalContext.current
    Column {
        Row(
            modifier = Modifier
                .height(AppSize.size48)
                .padding(horizontal = padding)
                .fillMaxWidth()
                .clip(RoundedCornerShape(AppCornerShape.corner8))
                .background(
                    shape = RoundedCornerShape(AppCornerShape.corner8),
                    color = MaterialTheme.colors.surface
                )
                .border(
                    width = 1.dp,
                    color = MaterialTheme.colors.primary.copy(alpha = 0.3f),
                    shape = RoundedCornerShape(AppCornerShape.corner8)
                )
                .clickable { onClick() },
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (leadingIcon != null){
                leadingIcon()
            } else {
                Spacer(modifier = Modifier.padding(AppMargin.dim8))
            }
            if (text.isEmpty()) {
                Text(
                    text = placeholder,
                    style = MaterialTheme.typography.body2,
                    fontWeight = FontWeight.W500,
                    modifier = Modifier.weight(1.0f),
                    color = colorSilver,
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1,
                )
            } else {
                Text(
                    text = text,
                    style = MaterialTheme.typography.body2,
                    fontWeight = FontWeight.W500,
                    modifier = Modifier.weight(1.0f),
                    color = MaterialTheme.colors.onBackground,
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1,
                )
            }
            if (trailingIcon != null){
                trailingIcon()
            } else {
                Spacer(modifier = Modifier.padding(AppMargin.dim8))
            }
        }
    }
    Text(
        text = if (isError) errorMessage!!.asString(context) else "",
        color = MaterialTheme.colors.error,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = padding)
    )
}
