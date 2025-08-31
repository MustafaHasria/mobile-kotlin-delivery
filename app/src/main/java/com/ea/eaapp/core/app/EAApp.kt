package com.ea.eaapp.core.app

import android.app.Application
import dagger.hilt.android.HiltAndroidApp
import io.paperdb.Paper

@HiltAndroidApp
class EAApp : Application() {

    override fun onCreate() {
        super.onCreate()
        Paper.init(this)
//        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
//        delegate.applyDayNight()
    }
}

//0 -> {
//    AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
//    delegate.applyDayNight()
//}
//1 -> {
//    AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
//    delegate.applyDayNight()
//}
//2 -> {
//    AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM)
//    delegate.applyDayNight()
//}