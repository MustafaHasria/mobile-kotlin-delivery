package com.ea.eaapp.core.component.textfield

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.Dp
import com.ea.eaapp.R
import com.ea.eaapp.core.app.UiText
import com.ea.eaapp.core.component.VisibilityItem
import com.ea.eaapp.core.theme.AppCornerShape
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize
import com.ea.eaapp.core.theme.colorSilver

@Composable
fun CustomOutlinedTextFieldApp(
    placeholder: String,
    onValueChange: (String) -> Unit = {},
    padding: Dp = AppMargin.dim16,
    errorMessage: UiText? = null,
    isError: Boolean = false,
    isPassword: Boolean = false,
    isEmail: Boolean = false,
    isText: Boolean = false,
    isPhone: Boolean = false,
    isNumber: Boolean = false,
    isDone: Boolean = false,
    singleLine: Boolean = false,
    maxLine: Int = 1,
) {

    val context = LocalContext.current
    val isVisible = remember {
        mutableStateOf(false)
    }

    var value by remember {
        mutableStateOf("")
    }
//    var error by rememberSaveable {
//        mutableStateOf(isError)
//    }

    Column {
        OutlinedTextField(
            value = value,
            onValueChange = {
                value = it
                onValueChange(it)
            },
            trailingIcon = {
                VisibilityItem(
                    {
                        IconButton(
                            onClick =
                            {
                                isVisible.value = !(isVisible.value)
                            }
                        ) {
                            Icon(
                                painter = if (isVisible.value) painterResource(id = R.drawable.ic_visible) else painterResource(
                                    id = R.drawable.ic_invisible
                                ),
                                contentDescription = "Visible",
                                tint = colorSilver,
                                modifier = Modifier.size(AppSize.size20)
                            )
                        }
                    },
                    state = isPassword
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = padding),
            shape = RoundedCornerShape(AppCornerShape.corner8),
            label = {
                Text(
                    text = placeholder,
                    style = MaterialTheme.typography.body2,
                )
            },
            textStyle = MaterialTheme.typography.body2,
            singleLine = singleLine,
            maxLines = maxLine,
            colors = TextFieldDefaults.outlinedTextFieldColors(
                focusedBorderColor = MaterialTheme.colors.primary,
                unfocusedBorderColor = MaterialTheme.colors.primary.copy(alpha = 0.3f),
                textColor = MaterialTheme.colors.onBackground,
                backgroundColor = MaterialTheme.colors.surface
            ),
            isError = isError,
            visualTransformation =
            if (isPassword) {
                if (isVisible.value) VisualTransformation.None else PasswordVisualTransformation()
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
        )
        if (isError) {
            Text(
                text = errorMessage!!.asString(context),
                color = MaterialTheme.colors.error,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = padding)
            )
        }
    }

}