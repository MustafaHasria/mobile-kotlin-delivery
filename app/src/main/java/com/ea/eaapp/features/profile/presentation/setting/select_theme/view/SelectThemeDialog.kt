package com.ea.eaapp.features.profile.presentation.setting.select_theme.view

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
import com.ea.eaapp.core.theme.AppCornerShape
import com.ea.eaapp.core.theme.AppElevation
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppTheme
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.profile.presentation.component.item.ItemSelectRadioButton
import com.ea.eaapp.features.profile.presentation.setting.select_theme.viewmodel.SelectThemeEvent
import com.ea.eaapp.features.profile.presentation.setting.select_theme.viewmodel.SelectThemeViewModel

@Composable
fun SelectThemeDialog(
    viewModel: SelectThemeViewModel = hiltViewModel(),
    mainViewModel: MainViewModel,
    setShowDialog: (Boolean) -> Unit,
    returnValue: (AppTheme) -> Unit,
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
                    title = stringResource(id = R.string.strDefaultTheme),
                    onClick = {
                        if (mainViewModel.formState.theme != AppTheme.Default) {
                            AppPreferences.setTheme(AppTheme.Default)
                            mainViewModel.onEvent(MainEvent.ThemeChange(AppTheme.Default))
                            setShowDialog(false)
                            returnValue(AppTheme.Default)
                        }
                    },
                    isSelect = mainViewModel.formState.theme == AppTheme.Default
                )
                ItemSelectRadioButton(
                    title = stringResource(id = R.string.strLightTheme),
                    onClick = {
                        if (mainViewModel.formState.theme != AppTheme.Light) {
                            AppPreferences.setTheme(AppTheme.Light)
                            mainViewModel.onEvent(MainEvent.ThemeChange(AppTheme.Light))
                            setShowDialog(false)
                            returnValue(AppTheme.Light)
                        }
                    },
                    isSelect = mainViewModel.formState.theme == AppTheme.Light
                )
                ItemSelectRadioButton(
                    title = stringResource(id = R.string.strDarkTheme),
                    onClick = {
                        if (!viewModel.formState.isDarkTheme) {
                            AppPreferences.setTheme(AppTheme.Dark)
                            mainViewModel.onEvent(MainEvent.ThemeChange(AppTheme.Dark))
                            setShowDialog(false)
                            returnValue(AppTheme.Dark)
                        }
                    },
                    isSelect = mainViewModel.formState.theme == AppTheme.Dark
                )
                Spacer(modifier = Modifier.padding(AppMargin.dim8))
            }
        }
    }
}