package com.ea.eaapp.core.component.textfield

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.Icon
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import com.ea.eaapp.R
import com.ea.eaapp.core.theme.*

@Composable
fun CustomTextFieldSearch(
    onValueChange: (String) -> Unit = {},
    text: String = "",
    onSearch: () -> Unit = {},
    clear: @Composable () -> Unit = {}
) {
    BasicTextField(
        value = text,
        onValueChange = {
            onValueChange(it)
        },
        textStyle = MaterialTheme.typography.body2.copy(color = MaterialTheme.colors.onSurface),
        maxLines = 1,
        singleLine = true,
        keyboardOptions = KeyboardOptions(
            imeAction = ImeAction.Search,
        ),
        keyboardActions = KeyboardActions(
            onSearch = {
                onSearch()
            }
        ),
        cursorBrush = SolidColor(MaterialTheme.colors.primary),
        decorationBox = { innerTextField ->
            Row(
                modifier = Modifier
                    .height(AppSize.size40)
                    .fillMaxWidth()
                    .shadow(
                        elevation = AppElevation.elevation4,
                        shape = RoundedCornerShape(AppCornerShape.corner25)
                    )
                    .background(
                        color = MaterialTheme.colors.surface,
                        shape = RoundedCornerShape(AppCornerShape.corner25)
                    ),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Spacer(modifier = Modifier.padding(AppMargin.dim8))
                Icon(
                    painter = painterResource(id = R.drawable.ic_search),
                    contentDescription = null,
                    tint = MaterialTheme.colors.onBackground,
                )
                Spacer(modifier = Modifier.padding(AppMargin.dim4))
                Box(modifier = Modifier.weight(1.0f)) {
                    if (text.isEmpty()) {
                        Text(
                            text = stringResource(id = R.string.strSearch),
                            style = MaterialTheme.typography.body2,
                            color = colorEmperor,
                        )
                    }
                    Box(modifier = Modifier.padding(end = AppMargin.dim16)) {
                        innerTextField()
                    }
                }
                clear()
            }
        },
    )
}


/*

@Composable
fun CustomTextFieldSearch() {
    val text = remember {
        mutableStateOf("")
    }
    TextField(
        value = text.value,
        onValueChange = {
            text.value = it
        },
        placeholder = {
            Text(
                text = stringResource(id = R.string.strSearch),
                style = MaterialTheme.typography.h6,
                color = colorEmperor,
                lineHeight = 80.sp
            )
        },
        textStyle = TextStyle(
            fontWeight = FontWeight.W400,
            fontSize = AppText.dim12,
            fontFamily = fontPoppins,
            fontStyle = FontStyle.Normal,
            lineHeight = 80.sp,
        ),
        keyboardOptions = KeyboardOptions(
            imeAction = ImeAction.Search
        ),
        singleLine = true,
        leadingIcon = {
            Icon(
                painter = painterResource(id = R.drawable.ic_search),
                contentDescription = "Search",
                tint = MaterialTheme.colors.onBackground
            )
        },
        colors = TextFieldDefaults.textFieldColors(
            backgroundColor = MaterialTheme.colors.surface,
            textColor = MaterialTheme.colors.onBackground,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        ),
        modifier = Modifier
            .shadow(
                elevation = AppElevation.elevation4,
                shape = RoundedCornerShape(AppCornerShape.corner25)
            )
            .fillMaxWidth()
            .height(AppSize.size40)
    )
}

*/