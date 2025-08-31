package com.ea.eaapp.core.app

import android.app.LocaleManager
import android.content.Context
import android.os.Build
import android.os.LocaleList
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import java.util.*

enum class AppLanguage {
    Default, English, Arabic
}

fun Context.changeLanguage(language: String ) {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        this.getSystemService(
            LocaleManager::class.java
        ).applicationLocales = LocaleList(Locale.forLanguageTag(language))
    } else {
        AppCompatDelegate.setApplicationLocales(
            LocaleListCompat.forLanguageTags(language)
        )
    }
}
