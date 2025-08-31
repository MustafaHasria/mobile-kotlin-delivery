package com.ea.eaapp.features.splash.presentation.select_city.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Card
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.component.appbar.CustomAuthAppBar
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.splash.presentation.select_city.viewmodel.SelectCityViewModel

@Composable
fun SelectCityScreen(
    navController: NavController,
    viewModel: SelectCityViewModel = hiltViewModel(),
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
) {
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))
    Content(
        navController = navController,
        viewModel = viewModel,
        mainViewModel = mainViewModel,
        paddingValues = paddingValues
    )
}

@Composable
private fun Content(
    navController: NavController,
    viewModel: SelectCityViewModel,
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
) {
    Surface(
        color = MaterialTheme.colors.background,
        modifier = Modifier
            .fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize(),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start
        ) {
            //region AppBar

            CustomAuthAppBar(
                backOnClick = { },
                skipOnClick = { },
                isSkip = false,
                isBack = true,
                title = stringResource(id = R.string.strSelectYourRegion)
            )

            //endregion

            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState()),
            ) {
                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                ItemCity(
                    title = "Abu Dhabi",
                    onClick = {
//                        AppPreferences.storeCurrentCountry(Constants.EGYPT)
                        navController.navigate(AppScreen.OnBoardingScreen.route) {
                            popUpTo(AppScreen.SelectCountryScreen.route) {
                                inclusive = true
                            }
                        }
                    }
                )

                ItemCity(
                    title = "Dubai",
                    onClick = {
//                        AppPreferences.storeCurrentCountry(Constants.Saudi_Arabia)
                        navController.navigate(AppScreen.OnBoardingScreen.route) {
                            popUpTo(AppScreen.SelectCountryScreen.route) {
                                inclusive = true
                            }
                        }
                    }
                )

                ItemCity(
                    title = "Sharjah",
                    onClick = {
//                        AppPreferences.storeCurrentCountry(Constants.UNITED_ARAB_EMIRATES)
                        navController.navigate(AppScreen.OnBoardingScreen.route) {
                            popUpTo(AppScreen.SelectCountryScreen.route) {
                                inclusive = true
                            }
                        }
                    }
                )
            }
        }
    }
}

@Composable
private fun ItemCity(
    title: String,
    onClick: () -> Unit
) {
    Column {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable {
                    onClick()
                },
            backgroundColor = MaterialTheme.colors.surface
        ) {
            Row(
                modifier = Modifier.padding(AppMargin.dim16),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.h1,
                    color = MaterialTheme.colors.onSurface,
                    modifier = Modifier.weight(1.0f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
        Spacer(modifier = Modifier.padding(1.dp))
    }
}