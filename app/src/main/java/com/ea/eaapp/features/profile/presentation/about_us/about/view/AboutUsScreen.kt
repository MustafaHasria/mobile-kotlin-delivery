package com.ea.eaapp.features.profile.presentation.about_us.about.view

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.component.appbar.CustomAppBarSecondFigure
import com.ea.eaapp.core.component.button.circle.CustomFloatActionButton
import com.ea.eaapp.features.profile.presentation.component.item.ItemOption
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize
import com.ea.eaapp.core.theme.colorSilver
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.notification.presentation.notifications.viewmodel.NotificationViewModel

@Composable
fun AboutUsScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    viewModel: NotificationViewModel = hiltViewModel(),
    paddingValues: PaddingValues
) {
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))
    BackHandler(true) {
        navController.popBackStack()
    }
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
            CustomAppBarSecondFigure(
                title = stringResource(id = R.string.strAboutUs),
                leadingOnClick = {
                    navController.popBackStack()
                },
                trailingOnClick = {
                    navController.navigate(AppScreen.NotificationsScreen.route)
                }
            )
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally

            ) {
                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                //region Image & Info

                InfoApp()

                //endregion

                //region Options

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(color = colorSilver)
                )

                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                ItemOption(
                    painter = painterResource(id = R.drawable.ic_lock),
                    text = stringResource(id = R.string.strTermsAndConditions),
                    onClick = {
                        navController.navigate(AppScreen.TermsOfUserScreen.route)
                    }
                )

                ItemOption(
                    painter = painterResource(id = R.drawable.ic_privacy_policy),
                    text = stringResource(id = R.string.strPrivacyPolicy),
                    onClick = {
                        navController.navigate(AppScreen.PrivacyPolicyScreen.route)
                    }
                )

                ItemOption(
                    painter = painterResource(id = R.drawable.ic_star),
                    text = stringResource(id = R.string.strRateApp),
                    onClick = {
                        navController.navigate(AppScreen.RateAppScreen.route)
                    }
                )

                //endregion

                //region Social Media

                Spacer(modifier = Modifier.padding(AppMargin.dim8))
                SocialMedia()

                //endregion
            }

        }
    }
}

@Composable
private fun InfoApp() {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_logo1),
            contentDescription = "Image App",
            modifier = Modifier
                .fillMaxWidth()
                .height(AppSize.size100)
                .padding(horizontal = AppMargin.dim16)
        )
        Spacer(modifier = Modifier.padding(AppMargin.dim8))
        Text(
            text = "Dolore hic voluptas eveniet eos molestias neque autem molestiae placeat. Voluptas rerum et odit quia. Consequatur voluptatum enim. Quod voluptatem facere ducimus eos tenetur officia soluta et ea. Alias velit quisquam non. Consequatur ea sunt vel molestiae natus .",
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = AppMargin.dim16),
            color = colorSilver,
            style = MaterialTheme.typography.body1
        )
        Spacer(modifier = Modifier.padding(AppMargin.dim8))
    }

}

@Composable
private fun SocialMedia() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(AppMargin.dim16),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        CustomFloatActionButton(
            painter = painterResource(id = R.drawable.ic_facebook),
            onClick = { },
        )

        Spacer(modifier = Modifier.padding(AppMargin.dim8))

        CustomFloatActionButton(
            painter = painterResource(id = R.drawable.ic_instagram),
            onClick = { },
        )

        Spacer(modifier = Modifier.padding(AppMargin.dim8))

        CustomFloatActionButton(
            painter = painterResource(id = R.drawable.ic_twitter),
            onClick = { },
        )

        Spacer(modifier = Modifier.padding(AppMargin.dim8))

        CustomFloatActionButton(
            painter = painterResource(id = R.drawable.ic_whatsapp),
            onClick = { },
        )
    }
}

