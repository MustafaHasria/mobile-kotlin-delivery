package com.ea.eaapp.core.theme

import androidx.compose.material.Typography
import androidx.compose.ui.text.PlatformParagraphStyle
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextAlign
import com.ea.eaapp.R

// Set of Material typography styles to start with
val fontPoppins = FontFamily(Font(R.font.poppins_regular))
val fontCairo = FontFamily(Font(R.font.cairo_regular))
val TypographyEn = Typography(

    //Item Card && List Title
    h1 = TextStyle(
        fontWeight = FontWeight.W900,
        fontSize = AppText.dim14,
        fontFamily = fontPoppins,
        fontStyle = FontStyle.Normal,
        platformStyle = PlatformTextStyle(
            includeFontPadding = false
        )
    ),
    // Item Card && List Info
    h2 = TextStyle(
        fontWeight = FontWeight.W700,
        fontSize = AppText.dim12,
        fontFamily = fontPoppins,
        fontStyle = FontStyle.Normal,
        platformStyle = PlatformTextStyle(
            includeFontPadding = false
        )
    ),

    //todo use
    h3 = TextStyle(
        fontWeight = FontWeight.W600,
        fontSize = AppText.dim16,
        fontFamily = fontPoppins,
        fontStyle = FontStyle.Normal,
        platformStyle = PlatformTextStyle(
            includeFontPadding = false
        )
    ),
    //todo use
    h4 = TextStyle(
        fontWeight = FontWeight.W600,
        fontSize = AppText.dim16,
        fontFamily = fontPoppins,
        fontStyle = FontStyle.Normal,
        platformStyle = PlatformTextStyle(
            includeFontPadding = false
        )
    ),
    //todo use
    h5 = TextStyle(
        fontWeight = FontWeight.W600,
        fontSize = AppText.dim16,
        fontFamily = fontPoppins,
        fontStyle = FontStyle.Normal,
        platformStyle = PlatformTextStyle(
            includeFontPadding = false
        )
    ),
    //todo use
    h6 = TextStyle(
        fontWeight = FontWeight.W600,
        fontSize = AppText.dim16,
        fontFamily = fontPoppins,
        fontStyle = FontStyle.Normal,
        platformStyle = PlatformTextStyle(
            includeFontPadding = false
        )
    ),

    //Screen Title
    subtitle1 = TextStyle(
        fontWeight = FontWeight.W600,
        fontSize = AppText.dim16,
        fontFamily = fontPoppins,
        fontStyle = FontStyle.Normal,
        platformStyle = PlatformTextStyle(
            includeFontPadding = false
        )
    ),
    //Subtitle Screen
    subtitle2 = TextStyle(
        fontWeight = FontWeight.W500,
        fontSize = AppText.dim14,
        fontFamily = fontPoppins,
        fontStyle = FontStyle.Normal,
        platformStyle = PlatformTextStyle(
            includeFontPadding = false
        )
    ),

    //Sub Of Subtitle Screen
    body1 = TextStyle(
        fontWeight = FontWeight.W400,
        fontSize = AppText.dim12,
        fontFamily = fontPoppins,
        fontStyle = FontStyle.Normal,
        platformStyle = PlatformTextStyle(
            includeFontPadding = false
        )
    ),
    // Text Field
    body2 = TextStyle(
        fontWeight = FontWeight.W400,
        fontSize = AppText.dim12,
        fontFamily = fontPoppins,
        fontStyle = FontStyle.Normal,
        platformStyle = PlatformTextStyle(
            includeFontPadding = false
        )
    ),

    //Large Button
    button = TextStyle(
        fontWeight = FontWeight.W500,
        fontSize = AppText.dim14,
        fontFamily = fontPoppins,
        fontStyle = FontStyle.Normal,
        platformStyle = PlatformTextStyle(
            includeFontPadding = false
        )
    ),

    //Small Button
    caption = TextStyle(
        fontWeight = FontWeight.W400,
        fontSize = AppText.dim12,
        fontFamily = fontPoppins,
        fontStyle = FontStyle.Normal,
        platformStyle = PlatformTextStyle(
            includeFontPadding = false
        )
    ),

    //Navigation Name
    overline = TextStyle(
        fontWeight = FontWeight.W500,
        fontSize = AppText.dim10,
        fontFamily = fontPoppins,
        fontStyle = FontStyle.Normal,
        platformStyle = PlatformTextStyle(
            includeFontPadding = false
        )
    ),
)

val TypographyAr = Typography(

    //Item Card && List Title
    h1 = TextStyle(
        fontWeight = FontWeight.W900,
        fontSize = AppText.dim14,
        fontFamily = fontCairo,
        fontStyle = FontStyle.Normal,
        platformStyle = PlatformTextStyle(
            includeFontPadding = true
        )
    ),
    // Item Card && List Info
    h2 = TextStyle(
        fontWeight = FontWeight.W700,
        fontSize = AppText.dim12,
        fontFamily = fontCairo,
        fontStyle = FontStyle.Normal,
        platformStyle = PlatformTextStyle(
            includeFontPadding = true
        )
    ),

    //todo use
    h3 = TextStyle(
        fontWeight = FontWeight.W600,
        fontSize = AppText.dim16,
        fontFamily = fontCairo,
        fontStyle = FontStyle.Normal,
        platformStyle = PlatformTextStyle(
            includeFontPadding = false
        )
    ),
    //todo use
    h4 = TextStyle(
        fontWeight = FontWeight.W600,
        fontSize = AppText.dim16,
        fontFamily = fontCairo,
        fontStyle = FontStyle.Normal,
        platformStyle = PlatformTextStyle(
            includeFontPadding = false
        )
    ),
    //todo use
    h5 = TextStyle(
        fontWeight = FontWeight.W600,
        fontSize = AppText.dim16,
        fontFamily = fontCairo,
        fontStyle = FontStyle.Normal,
        platformStyle = PlatformTextStyle(
            includeFontPadding = false
        )
    ),
    //todo use
    h6 = TextStyle(
        fontWeight = FontWeight.W600,
        fontSize = AppText.dim16,
        fontFamily = fontCairo,
        fontStyle = FontStyle.Normal,
        platformStyle = PlatformTextStyle(
            includeFontPadding = false
        )
    ),

    //Screen Title
    subtitle1 = TextStyle(
        fontWeight = FontWeight.W600,
        fontSize = AppText.dim16,
        fontFamily = fontCairo,
        fontStyle = FontStyle.Normal,
        platformStyle = PlatformTextStyle(
            includeFontPadding = false
        )
    ),
    //Subtitle Screen
    subtitle2 = TextStyle(
        fontWeight = FontWeight.W500,
        fontSize = AppText.dim14,
        fontFamily = fontCairo,
        fontStyle = FontStyle.Normal,
        platformStyle = PlatformTextStyle(
            includeFontPadding = false
        )
    ),

    //Sub Of Subtitle Screen
    body1 = TextStyle(
        fontWeight = FontWeight.W400,
        fontSize = AppText.dim12,
        fontFamily = fontCairo,
        fontStyle = FontStyle.Normal,
        platformStyle = PlatformTextStyle(
            includeFontPadding = false
        )
    ),
    // Text Field
    body2 = TextStyle(
        fontWeight = FontWeight.W400,
        fontSize = AppText.dim12,
        fontFamily = fontCairo,
        fontStyle = FontStyle.Normal,
        platformStyle = PlatformTextStyle(
            includeFontPadding = false
        )
    ),

    //Large Button
    button = TextStyle(
        fontWeight = FontWeight.W500,
        fontSize = AppText.dim14,
        fontFamily = fontCairo,
        fontStyle = FontStyle.Normal,
        platformStyle = PlatformTextStyle(
            includeFontPadding = false
        )
    ),

    //Small Button
    caption = TextStyle(
        fontWeight = FontWeight.W400,
        fontSize = AppText.dim12,
        fontFamily = fontCairo,
        fontStyle = FontStyle.Normal,
        platformStyle = PlatformTextStyle(
            includeFontPadding = false
        )
    ),

    //Navigation Name
    overline = TextStyle(
        fontWeight = FontWeight.W500,
        fontSize = AppText.dim10,
        fontFamily = fontCairo,
        fontStyle = FontStyle.Normal,
        platformStyle = PlatformTextStyle(
            includeFontPadding = false,

        )
    ),
)
