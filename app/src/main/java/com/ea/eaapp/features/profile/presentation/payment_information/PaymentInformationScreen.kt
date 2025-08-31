package com.ea.eaapp.features.profile.presentation.view.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.component.appbar.CustomAppBarSecondFigure
import com.ea.eaapp.core.component.button.withtext.CustomButtonWithEndText
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize
import com.ea.eaapp.core.theme.colorSilver
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.notification.presentation.notifications.viewmodel.NotificationViewModel

@Composable
fun PaymentInformationScreen(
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
                title = stringResource(id = R.string.strPaymentInformation),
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

                ItemPaymentInformation()
                ItemPaymentInformation()
                ItemPaymentInformation()
                ItemPaymentInformation()
                ItemPaymentInformation()

                CustomButtonWithEndText(
                    onClick = {
                        navController.navigate(AppScreen.AddPaymentMethodScreen.route)
                    },
                    painter = painterResource(id = R.drawable.ic_add),
                    text = stringResource(id = R.string.strAddNewCard),
                )
            }
        }
    }
}

@Composable
private fun ItemPaymentInformation() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = AppMargin.dim16)
            .padding(bottom = AppMargin.dim16),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = R.drawable.img_master),
            contentDescription = "Image Payment",
            modifier = Modifier.size(AppSize.size35)
        )
        Spacer(modifier = Modifier.padding(AppMargin.dim4))
        Column(modifier = Modifier.weight(1.0f)) {
            Text(
                text = "xxx-5485",
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colors.onBackground,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                style = MaterialTheme.typography.h1
            )

            Text(
                text = "Expires in : 03 /22",
                modifier = Modifier.fillMaxWidth(),
                color = colorSilver,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                style = MaterialTheme.typography.h2,
            )
        }
        IconButton(
            onClick = {},
            modifier = Modifier
                .size(AppSize.size25)
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_delete),
                contentDescription = "Delete",
                tint = MaterialTheme.colors.onBackground,
                modifier = Modifier
                    .size(AppSize.size15)
            )
        }
    }
}