package com.ea.eaapp.features.profile.presentation.setting.select_langauge.view

import android.app.Activity
import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.window.Dialog
import androidx.hilt.navigation.compose.hiltViewModel
import com.ea.eaapp.R
import com.ea.eaapp.core.app.AppPreferences
import com.ea.eaapp.core.app.Constants
import com.ea.eaapp.core.theme.AppCornerShape
import com.ea.eaapp.core.theme.AppElevation
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.features.profile.presentation.component.item.ItemSelectRadioButton
import com.ea.eaapp.features.profile.presentation.setting.select_langauge.viewmodel.SelectLanguageEvent
import com.ea.eaapp.features.profile.presentation.setting.select_langauge.viewmodel.SelectLanguageViewModel

@Composable
fun SelectLanguageDialog(
    viewModel: SelectLanguageViewModel = hiltViewModel(),
    setShowDialog: (Boolean) -> Unit,
    returnValue: (Boolean) -> Unit,
) {
    val context = LocalContext.current
    Dialog(
        onDismissRequest = { setShowDialog(false) },
    ) {
        Card(
            modifier = Modifier
                .wrapContentHeight()
                .fillMaxWidth(),
            elevation = AppElevation.elevation8,
            backgroundColor = MaterialTheme.colors.surface,
            shape = RoundedCornerShape(AppCornerShape.corner8)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth()
            ) {
                Spacer(modifier = Modifier.padding(AppMargin.dim8))
                ItemSelectRadioButton(
                    title = stringResource(id = R.string.strDeviceLanguage),
                    onClick = {
                        if (!viewModel.formState.isDefaultLanguage) {
                            viewModel.onEvent(SelectLanguageEvent.DefaultLanguageSelect)
                            changeLanguage(context, Constants.DEFAULT_SYSTEM_LOCALE_LANG)
                            setShowDialog(false)
                        }
                    },
                    isSelect = viewModel.formState.isDefaultLanguage
                )
                ItemSelectRadioButton(
                    title = stringResource(id = R.string.strArabic),
                    onClick = {
                        if (!viewModel.formState.isArabicLanguage) {
                            viewModel.onEvent(SelectLanguageEvent.ArabicLanguageSelect)
                            changeLanguage(context, Constants.ARABIC_LOCALE_LANG)
                            setShowDialog(false)
                        }
                    },
                    isSelect = viewModel.formState.isArabicLanguage
                )
                ItemSelectRadioButton(
                    title = stringResource(id = R.string.strEnglish),
                    onClick = {
                        if (!viewModel.formState.isEnglishLanguage) {
                            viewModel.onEvent(SelectLanguageEvent.EnglishLanguageSelect)
                            changeLanguage(context, Constants.ENGLISH_LOCALE_LANG)
                            setShowDialog(false)
                        }
                    },
                    isSelect = viewModel.formState.isEnglishLanguage
                )
                Spacer(modifier = Modifier.padding(AppMargin.dim8))
            }
        }

    }
}

private fun changeLanguage(context: Context, appLang: String) {
    AppPreferences.setLocale(appLang)
    (context as Activity).recreate()
}