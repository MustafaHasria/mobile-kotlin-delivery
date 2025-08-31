package com.ea.eaapp.core.component.textfield

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
 import com.ea.eaapp.core.app.UiText
import com.ea.eaapp.core.functions.*
import com.ea.eaapp.core.theme.*

@Composable
fun CustomTextFieldApp1(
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
    height: Dp = AppSize.size50,
) {
    val context = LocalContext.current
    val interactionSource = remember { MutableInteractionSource() }
    val isFocused by interactionSource.collectIsFocusedAsState()
    val focusRequester = remember {
        FocusRequester()
    }

    Column {
        TextField(
            value = if (isPhone || isNumber) {
                if (isNumber(text)) text else ""
            } else text,
            onValueChange = {
                if (isPhone || isNumber) {
                    if (isNumber(it)) onValueChange(it)
                } else onValueChange(it)
            },
            placeholder = {
                Text(
                    text = placeholder,
                    style = MaterialTheme.typography.body2,
                )
            },
            textStyle = MaterialTheme.typography.body2,
            singleLine = singleLine,
            maxLines = maxLine,
            leadingIcon = leadingIcon, //Start
            trailingIcon = trailingIcon, //End
            interactionSource = interactionSource,
            visualTransformation =
            if (isPassword) {
                if (isVisible) VisualTransformation.None else PasswordVisualTransformation()
            } else {
                VisualTransformation.None
            },
            keyboardOptions = KeyboardOptions(
                keyboardType =
                if (isPassword) KeyboardType.Password
                else if (isEmail) KeyboardType.Email
                else if (isText) KeyboardType.Text
                else if (isPhone) KeyboardType.Phone
                else if (isNumber) KeyboardType.Number
                else KeyboardType.Text,
                imeAction = if (isDone) ImeAction.Done else ImeAction.Next
            ),
            colors = TextFieldDefaults.textFieldColors(
                textColor = MaterialTheme.colors.onBackground,
                backgroundColor = MaterialTheme.colors.surface,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            ),
            shape = RoundedCornerShape(AppCornerShape.corner8),
            modifier =
            if (isFocused) {
                Modifier
                    .padding(horizontal = padding)
                    .border(
                        width = 1.dp,
                        shape = RoundedCornerShape(AppCornerShape.corner8),
                        color = MaterialTheme.colors.primary
                    )
                    .height(height)
                    .fillMaxWidth()
                    .focusRequester(focusRequester)
            } else if (isError) {
                Modifier
                    .padding(horizontal = padding)
                    .border(
                        width = 1.dp,
                        shape = RoundedCornerShape(AppCornerShape.corner8),
                        color = MaterialTheme.colors.error
                    )
                    .height(height)
                    .fillMaxWidth()
                    .focusRequester(focusRequester)
            } else {
                Modifier
                    .padding(horizontal = padding)
                    .border(
                        width = 1.dp,
                        shape = RoundedCornerShape(AppCornerShape.corner8),
                        color = MaterialTheme.colors.primary.copy(alpha = 0.3f)
                    )
                    .height(height)
                    .fillMaxWidth()
                    .focusRequester(focusRequester)
            },
        )
        Text(
            text = if (isError) errorMessage!!.asString(context) else "",
            color = MaterialTheme.colors.error,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = padding)
        )
    }
}

@Composable
fun CustomTextFieldApp(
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
    height: Dp = AppSize.size50,
) {
    val context = LocalContext.current
    val interactionSource = remember { MutableInteractionSource() }
    val isFocused by interactionSource.collectIsFocusedAsState()
    val focusRequester = remember {
        FocusRequester()
    }
    Column {
        BasicTextField(
            value = if (isPhone || isNumber) {
                if (isNumber(text)) text else ""
            } else text,
            onValueChange = {
                if (isPhone || isNumber) {
                    if (isNumber(it)) onValueChange(it)
                } else onValueChange(it)
            },
            textStyle = MaterialTheme.typography.body2.copy(color = MaterialTheme.colors.onSurface),
            maxLines = maxLine,
            singleLine = singleLine,
            interactionSource = interactionSource,
            visualTransformation =
            if (isPassword) {
                if (isVisible) VisualTransformation.None else PasswordVisualTransformation()
            } else {
                VisualTransformation.None
            },
            keyboardOptions = KeyboardOptions(
                keyboardType =
                if (isPassword) KeyboardType.Password
                else if (isEmail) KeyboardType.Email
                else if (isText) KeyboardType.Text
                else if (isPhone) KeyboardType.Phone
                else if (isNumber) KeyboardType.Number
                else KeyboardType.Text,
                imeAction = if (isDone) ImeAction.Done else ImeAction.Next
            ),
            cursorBrush = SolidColor(MaterialTheme.colors.primary),
            decorationBox = { innerTextField ->
                Row(
                    modifier =
                    if (isFocused) {
                        Modifier
                            .padding(horizontal = padding)
                            .border(
                                width = 1.dp,
                                shape = RoundedCornerShape(AppCornerShape.corner8),
                                color = MaterialTheme.colors.primary
                            )
                            .background(
                                color = MaterialTheme.colors.surface,
                                shape = RoundedCornerShape(AppCornerShape.corner8)
                            )
                            .height(height)
                            .fillMaxWidth()
                            .focusRequester(focusRequester)
                    } else if (isError) {
                        Modifier
                            .padding(horizontal = padding)
                            .border(
                                width = 1.dp,
                                shape = RoundedCornerShape(AppCornerShape.corner8),
                                color = MaterialTheme.colors.error
                            )
                            .background(
                                color = MaterialTheme.colors.surface,
                                shape = RoundedCornerShape(AppCornerShape.corner8)
                            )
                            .height(height)
                            .fillMaxWidth()
                            .focusRequester(focusRequester)
                    } else {
                        Modifier
                            .padding(horizontal = padding)
                            .border(
                                width = 1.dp,
                                shape = RoundedCornerShape(AppCornerShape.corner8),
                                color = MaterialTheme.colors.primary.copy(alpha = 0.3f)
                            )
                            .background(
                                color = MaterialTheme.colors.surface,
                                shape = RoundedCornerShape(AppCornerShape.corner8)
                            )
                            .height(height)
                            .fillMaxWidth()
                            .focusRequester(focusRequester)
                    },
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (leadingIcon != null) {
                        leadingIcon()
                    } else {
                        Spacer(modifier = Modifier.padding(AppMargin.dim8))
                    }
                    Box(modifier = Modifier.weight(1.0f)) {
                        if (text.isEmpty()) {
                            Text(
                                text = placeholder,
                                style = MaterialTheme.typography.body2,
                                color = colorSilver
                                ,
                            )
                        }
                        Box(modifier = Modifier.fillMaxWidth()) {
                            innerTextField()
                        }
                    }
                    if (trailingIcon != null) {
                        trailingIcon()
                    } else {
                        Spacer(modifier = Modifier.padding(AppMargin.dim8))
                    }
                }
            },
        )
        Text(
            text = if (isError) errorMessage!!.asString(context) else "",
            color = MaterialTheme.colors.error,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = padding)
        )
    }
}