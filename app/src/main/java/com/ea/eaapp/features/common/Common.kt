package com.ea.eaapp.features.common

import android.content.Context
import android.net.Uri
import android.provider.OpenableColumns
import com.ea.eaapp.core.app.Constants.ENGLISH_LOCALE_LANG
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.*

object Common {

    fun getCurrentStateTime(): String {
        val calendar = Calendar.getInstance()
        //val pattern = "dd/MM/yyyy HH:mm:ss"
//        val pattern = "dd/MM/yyyy HH:mm"
        // PM / AM
        val pattern = "a"
        val simpleDateFormat = SimpleDateFormat(pattern, Locale(ENGLISH_LOCALE_LANG))
        return simpleDateFormat.format(calendar.time)
    }
}