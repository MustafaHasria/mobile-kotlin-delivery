package com.ea.eaapp.features.profile.presentation.view.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Icon
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.component.appbar.CustomAppBarSecondFigure
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.notification.presentation.notifications.viewmodel.NotificationViewModel

@Composable
fun RateAppScreen(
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
                title = stringResource(id = R.string.strRateApp),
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

                //region Card Image


                //endregion

                //region RatingBar

                RatingBar()

                //endregion
            }

        }
    }
}

@Composable
private fun RatingBar() {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            painter = painterResource(id = R.drawable.ic_star),
            contentDescription = null,
            modifier = Modifier.size(AppSize.size25)
        )
        Icon(
            painter = painterResource(id = R.drawable.ic_star),
            contentDescription = null,
            modifier = Modifier.size(AppSize.size25)
        )
        Icon(
            painter = painterResource(id = R.drawable.ic_star),
            contentDescription = null,
            modifier = Modifier.size(AppSize.size25)
        )
        Icon(
            painter = painterResource(id = R.drawable.ic_star),
            contentDescription = null,
            modifier = Modifier.size(AppSize.size25)
        )
        Icon(
            painter = painterResource(id = R.drawable.ic_empty_star),
            contentDescription = null,
            modifier = Modifier.size(AppSize.size25)
        )

    }
}


