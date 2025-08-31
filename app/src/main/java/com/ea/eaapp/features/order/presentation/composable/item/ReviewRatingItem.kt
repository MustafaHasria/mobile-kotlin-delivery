package com.ea.eaapp.features.order.presentation.composable.item

import androidx.compose.foundation.layout.*
import androidx.compose.material.Icon
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import com.ea.eaapp.R
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize
import com.ea.eaapp.core.theme.colorGolden

@Composable
fun ReviewRatingItem(
    title: String,
    rate: String,
    body: String,
) {
    Column {
        Row(
            Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.Start
        ) {
            Text(text = title, color = MaterialTheme.colors.primary)
            Spacer(modifier = Modifier.padding(AppMargin.dim4))

            Icon(
                painter = painterResource(id = R.drawable.ic_star),
                contentDescription = "Star",
                tint = colorGolden,
                modifier = Modifier.size(AppSize.size15)
            )
            Spacer(modifier = Modifier.padding(AppMargin.dim2))
            Text(
                text = rate,
                color = MaterialTheme.colors.onBackground
            )
        }
        Text(
            text = body,
            style = MaterialTheme.typography.h1,
            color = MaterialTheme.colors.onBackground
        )

    }
}
