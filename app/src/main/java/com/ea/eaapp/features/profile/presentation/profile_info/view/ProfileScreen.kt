package com.ea.eaapp.features.profile.presentation.profile_info.view

import android.content.Context
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.app.AppPreferences
import com.ea.eaapp.core.app.Constants
import com.ea.eaapp.core.component.appbar.CustomAppBarSecondFigure
import com.ea.eaapp.core.component.image.CustomCircleImageWithBorder
import com.ea.eaapp.features.profile.presentation.component.item.ItemOption
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.profile.presentation.profile_info.viewmodel.ProfileEvent
import com.ea.eaapp.features.profile.presentation.profile_info.viewmodel.ProfileViewModel
import com.ea.eaapp.features.util.image_dialog.view.ImageFullScreenBottomSheet

@Composable
fun ProfileScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    viewModel: ProfileViewModel = hiltViewModel(),
    paddingValues: PaddingValues
) {
    val context = LocalContext.current
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(true))
    mainViewModel.onEvent(MainEvent.IndexBottomNavigationChange(4))
    BackHandler(true) {
        navController.navigate(AppScreen.HomeScreen.route)
    }
//    val galleryLauncher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) {
//        Log.d("TAG", "ProfileScreen: ${it}")
//    }
//    val permissionLauncher =
//        rememberLauncherForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) {
//            if (PermissionHandler.hasReadAndWritePermission(context)) {
//                galleryLauncher.launch("image/*")
//            }
//        }
    Content(
        navController,
        viewModel,
        mainViewModel,
        paddingValues,
        context,
    )
}

@Composable
private fun Content(
    navController: NavController,
    viewModel: ProfileViewModel,
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
    context: Context
) {
    if (viewModel.formState.isImageDialogOpen) {
        ImageFullScreenBottomSheet(
            setShowDialog = {
                viewModel.onEvent(ProfileEvent.OpenImageDialogChanged(it))
            },
            returnValue = {},
            url = Constants.IMAGE_PATH_USER + AppPreferences.getCurrentUser()!!.profilePictureUrl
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
            CustomAppBarSecondFigure(
                title = stringResource(id = R.string.strProfile),
                leadingOnClick = {
                    navController.navigate(AppScreen.HomeScreen.route)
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

                //region User Info

                CustomCircleImageWithBorder(
                    size1 = AppSize.size150,
                    size2 = AppSize.size140,
                    url = if (AppPreferences.getCurrentUser() != null)
                        Constants.IMAGE_PATH_USER + AppPreferences.getCurrentUser()!!.profilePictureUrl
                    else "",
                    onClick = {
                        if (AppPreferences.getCurrentUser() != null) {
                            if (AppPreferences.getCurrentUser()!!.profilePictureUrl.isNotEmpty()) {
                                viewModel.onEvent(ProfileEvent.OpenImageDialogChanged(true))
                            } else {
                                Toast.makeText(context, context.resources.getString(R.string.strNoImage), Toast.LENGTH_SHORT).show()
                            }
                        } else {
                            Toast.makeText(context, context.resources.getString(R.string.strYouMustLogInFirst), Toast.LENGTH_SHORT).show()
                        }
                    },
                )
                NameAndEmail()

                //endregion

                //region Options
                if (AppPreferences.getCurrentUser() != null) {
                    ItemOption(
                        painter = painterResource(id = R.drawable.ic_profile),
                        text = stringResource(id = R.string.strPersonalInformation),
                        onClick = {
                            navController.navigate(AppScreen.PersonalInformationScreen.route)
                        }
                    )

                    ItemOption(
                        painter = painterResource(id = R.drawable.ic_my_location),
                        text = stringResource(id = R.string.strMyAddresses),
                        onClick = {
                            navController.navigate(AppScreen.SavedAddressScreen.route)
                        }
                    )

                    ItemOption(
                        painter = painterResource(id = R.drawable.ic_balance),
                        text = stringResource(id = R.string.strBalanceInformation),
                        onClick = {
                            navController.navigate(AppScreen.BalanceScreen.route)
                        }
                    )

                    ItemOption(
                        painter = painterResource(id = R.drawable.ic_card),
                        text = stringResource(id = R.string.strPaymentInformation),
                        onClick = {
                            navController.navigate(AppScreen.PaymentInformationScreen.route)
                        }
                    )

                }

                ItemOption(
                    painter = painterResource(id = R.drawable.ic_setting),
                    text = stringResource(id = R.string.strSetting),
                    onClick = {
                        navController.navigate(AppScreen.SettingScreen.route)
                    }
                )

                ItemOption(
                    painter = painterResource(id = R.drawable.ic_info),
                    text = stringResource(id = R.string.strAboutUs),
                    onClick = {
                        navController.navigate(AppScreen.AboutUsScreen.route)
                    }
                )

                ItemOption(
                    painter = painterResource(id = R.drawable.ic_question),
                    text = stringResource(id = R.string.strHelpAndSupport),
                    onClick = {
                        navController.navigate(AppScreen.HelpAndSupportScreen.route)
                    }
                )

                ItemOption(
                    painter = painterResource(id = R.drawable.ic_log_out),
                    text = if (AppPreferences.getCurrentUser() != null)
                        stringResource(id = R.string.strLogOut) else
                        stringResource(id = R.string.strSignIn),
                    onClick = {
                        if (AppPreferences.getCurrentUser() == null) {
                            navController.navigate(AppScreen.SignInScreen.route)
                        } else {
                            AppPreferences.logout()
                            navController.navigate(AppScreen.SplashScreen.route) {
                                popUpTo(0)
                            }
                        }
                    },
                    withArrow = false
                )

                //endregion

                Spacer(modifier = Modifier.padding(paddingValues))
            }

        }
    }
}

@Composable
private fun NameAndEmail() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(AppMargin.dim16)
    ) {
        Text(
            text = if (AppPreferences.getCurrentUser() != null)
                AppPreferences.getCurrentUser()!!.firstName + " " + AppPreferences.getCurrentUser()!!.lastName
            else stringResource(id = R.string.strUserName),
            style = MaterialTheme.typography.subtitle2,
            fontWeight = FontWeight.W600,
            color = MaterialTheme.colors.onBackground,
            modifier = Modifier
                .fillMaxSize(),
            textAlign = TextAlign.Center,
            overflow = TextOverflow.Ellipsis,
            maxLines = 1
        )
        Text(
            text = if (AppPreferences.getCurrentUser() != null)
                AppPreferences.getCurrentUser()!!.email
            else stringResource(id = R.string.strEmailExample),
            style = MaterialTheme.typography.subtitle2,
            color = MaterialTheme.colors.onBackground,
            modifier = Modifier.fillMaxSize(),
            textAlign = TextAlign.Center,
            overflow = TextOverflow.Ellipsis,
            maxLines = 1
        )
    }
}