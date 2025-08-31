package com.ea.eaapp.features.home.presentation.component.item

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import coil.compose.AsyncImage
import com.ea.eaapp.core.theme.AppCornerShape
import com.ea.eaapp.core.theme.AppElevation
import com.ea.eaapp.core.theme.AppMargin

@Composable
fun ItemCardService(
    modifier: Modifier,
    image: String,
    name: String
) {
    Card(
        modifier = modifier,
        elevation = AppElevation.elevation8,
        shape = RoundedCornerShape(AppCornerShape.corner8),
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
        ) {
            AsyncImage(
                model = image,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.FillBounds,
                contentDescription = ""
            )
            Text(
                text = name,
                style = MaterialTheme.typography.h1,
                color = Color.White,
                overflow = TextOverflow.Ellipsis,
                maxLines = 1,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(AppMargin.dim12)
            )
        }
    }
}