package com.ea.eaapp.features.main

import android.app.LocaleManager
import android.content.Context
import android.content.res.Configuration
import android.os.Build
import android.os.Bundle
import android.os.LocaleList
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.os.LocaleListCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.ea.eaapp.core.app.AppPreferences
import com.ea.eaapp.core.app.changeLanguage
import com.ea.eaapp.core.component.bottom_navigation.CustomBottomNavigation
import com.ea.eaapp.core.component.bottom_navigation.CustomFloatingActionButton
import com.ea.eaapp.core.rout.AppBottomSheet
import com.ea.eaapp.core.rout.NavigationGraph
import com.ea.eaapp.core.theme.AppCornerShape
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.EAappTheme
import com.ea.eaapp.core.theme.colorWhite
import com.ea.eaapp.features.common.LocationManger
import com.ea.eaapp.features.meal.presentation.view.bottomsheet.RecentAddressBottomSheet
import com.ea.eaapp.features.special_order.presentation.view.bottomsheet.ConfirmOrderBottomSheet
import com.ea.eaapp.features.special_order.presentation.view.bottomsheet.DeliveryManIsAlmostHereBottomSheet
import com.google.accompanist.systemuicontroller.SystemUiController
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import java.util.*


@ExperimentalMaterialApi
@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)

        setContent {
            EAappTheme(viewModel.formState.theme) {
                val navController = rememberNavController()
                val scaffoldState = rememberScaffoldState()
//                val systemUiController = rememberSystemUiController()
//                statusBar(
//                    systemUiController = systemUiController,
//                    status = viewModel.formState.currentStatusBar
//                )

                val sheetState = rememberModalBottomSheetState(
                    initialValue = ModalBottomSheetValue.Hidden,
                    skipHalfExpanded = true
//                    confirmStateChange = { false }
                )
//                val bottomSheetScaffoldState = rememberBottomSheetScaffoldState()

                val coroutineScope = rememberCoroutineScope()
                ModalBottomSheetLayout(
                    sheetState = sheetState,
                    sheetShape = RoundedCornerShape(
                        topStart = AppCornerShape.corner16,
                        topEnd = AppCornerShape.corner16
                    ),
                    sheetContent = {
                        when (viewModel.currentBottomSheet.value) {
                            AppBottomSheet.RecentAddressBottomSheet.route -> {
                                RecentAddressBottomSheet(
                                    navController = navController,
                                    sheetState = sheetState,
                                    scope = coroutineScope
                                )
                            }
                            AppBottomSheet.ConfirmOrderBottomSheet.route -> {
                                ConfirmOrderBottomSheet(
                                    navController = navController,
                                    sheetState = sheetState,
                                    scope = coroutineScope
                                )
                            }
                            AppBottomSheet.DeliveryManIsAlmostHereBottomSheet.route -> {
                                DeliveryManIsAlmostHereBottomSheet(
                                    navController = navController,
                                    sheetState = sheetState,
                                    scope = coroutineScope
                                )
                            }
                            else -> {

                            }
                        }
                    },
                    modifier = Modifier.fillMaxSize()
                ) {
                    Scaffold(
                        scaffoldState = scaffoldState,
                        modifier = Modifier.navigationBarsPadding(),
                        bottomBar = {
                            AnimatedVisibility(visible = viewModel.formState.isBottomNavigationVisible) {
                                BottomAppBar(
                                    modifier = Modifier
                                        .height(65.dp)
                                        .background(Color.Transparent),
                                    backgroundColor = colorWhite,
                                    contentPadding = PaddingValues(),
                                    cutoutShape = CircleShape,
                                    elevation = 22.dp
                                ) {
                                    CustomBottomNavigation(
                                        navController = navController,
                                        viewModel = viewModel
                                    )
                                }
                            }
                        },
                        snackbarHost = {
                            SnackbarHost(hostState = it) { data ->
                                CustomSnackBar(data.message)
                            }
                        },
                        floatingActionButtonPosition = FabPosition.Center,
                        isFloatingActionButtonDocked = viewModel.formState.isBottomNavigationVisible,
                        floatingActionButton = {
                            AnimatedVisibility(visible = viewModel.formState.isBottomNavigationVisible) {
                                CustomFloatingActionButton()
                            }
                        }
                    ) {
                        Body(
                            modifier = Modifier.padding(it),
                            it,
                            navController = navController,
                            viewModel,
                            sheetState,
                            coroutineScope,
                            scaffoldState
                        )
                    }
                }
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content)) { view, insets ->
            val bottom = insets.getInsets(WindowInsetsCompat.Type.ime()).bottom
            view.updatePadding(bottom = bottom)
            insets
        }
    }

    override fun attachBaseContext(newBase: Context) {
        val appLang = AppPreferences.getLocale()
        val newOverride = Configuration(newBase.resources.configuration)
        val context = setAppLocal(newBase, appLang)
        super.attachBaseContext(context)
    }

    private fun setAppLocal(mContext: Context, localCode: String): Context {
        var context = mContext
        val res = context.resources
        val dm = res.displayMetrics
        val configuration = res.configuration
        configuration.setLocale(Locale(localCode.lowercase(Locale.getDefault())))
        context = mContext.createConfigurationContext(configuration)
//        res.updateConfiguration(configuration, dm)
        return context
    }

}

@ExperimentalMaterialApi
@Composable
fun Body(
    modifier: Modifier,
    paddingValues: PaddingValues,
    navController: NavHostController,
    mainViewModel: MainViewModel,
    sheetState: ModalBottomSheetState,
    coroutineScope: CoroutineScope,
    scaffoldState: ScaffoldState
) {
    NavigationGraph(
        navController,
        paddingValues,
        mainViewModel,
        sheetState,
        coroutineScope,
        scaffoldState
    )
}

@Composable
private fun CustomSnackBar(message: String) {
    Box(modifier = Modifier.padding(AppMargin.dim16)) {
        Snackbar(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(AppCornerShape.corner8),
            backgroundColor = MaterialTheme.colors.primary
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = message,
                    color = colorWhite,
                    style = MaterialTheme.typography.button,
                    modifier = Modifier.weight(1.0f)
                )
            }
        }
    }

}

private fun statusBar(systemUiController: SystemUiController, status: Int) {
    val color = Color.Transparent
    systemUiController.setStatusBarColor(
        color = color,
        darkIcons = if (status == 0) true else
            color.luminance() > 0.5f
    )
}

@Composable
fun Greeting(name: String) {
    Text(text = "Hello $name!")
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
}