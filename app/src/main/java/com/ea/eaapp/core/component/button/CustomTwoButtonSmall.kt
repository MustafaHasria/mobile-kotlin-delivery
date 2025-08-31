package com.ea.eaapp.core.component.button

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.ea.eaapp.core.theme.AppCornerShape
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.colorWhite

@Composable
fun CustomTwoButtonSmall(
    onClick1: () -> Unit,
    onClick2: () -> Unit,
    text1: String,
    text2: String,
    padding: Dp = AppMargin.dim16,
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        //left button
        Button(
            modifier = Modifier.weight(1.0f),
            onClick = onClick2,
            shape = RoundedCornerShape(AppCornerShape.corner8),
            colors = ButtonDefaults.buttonColors(
                backgroundColor = MaterialTheme.colors.primary
            ),
            elevation = ButtonDefaults.elevation(
                defaultElevation = 0.dp
            ),
        ) {
            Text(
                text = text2,
                style = MaterialTheme.typography.button,
                color = colorWhite
            )
        }

        Spacer(modifier = Modifier.padding(horizontal = padding))

        //right button
        Button(
            modifier = Modifier.weight(1.0f),
            onClick = onClick1,
            shape = RoundedCornerShape(AppCornerShape.corner8),
            colors = ButtonDefaults.buttonColors(
                backgroundColor = MaterialTheme.colors.surface
            ),
            elevation = ButtonDefaults.elevation(
                defaultElevation = 0.dp
            ),
        ) {
            Text(
                text = text1,
                style = MaterialTheme.typography.button,
                color = MaterialTheme.colors.primary
            )
        }
    }
}