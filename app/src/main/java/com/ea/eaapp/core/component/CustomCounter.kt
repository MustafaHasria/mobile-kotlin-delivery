package com.ea.eaapp.core.component

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import com.ea.eaapp.R
import com.ea.eaapp.core.component.button.circle.CustomFloatActionButton
import com.ea.eaapp.core.theme.AppSize
import com.ea.eaapp.core.theme.AppText
import com.ea.eaapp.core.theme.fontPoppins

@Composable
fun CustomCounter() {
    Row(
        verticalAlignment = Alignment.CenterVertically,
    ) {
        var number by remember {
            mutableStateOf(0)
        }

        CustomFloatActionButton(
            painter = painterResource(id = R.drawable.ic_minus),
            iconColor = MaterialTheme.colors.primary,
            iconSize = AppSize.size25,
            onClick = { number-- },
            backgroundColor = MaterialTheme.colors.secondary,
            withBorder = 0
        )

        Text(
            text = number.toString(),
            style = textStyleCounter,
            color = MaterialTheme.colors.onBackground,
            modifier = Modifier.size(AppSize.size25),
            textAlign = TextAlign.Center
        )

        CustomFloatActionButton(
            painter = painterResource(id = R.drawable.ic_add),
            iconColor = MaterialTheme.colors.primary,
            iconSize = AppSize.size25,
            onClick = { number++ },
            backgroundColor = MaterialTheme.colors.secondary,
            withBorder = 0
        )

    }
}

val textStyleCounter = TextStyle(
    fontWeight = FontWeight.W300,
    fontSize = AppText.dim20,
    fontFamily = fontPoppins,
    fontStyle = FontStyle.Normal,
)