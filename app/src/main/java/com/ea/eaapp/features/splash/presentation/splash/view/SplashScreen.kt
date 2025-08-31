package com.ea.eaapp.features.splash.presentation.splash.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavController
import com.airbnb.lottie.LottieProperty
import com.airbnb.lottie.compose.*
import com.ea.eaapp.R
import com.ea.eaapp.core.app.AppPreferences
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.AppSize
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import kotlinx.coroutines.delay


@Composable
fun SplashScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
) {
//    val context = LocalContext.current
//    val locale = context.resources.configuration.locales[0].country
//    val tm1 = context.getSystemService(Context.NETWORK_STATS_SERVICE) as NetworkStatsManager?
//    val tm = context.getSystemService(Context.TELEPHONY_SERVICE) as TelephonyManager?
//    Log.d("TAG", "SplashScreen1: ${tm!!.networkCountryIso}")
//    Log.d("TAG", "SplashScreen1: ${tm1!!.}")
//    Log.d("TAG", "SplashScreen2: ${locale}")
//    TelephonyManager.
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))
    LaunchedEffect(key1 = true) {
        delay(3000L)
        if (AppPreferences.isFirstUse()!! && !AppPreferences.isRememberMe()!!) {
            navController.navigate(AppScreen.SelectCountryScreen.route) {
                popUpTo(0)
            }
        } else if (!AppPreferences.isFirstUse()!! && !AppPreferences.isRememberMe()!!) {
            navController.navigate(AppScreen.SignInScreen.route) {
                popUpTo(0)
            }
            AppPreferences.clearUserData()
        } else {
            navController.navigate(AppScreen.HomeScreen.route) {
                popUpTo(0)
            }
        }
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colors.background
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.weight(1.0f))

            Image(
                painter = painterResource(id = R.drawable.ic_logo),
                contentDescription = null,
                modifier = Modifier.size(AppSize.size200)
            )
            Spacer(modifier = Modifier.weight(1.0f))

            Loading()
        }
    }
}

@Composable
private fun Loading() {
    val composition by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.loading))
    val progress by animateLottieCompositionAsState(
        composition,
        isPlaying = true,
        iterations = LottieConstants.IterateForever,
        speed = 1.0f
    )
//    val dynamicProperties = rememberLottieDynamicProperties(
//        rememberLottieDynamicProperty(
//            property = LottieProperty.STROKE_COLOR,
//            value = MaterialTheme.colors.primary.toArgb(),
//            keyPath = arrayOf(
//                "Shape Layer 4",
//                "Ellipse 4",
//                "Ellipse Path 4",
//            )
//        )
//    )

//    val dynamicProperties = rememberLottieDynamicProperties(
//        rememberLottieDynamicProperty(
//            property = LottieProperty.COLOR,
//            value = MaterialTheme.colors.primary,
//            keyPath = arrayOf(
//                "H2",
//                "Shape 1",
//                "Fill 1",
//            )
//        ),
//    )
    LottieAnimation(
        modifier = Modifier.size(AppSize.size100),
        composition = composition,
        progress = { progress },
    )
}