package com.ea.eaapp.features.notification.presentation.composable.style

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import com.ea.eaapp.core.theme.AppText
import com.ea.eaapp.core.theme.fontPoppins


val textStyleNotificationTitle = TextStyle(
    fontWeight = FontWeight.W500,
    fontSize = AppText.dim14,
    fontFamily = fontPoppins,
)

val textStyleNotificationExplain = TextStyle(
    fontWeight = FontWeight.W400,
    fontSize = AppText.dim12,
    fontFamily = fontPoppins,
)