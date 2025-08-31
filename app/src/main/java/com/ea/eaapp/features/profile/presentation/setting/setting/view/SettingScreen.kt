package com.ea.eaapp.features.profile.presentation.setting.setting.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.app.AppPreferences
import com.ea.eaapp.core.app.Constants
import com.ea.eaapp.core.component.appbar.CustomAppBarSecondFigure
import com.ea.eaapp.features.profile.presentation.component.item.ItemOption
import com.ea.eaapp.core.functions.routate
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.*
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.profile.presentation.setting.select_langauge.view.SelectLanguageDialog
import com.ea.eaapp.features.profile.presentation.setting.select_theme.view.SelectThemeDialog
import com.ea.eaapp.features.profile.presentation.setting.setting.viewModel.SettingEvent
import com.ea.eaapp.features.profile.presentation.setting.setting.viewModel.SettingViewModel

@Composable
fun SettingScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    viewModel: SettingViewModel = hiltViewModel(),
    paddingValues: PaddingValues
) {
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))
    Content(navController, viewModel, mainViewModel, paddingValues)
}

@Composable
private fun Content(
    navController: NavController,
    viewModel: SettingViewModel,
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues
) {
    var theme by remember {
        mutableStateOf(AppPreferences.getTheme())
    }
    if (viewModel.formState.isOpenLanguageDialog) {
        SelectLanguageDialog(
            setShowDialog = { viewModel.onEvent(SettingEvent.OpenLanguageDialogChanged(it)) }) {
        }
    }
    if (viewModel.formState.isOpenThemeDialog) {
        SelectThemeDialog(
            mainViewModel = mainViewModel,
            setShowDialog = { viewModel.onEvent(SettingEvent.OpenThemeDialogChanged(it)) },
            returnValue = {
                theme = it
            }
        )
    }

    Surface(
        color = MaterialTheme.colors.background,
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize(),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            //region AppBar

            CustomAppBarSecondFigure(
                title = stringResource(id = R.string.strSetting),
                leadingOnClick = {
                    navController.popBackStack()
                },
                trailingOnClick = {
                    navController.navigate(AppScreen.NotificationsScreen.route)
                }
            )
            //endregion

            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally

            ) {
                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                ItemOption(
                    painter = painterResource(id = R.drawable.ic_edit_notification),
                    text = stringResource(id = R.string.strNotificationsTone),
                    onClick = {
                        navController.navigate(AppScreen.NotificationToneScreen.route)
                    }
                )

                ItemLanguage(
                    painter = painterResource(id = R.drawable.ic_language),
                    title = stringResource(id = R.string.strLanguage),
                    desc = when (AppPreferences.getSelectedLanguage()) {
                        Constants.DEFAULT_SYSTEM_LOCALE_LANG -> {
                            stringResource(id = R.string.strDeviceLanguage)
                        }
                        Constants.ARABIC_LOCALE_LANG -> {
                            stringResource(id = R.string.strArabic)
                        }
                        Constants.ENGLISH_LOCALE_LANG -> {
                            stringResource(id = R.string.strEnglish)
                        }
                        else -> {
                            ""
                        }
                    },
                    onClick = {
                        viewModel.onEvent(SettingEvent.OpenLanguageDialogChanged(true))
                    }
                )

                ItemLanguage(
                    painter = painterResource(id = R.drawable.ic_theme),
                    title = stringResource(id = R.string.strTheme),
                    desc = when (theme) {
                        AppTheme.Default -> {
                            stringResource(id = R.string.strDefaultTheme)
                        }
                        AppTheme.Light -> {
                            stringResource(id = R.string.strLightTheme)
                        }
                        AppTheme.Dark -> {
                            stringResource(id = R.string.strDarkTheme)
                        }
                    },
                    onClick = {
                        viewModel.onEvent(SettingEvent.OpenThemeDialogChanged(true))
                    },
                )
            }

        }
    }
}

@Composable
private fun ItemLanguage(
    painter: Painter,
    title: String,
    desc: String,
    onClick: () -> Unit,
) {
    Column(
        modifier = Modifier.clickable {
            onClick()
        }
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = AppMargin.dim16)
                .padding(vertical = AppMargin.dim4),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painter,
                contentDescription = "",
                tint = MaterialTheme.colors.primary,
                modifier = Modifier.size(AppSize.size25)
            )
            Spacer(modifier = Modifier.padding(AppMargin.dim4))
            Text(
                text = title,
                modifier = Modifier
                    .padding(vertical = AppMargin.dim8),
                color = MaterialTheme.colors.onBackground,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                style = MaterialTheme.typography.subtitle2,
            )
            Spacer(modifier = Modifier.padding(AppMargin.dim2))
            Text(
                text = desc,
                modifier = Modifier.padding(vertical = AppMargin.dim8),
                color = colorSilver,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                style = MaterialTheme.typography.subtitle2,
            )
            Spacer(modifier = Modifier.weight(1.0f))
            Icon(
                painter = painterResource(id = R.drawable.ic_left_arrow),
                contentDescription = "",
                tint = MaterialTheme.colors.primary,
                modifier = Modifier
                    .routate(isBackButton = true)
                    .size(AppSize.size15)
            )
        }
    }
}


@Composable
private fun ItemTheme(
    painter: Painter,
    title: String,
    desc: String,
    onClick: () -> Unit,
    viewModel: SettingViewModel
) {
    Column(
        modifier = Modifier.clickable {
            onClick()
        }
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = AppMargin.dim16)
                .padding(vertical = AppMargin.dim4),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painter,
                contentDescription = "",
                tint = MaterialTheme.colors.primary,
                modifier = Modifier.size(AppSize.size25)
            )
            Spacer(modifier = Modifier.padding(AppMargin.dim4))
            Text(
                text = title,
                modifier = Modifier
                    .padding(vertical = AppMargin.dim8),
                color = MaterialTheme.colors.onBackground,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                style = MaterialTheme.typography.subtitle2,
            )
            Spacer(modifier = Modifier.padding(AppMargin.dim2))
            Text(
                text = desc,
                modifier = Modifier.padding(vertical = AppMargin.dim8),
                color = colorSilver,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                style = MaterialTheme.typography.subtitle2,
            )
            Spacer(modifier = Modifier.weight(1.0f))
            Switch(
                checked = true,
                onCheckedChange = {
//                    viewModel.isChecked.value = it
                },
                colors = SwitchDefaults.colors(
                    checkedThumbColor = MaterialTheme.colors.primary,
                    uncheckedThumbColor = colorSilver,
                    checkedTrackColor = MaterialTheme.colors.primary.copy(alpha = 0.3f),
                    uncheckedTrackColor = colorSilver
                )
            )
        }
    }
}