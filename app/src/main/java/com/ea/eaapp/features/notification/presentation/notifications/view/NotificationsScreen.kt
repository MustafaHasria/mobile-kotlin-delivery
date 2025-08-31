package com.ea.eaapp.features.notification.presentation.notifications.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.component.appbar.CustomAppBarSecondFigure
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize
import com.ea.eaapp.core.theme.colorSilver
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.notification.presentation.composable.style.textStyleNotificationExplain
import com.ea.eaapp.features.notification.presentation.composable.style.textStyleNotificationTitle
import com.ea.eaapp.features.notification.presentation.notifications.viewmodel.NotificationViewModel

@Composable
fun NotificationsScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    viewModel: NotificationViewModel = hiltViewModel(),
    paddingValues: PaddingValues
) {
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))
    Content(navController, viewModel, paddingValues)
}

@Composable
private fun Content(
    navController: NavController,
    viewModel: NotificationViewModel,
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
            horizontalAlignment = Alignment.Start
        ) {
            CustomAppBarSecondFigure(
                title = stringResource(id = R.string.strNotifications),
                trailingIconPainter = painterResource(id = R.drawable.ic_filled_notification),
                trailingColor = MaterialTheme.colors.primary,
                leadingOnClick = {
                    navController.popBackStack()
                },
                trailingOnClick = {}
            )
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
            ) {
                Spacer(modifier = Modifier.padding(AppMargin.dim8))
                ItemNotification()
                ItemNotification()
                ItemNotification()
                ItemNotification()
                Spacer(modifier = Modifier.padding(paddingValues))
            }

        }
    }
}

@Composable
private fun ItemNotification() {
    Column {
        Card(
            modifier = Modifier.fillMaxWidth(),
            backgroundColor = MaterialTheme.colors.surface
        ) {
            Row(
                modifier = Modifier.padding(AppMargin.dim16)
            ) {
                Box(
                    modifier = Modifier
                        .size(AppSize.size35)
                        .background(shape = CircleShape, color = Color(0XFFF5F5F5))
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_warning),
                        contentDescription = "",
                        tint = MaterialTheme.colors.primary,
                        modifier = Modifier
                            .size(AppSize.size20)
                            .align(Alignment.Center)
                    )
                }
                Spacer(modifier = Modifier.padding(AppMargin.dim8))
                Column(modifier = Modifier.weight(1.0f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Mohammad Joumani",
                            style = textStyleNotificationTitle,
                            color = MaterialTheme.colors.onSurface,
                            modifier = Modifier.weight(1.0f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "05:55 AM",
                            style = textStyleNotificationExplain,
                            color = MaterialTheme.colors.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    Text(
                        text = "Lorem Ipsum is simply dummy text of the printing and typesetting industry printing and .",
                        color = colorSilver,
                        style = textStyleNotificationExplain,
                        modifier = Modifier.fillMaxWidth(),
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
        Spacer(modifier = Modifier.padding(1.dp))
    }
}