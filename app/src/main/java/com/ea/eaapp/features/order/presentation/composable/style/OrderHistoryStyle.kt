package com.ea.eaapp.features.order.presentation.composable.style

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import com.ea.eaapp.core.theme.AppText
import com.ea.eaapp.core.theme.fontPoppins

val textStyleOrderHistoryTextAppBar = TextStyle(
    fontWeight = FontWeight.W700,
    fontSize = AppText.dim15,
    fontFamily = fontPoppins,
    fontStyle = FontStyle.Normal
)

val textStyleOnProgressButton = TextStyle(
    fontWeight = FontWeight.W600,
    fontSize = AppText.dim13,
    fontFamily = fontPoppins,
    fontStyle = FontStyle.Normal,
)
//endregion