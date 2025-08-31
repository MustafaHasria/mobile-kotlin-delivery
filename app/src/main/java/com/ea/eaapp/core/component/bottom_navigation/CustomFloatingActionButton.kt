package com.ea.eaapp.core.component.bottom_navigation

import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.FloatingActionButton
import androidx.compose.material.Icon
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import com.ea.eaapp.R
import com.ea.eaapp.core.theme.AppSize
import com.ea.eaapp.core.theme.colorWhite

@Composable
fun CustomFloatingActionButton() {
    FloatingActionButton(
        shape = CircleShape,
        backgroundColor = MaterialTheme.colors.primary,
        onClick = { }
    ) {
        Icon(
            painter = painterResource(id = R.drawable.ic_location1),
            contentDescription = "Location",
            tint = colorWhite,
            modifier = Modifier.size(AppSize.size30)
        )
    }
}