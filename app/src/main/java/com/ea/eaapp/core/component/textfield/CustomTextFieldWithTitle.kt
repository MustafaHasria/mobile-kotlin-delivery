package com.ea.eaapp.core.component.textfield

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import com.ea.eaapp.core.app.UiText
import com.ea.eaapp.core.theme.AppMargin

@Composable
fun CustomTextFieldWithTitle(
    modifier: Modifier = Modifier,
    placeholder: String,
    onValueChange: (String) -> Unit = {},
    padding: Dp = AppMargin.dim16,
    errorMessage: UiText? = null,
    text: String = "",
    isError: Boolean = false,
    isPassword: Boolean = false,
    isEmail: Boolean = false,
    isText: Boolean = false,
    isPhone: Boolean = false,
    isNumber: Boolean = false,
    isDone: Boolean = false,
    isVisible: Boolean = false,
    leadingIcon: @Composable (() -> Unit)? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    singleLine: Boolean = false,
    maxLine: Int = 1,
) {
    Column(modifier = modifier) {
        Text(
            text = placeholder,
            style = MaterialTheme.typography.body2,
            fontWeight = FontWeight.W500,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = padding),
            color = MaterialTheme.colors.onBackground,
            overflow = TextOverflow.Ellipsis,
            maxLines = 1,
        )
        Spacer(modifier = Modifier.padding(AppMargin.dim2))
        CustomTextFieldApp(
            placeholder = placeholder,
            onValueChange = onValueChange,
            padding = padding,
            errorMessage = errorMessage,
            text = text,
            isError = isError,
            isPassword = isPassword,
            isEmail = isEmail,
            isText = isText,
            isPhone = isPhone,
            isNumber = isNumber,
            isDone = isDone,
            isVisible = isVisible,
            leadingIcon = leadingIcon,
            trailingIcon = trailingIcon,
            singleLine = singleLine,
            maxLine = maxLine,
        )
    }
}