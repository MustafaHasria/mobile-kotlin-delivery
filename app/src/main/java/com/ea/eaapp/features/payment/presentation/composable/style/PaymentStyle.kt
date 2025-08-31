package com.ea.eaapp.features.payment.presentation.composable.style

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import com.ea.eaapp.core.theme.AppText
import com.ea.eaapp.core.theme.fontPoppins

//region Choose Payment

val textStyleChoosePaymentSubtitle = TextStyle(
    fontWeight = FontWeight.W500,
    fontSize = AppText.dim12,
    fontFamily = fontPoppins,
)

val textStyleChoosePaymentItemName = TextStyle(
    fontWeight = FontWeight.W600,
    fontSize = AppText.dim11,
    fontFamily = fontPoppins,
)

val textStyleChoosePaymentValuesName = TextStyle(
    fontWeight = FontWeight.W600,
    fontSize = AppText.dim13,
    fontFamily = fontPoppins,
)

val textStyleChoosePaymentValuesPrice = TextStyle(
    fontWeight = FontWeight.W600,
    fontSize = AppText.dim12,
    fontFamily = fontPoppins,
)

val textStyleChoosePaymentValuesPlaceholder = TextStyle(
    fontWeight = FontWeight.W500,
    fontSize = AppText.dim8,
    fontFamily = fontPoppins,
)

//endregion

//region Add Payment Method

val textStyleAddPaymentExplain = TextStyle(
    fontWeight = FontWeight.W400,
    fontSize = AppText.dim16,
    fontFamily = fontPoppins
)

val textStyleAddPaymentSaveForNextPayment = TextStyle(
    fontWeight = FontWeight.W500,
    fontSize = AppText.dim12,
    fontFamily = fontPoppins
)

//endregion
