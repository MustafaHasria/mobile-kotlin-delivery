package com.ea.eaapp.features.markets.presentation.composable.style

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import com.ea.eaapp.core.theme.AppText
import com.ea.eaapp.core.theme.fontPoppins

val textStyleMarketDetailsTitle = TextStyle(
    fontWeight = FontWeight.W800,
    fontSize = AppText.dim18,
    fontFamily = fontPoppins,
    fontStyle = FontStyle.Normal,
)


val textStyleMarketDetailsInfo = TextStyle(
    fontWeight = FontWeight.W300,
    fontSize = AppText.dim13,
    fontFamily = fontPoppins,
    fontStyle = FontStyle.Normal,
)