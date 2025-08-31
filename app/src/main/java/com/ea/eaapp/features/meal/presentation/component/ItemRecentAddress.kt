package com.ea.eaapp.features.meal.presentation.component

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.ea.eaapp.R
import com.ea.eaapp.core.theme.AppCornerShape
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize

@Composable
fun ItemRecentAddress(title: String, isSelected: Boolean) {
    Button(
        onClick = { },
        shape = RoundedCornerShape(AppCornerShape.corner8),
        colors = ButtonDefaults.buttonColors(
            backgroundColor = MaterialTheme.colors.surface
        ),
        border = if (isSelected) BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colors.primary
        ) else null,
        elevation = ButtonDefaults.elevation(
            defaultElevation = 0.dp
        ),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = AppMargin.dim8)
            .height(AppSize.size50)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start,
            modifier = Modifier.fillMaxWidth()
        ) {
            Spacer(modifier = Modifier.padding(AppMargin.dim4))
            Icon(
                painter = painterResource(id = R.drawable.ic_location),
                contentDescription = "",
                modifier = Modifier.size(AppSize.size15),
                tint = MaterialTheme.colors.primary
            )
            Spacer(modifier = Modifier.padding(AppMargin.dim2))
            Text(
                text = title,
                color = MaterialTheme.colors.onBackground,
            )
            Spacer(modifier = Modifier.padding(AppMargin.dim4))
        }
    }
}