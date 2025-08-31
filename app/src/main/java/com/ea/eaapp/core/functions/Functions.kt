package com.ea.eaapp.core.functions

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.util.Patterns
import android.view.inputmethod.InputMethodManager
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.app.AppPreferences
import com.ea.eaapp.core.app.Constants
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.features.main.MainViewModel
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.toRequestBody


// this fun use for check if value is number
fun isNumber(value: String): Boolean {
    return value.isEmpty() || Regex("^\\d+\$").matches(value)
}

fun isEmailValid(email: String): Boolean {
    return Patterns.EMAIL_ADDRESS.matcher(email).matches()
}

//fun isNameValid(name: String): Boolean {
//    return Regex("^[A-Za-z](.*)(.{1,})(\\.)(.{1,})").matches(name)
//}

fun isPasswordValid(password: String): Boolean {
    return password.any { it.isDigit() } &&
            password.any { it.isLetter() }
}

fun shareWith(context: Context, message: String) {
    try {
        val shareIntent = Intent(Intent.ACTION_SEND)
        shareIntent.type = "text/plain"
        shareIntent.putExtra(Intent.EXTRA_SUBJECT, context.getString(R.string.app_name))
        val shareMessage = "\n$message\n\n"
        shareIntent.putExtra(Intent.EXTRA_TEXT, shareMessage)
        context.startActivity(
            Intent.createChooser(
                shareIntent,
                context.getString(R.string.strShare)
            )
        )
    } catch (e: Exception) {
        //e.toString();
    }
}

//fun backToHome(navController: NavController, mainViewModel: MainViewModel) {
//    navController.navigate(AppScreen.HomeScreen.route)
//    mainViewModel.currentIndexBottomNavigation.value = 0
//}

fun hideKeyboard(context: Context) {
    val imm = context.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
    val view = (context as Activity).currentFocus
    if (view != null) {
        imm.hideSoftInputFromWindow(view.windowToken, InputMethodManager.HIDE_NOT_ALWAYS)
    }
}

fun Modifier.routate(
    isBackButton: Boolean
): Modifier =
    if (
        isBackButton &&
        AppPreferences.getLocale() == Constants.ARABIC_LOCALE_LANG
    ) {
        graphicsLayer { rotationZ = 180f }
    } else this

fun String?.orEmpty(): String {
    return this ?: Constants.EMPTY
}

fun Int?.orZero(): Int {
    return this ?: Constants.ZERO
}

fun Double?.orZero(): Double {
    return this ?: Constants.ZERO1
}

fun String.createPartFromString(): RequestBody {
    return this.toRequestBody("text/plain".toMediaTypeOrNull())
}

fun String.getCurrentDate(): String {
    return this.split("T")[0]
}

fun String.getCurrentWorkTime(): String {
    val x = this.split(":")[0]
    val state = if (x.toInt() < 12) "AM" else "PM"
    return "$x $state"
}

//fun isEmailValid(email: String): Boolean { //todo this fun
//    return Regex("^[A-Za-z](.*)([@]{1})(.{1,})(\\.)(.{1,})").matches(email)
//}


//fun isEmailValid2(email: String): Boolean {
//    return Regex("^[a-zA-Z0-9.a-zA-Z0-9.!#$%&'*+-/=?^_`{|}~]+@[a-zA-Z0-9]+\\.[a-zA-Z]+")
//        .matches(email)
//}