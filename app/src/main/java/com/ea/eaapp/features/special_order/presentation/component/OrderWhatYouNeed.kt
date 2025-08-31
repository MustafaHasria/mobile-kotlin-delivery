package com.ea.eaapp.features.special_order.presentation.component

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.Icon
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import coil.compose.AsyncImage
import com.ea.eaapp.R
import com.ea.eaapp.core.theme.AppCornerShape
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize
import com.ea.eaapp.core.theme.colorSilver

@Composable
fun OrderWhatYouNeed() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = AppMargin.dim16),
        shape = RoundedCornerShape(AppCornerShape.corner16),
        backgroundColor = MaterialTheme.colors.surface
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppMargin.dim12)
        ) {
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .size(AppSize.size75)
            ) {
                AsyncImage(
                    model = "",
                    contentScale = ContentScale.Crop,
                    contentDescription = "",
                    modifier = Modifier.fillMaxSize()
                )
            }
            Spacer(modifier = Modifier.padding(AppMargin.dim6))
            Column(modifier = Modifier.weight(1.0f)) {
                Text(
                    text = "Order What You Need",
                    style = MaterialTheme.typography.h1,
                    color = MaterialTheme.colors.primary,
                    modifier = Modifier.fillMaxWidth(),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.padding(AppMargin.dim4))
                Text(
                    text = "#023564",
                    style = MaterialTheme.typography.h2,
                    color = colorSilver,
                    modifier = Modifier.fillMaxWidth(),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.padding(AppMargin.dim4))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_qr_code),
                        contentDescription = null,
                        modifier = Modifier.size(AppSize.size15),
                        tint = MaterialTheme.colors.primary
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim2))
                    Text(
                        text = "Cash",
                        style = MaterialTheme.typography.h2,
                        color = MaterialTheme.colors.onBackground,
                        modifier = Modifier.fillMaxWidth(),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

