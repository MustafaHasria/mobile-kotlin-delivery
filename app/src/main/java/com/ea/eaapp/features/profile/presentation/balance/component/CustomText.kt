package com.ea.eaapp.features.profile.presentation.balance.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.ea.eaapp.core.theme.*


@Composable
fun CustomText(
    text : String = "Balance"
){
    Card(
        shape = RoundedCornerShape(AppCornerShape.corner8),
        backgroundColor = MaterialTheme.colors.surface,
        modifier = Modifier
            .fillMaxWidth()
            .height(AppSize.size50)
            .clip(RoundedCornerShape(AppCornerShape.corner8))
            .padding(start = AppMargin.dim4, end = AppMargin.dim16)
            .border(
                width = 1.dp,
                shape = RoundedCornerShape(AppCornerShape.corner8),
                color = MaterialTheme.colors.primary.copy(alpha = 0.3f)
            )
            .fillMaxSize()
            .background(
                shape = RoundedCornerShape(AppCornerShape.corner8),
                color = MaterialTheme.colors.surface
            )
    ) {
        Column(modifier = Modifier.padding(start = AppMargin.dim16),
            verticalArrangement = Arrangement.Center
        ) {


            Text(
                text = text,

                color = colorSilver,
                fontWeight = FontWeight.W600,
                fontSize = AppText.dim11,
                fontFamily = fontPoppins,
                fontStyle = FontStyle.Normal,
                textAlign = TextAlign.Center
            )
        }
    }
}