package com.ea.eaapp.features.profile.presentation.view.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.app.AppPreferences
import com.ea.eaapp.core.app.Constants
import com.ea.eaapp.core.component.appbar.CustomAppBarSecondFigure
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppText
import com.ea.eaapp.core.theme.colorWhite
import com.ea.eaapp.core.theme.fontPoppins
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.notification.presentation.notifications.viewmodel.NotificationViewModel
import com.ea.eaapp.features.profile.presentation.component.PdfViewer

@Composable
fun TermsOfUserScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    viewModel: NotificationViewModel = hiltViewModel(),
    paddingValues: PaddingValues
) {
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))
    Content(navController, viewModel, mainViewModel, paddingValues)
}

@Composable
private fun Content(
    navController: NavController,
    viewModel: NotificationViewModel,
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues
) {
    Surface(
        color = colorWhite,
        modifier = Modifier.fillMaxSize()
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            //region AppBar

            CustomAppBarSecondFigure(
                title = stringResource(id = R.string.strTermsOfUse),
                leadingOnClick = {
                    navController.popBackStack()
                },
                trailingOnClick = {
                    navController.navigate(AppScreen.NotificationsScreen.route)
                }
            )
            //endregion

            Spacer(modifier = Modifier.padding(AppMargin.dim4))
            val url = if (AppPreferences.getLocale() == Constants.ARABIC_LOCALE_LANG)
                Constants.TERMS_FOOD_USER_AR else Constants.TERMS_FOOD_USER_EN
            PdfViewer(url = url)
        }
    }
}

@Composable
private fun ReviewTermsAndConditions() {
    Text(
        text = stringResource(id = R.string.strReviewTermsAndConditions),
        modifier = Modifier
            .fillMaxWidth()
            .padding(AppMargin.dim16),
        style = TextStyle(
            fontWeight = FontWeight.W500,
            fontSize = AppText.dim18,
            fontFamily = fontPoppins,
            fontStyle = FontStyle.Normal
        ),
        color = MaterialTheme.colors.primary,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        textAlign = TextAlign.Center
    )
}

