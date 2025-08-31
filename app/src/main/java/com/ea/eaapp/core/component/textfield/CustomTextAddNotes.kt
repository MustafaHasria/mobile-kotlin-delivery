package com.ea.eaapp.core.component.textfield

import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.TextField
import androidx.compose.material.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.ea.eaapp.core.theme.*

//todo remove
@Composable
fun CustomTextFieldAddNotes(
    placeholder: String,
    padding: Dp = AppMargin.dim16,
    isSingleLine: Boolean = false,
    lines: Int = 1,
    height: Dp = AppSize.size50,
) {
    val text = remember {
        mutableStateOf("")
    }
    val interactionSource = remember { MutableInteractionSource() }
    val isFocused by interactionSource.collectIsFocusedAsState()
    val focusRequester = remember {
        FocusRequester()
    }

    TextField(
        value = text.value,
        onValueChange = {
            text.value = it
        },
        placeholder = {
            Text(
                text = placeholder,
                style = TextStyle(
                    fontWeight = FontWeight.W400,
                    fontSize = AppText.dim12,
                    fontFamily = fontPoppins,
                    fontStyle = FontStyle.Normal,
                    color = colorBlack
                ),
            )
        },
        singleLine = isSingleLine,
        textStyle = MaterialTheme.typography.body2,
        interactionSource = interactionSource,
        maxLines = lines,
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Text,
            imeAction = ImeAction.Done
        ),
        colors = TextFieldDefaults.textFieldColors(
            backgroundColor = MaterialTheme.colors.surface,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        ),
        shape = RoundedCornerShape(AppCornerShape.corner8),
        modifier = if (isFocused) {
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
        }
    )
}