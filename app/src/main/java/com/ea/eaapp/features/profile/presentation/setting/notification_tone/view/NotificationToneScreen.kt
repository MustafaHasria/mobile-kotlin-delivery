package com.ea.eaapp.features.profile.presentation.view.screen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.component.appbar.CustomAppBarSecondFigure
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.AppCornerShape
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.notification.presentation.notifications.viewmodel.NotificationViewModel

@Composable
fun NotificationToneScreen(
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
                title = stringResource(id = R.string.strNotificationTone),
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

                //region Notification Tone

                ItemNotificationTone(true)
                ItemNotificationTone()
                ItemNotificationTone()
                ItemNotificationTone()

                //endregion
            }

        }
    }
}

@Composable
private fun ItemNotificationTone(isChecked: Boolean = false) {
    Card(
        modifier = Modifier
            .padding(horizontal = AppMargin.dim16)
            .padding(bottom = AppMargin.dim8)
            .clip(RoundedCornerShape(AppCornerShape.corner8))
            .clickable { },
        backgroundColor = MaterialTheme.colors.surface,
        shape = RoundedCornerShape(AppCornerShape.corner8),
        border = if (isChecked) BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colors.primary
        ) else null
    ) {
        Column(modifier = Modifier.padding(horizontal = AppMargin.dim8)) {
            if (isChecked) {
                Text(
                    text = stringResource(id = R.string.strNotificationTone),
                    style = MaterialTheme.typography.h1,
                    fontWeight = FontWeight.W500,
                    color = MaterialTheme.colors.primary,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = AppMargin.dim8),
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1
                )
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "Tone 1",
                    style = MaterialTheme.typography.h2,
                    fontWeight = FontWeight.W500, color = MaterialTheme.colors.onBackground,
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1,
                    modifier = Modifier.padding(vertical = AppMargin.dim16)
                )
                Spacer(modifier = Modifier.weight(1.0f))
                if (isChecked) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_check),
                        contentDescription = "Pen",
                        tint = MaterialTheme.colors.primary,
                        modifier = Modifier
                            .size(AppSize.size15)
                    )
                }
            }
        }
    }
}