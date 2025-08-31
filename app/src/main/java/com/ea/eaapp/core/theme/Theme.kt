package com.ea.eaapp.core.theme

import android.annotation.SuppressLint
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material.MaterialTheme
import androidx.compose.material.darkColors
import androidx.compose.material.lightColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import com.ea.eaapp.core.app.AppPreferences
import com.ea.eaapp.core.app.Constants
import com.google.accompanist.systemuicontroller.rememberSystemUiController

enum class AppTheme {
    Light, Dark, Default
}

//val LocalAppTheme = staticCompositionLocalOfTheme > { error("No AppTheme provided") }

private val DarkColorPalette = darkColors(
    primary = colorGolden,
    primaryVariant = colorGolden,
    secondary = colorCodGray2, // AppBar && BottomNavigation && Circle Button
    secondaryVariant = colorCodGray2,
    background = colorCodGray1, //Background Screen
    surface = colorMineShaft, // BackGround Card
    error = colorRed,//todo use it
    onPrimary = colorWhite,//todo use it
    onSecondary = colorBlack,//todo use it
    onBackground = colorWhite, // Any Item White in Dark Will be Black in Light
    onSurface = colorWhite,//todo use it
    onError = colorBlack//todo use it
)

@SuppressLint("ConflictingOnColor")
private val LightColorPalette = lightColors(
    primary = colorGolden,
    primaryVariant = colorGolden,
    secondary = colorWhite, // AppBar && BottomNavigation && Circle Button
    secondaryVariant = colorWhite,
    background = colorAlabaster,//Background Screen
    surface = colorWhite,// BackGround Card
    error = colorRed, //todo use

    onPrimary = colorBlack,//todo use it
    onSecondary = colorBlack,//todo use it
    onBackground = colorBlack,// Any Item Black in Light Will be White in Dark Like item unselect bottom navigation and text
    onSurface = colorEmperor,//todo use it
    onError = colorBlack//todo use it
)

@Composable
fun EAappTheme(
    theme: AppTheme,
    isSystemInDarkTheme: Boolean = isSystemInDarkTheme(),
    isArabic: Boolean = AppPreferences.getLocale() == Constants.ARABIC_LOCALE_LANG,
    content: @Composable () -> Unit
) {
    val colors = when (theme) {
        AppTheme.Default -> {
            if (isSystemInDarkTheme) {
                DarkColorPalette
            } else {
                LightColorPalette
            }
        }

        AppTheme.Dark -> {
            DarkColorPalette
        }

        AppTheme.Light -> {
            LightColorPalette
        }
    }
    val darkIcon = if (isSystemInDarkTheme) {
        when(theme) {
            AppTheme.Default -> {
                true
            }
            AppTheme.Dark -> {
                false
            }
            AppTheme.Light -> {
                false
            }
        }
    } else {
        when(theme) {
            AppTheme.Default -> {
                true
            }
            AppTheme.Dark -> {
                false
            }
            AppTheme.Light -> {
                true
            }
        }
    }
    val typography = if (isArabic) {
        TypographyAr
    } else {
        TypographyEn
    }

    val systemUiController = rememberSystemUiController()

    SideEffect {
        // systemUiController.isSystemBarsVisible = false
        // systemUiController.isStatusBarVisible = false
        // systemUiController.isStatusBarVisible = false

        systemUiController.setStatusBarColor(
            color = Color.Transparent,
            darkIcons = darkIcon,
        )
    }

    MaterialTheme(
        colors = colors,
        typography = typography,
        shapes = Shapes,
        content = content
    )
}

