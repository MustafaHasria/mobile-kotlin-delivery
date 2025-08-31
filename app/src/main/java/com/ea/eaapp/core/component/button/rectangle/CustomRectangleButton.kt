package com.ea.eaapp.core.component.button.rectangle

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.ea.eaapp.core.theme.*

/*
* background button is primary or secondary
*/
@Composable
fun CustomRectangleButton(
    onClick: () -> Unit,
    text: String,
    padding: Dp = AppMargin.dim16,
    backgroundColor: Color = MaterialTheme.colors.primary,
    withBorder: Boolean = false,
    coloBorder: Color = MaterialTheme.colors.primary,
    withIcon: Boolean = false,
    withElevation: Boolean = true,
    icon: @Composable () -> Unit = {}
) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(AppCornerShape.corner8),
        colors = ButtonDefaults.buttonColors(
            backgroundColor = backgroundColor
        ),
        elevation = ButtonDefaults.elevation(
            defaultElevation = if (!withElevation) 0.dp else AppElevation.elevation4
        ),
        modifier = if (withBorder) {
            Modifier
                .fillMaxWidth()
                .padding(horizontal = padding)
                .height(AppSize.size48)
                .border(
                    width = 1.dp,
                    shape = RoundedCornerShape(AppCornerShape.corner8),
                    color = coloBorder
                )
        } else {
            Modifier
                .fillMaxWidth()
                .padding(horizontal = padding)
                .height(AppSize.size48)
        }
    ) {
        Row(
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth()
        ) {
            if (withIcon) {
                Row {
                    Spacer(modifier = Modifier.padding(AppMargin.dim2))
                    icon()
                }
            }
            Text(
                text = text,
                style = MaterialTheme.typography.button,
                color = if (withBorder) colorGolden else colorWhite
            )
        }

    }
}
