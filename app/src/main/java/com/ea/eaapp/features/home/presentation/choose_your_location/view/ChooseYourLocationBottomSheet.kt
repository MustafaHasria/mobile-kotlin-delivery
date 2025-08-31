package com.ea.eaapp.features.home.presentation.choose_your_location.view

import android.content.Context
import android.content.Intent
import android.provider.Settings
import androidx.activity.compose.ManagedActivityResultLauncher
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.ActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.app.AppPreferences
import com.ea.eaapp.core.component.divider.CustomDivider
import com.ea.eaapp.core.component.divider.CustomHandDivider
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.AppCornerShape
import com.ea.eaapp.features.common.PermissionHandler
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize
import com.ea.eaapp.features.common.LocationUtil
import com.ea.eaapp.features.home.presentation.choose_your_location.viewmodel.ChooseYourLocationViewModel
import com.holix.android.bottomsheetdialog.compose.BottomSheetBehaviorProperties
import com.holix.android.bottomsheetdialog.compose.BottomSheetDialog
import com.holix.android.bottomsheetdialog.compose.BottomSheetDialogProperties

@Composable
fun ChooseYourLocationBottomSheet(
    viewModel: ChooseYourLocationViewModel = hiltViewModel(),
    navController: NavController,
    setShowBottomSheet: (Boolean) -> Unit,
    returnValue: () -> Unit,
) {
    val context = LocalContext.current
    val settingResultRequest = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult(),
    ) {
        if (LocationUtil.isGpsOpen(context)) {
            returnValue()
            setShowBottomSheet(false)
        }
    }

    val permissionLauncher =
        rememberLauncherForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) {
            if (PermissionHandler.hasLocationPermission(context)) {
                if (LocationUtil.isGpsOpen(context)) {
                    returnValue()
                    setShowBottomSheet(false)
                } else {
                    settingResultRequest.launch(Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS))
                }
            }
        }

    BottomSheetDialog(
        onDismissRequest = { setShowBottomSheet(false) },
        properties = BottomSheetDialogProperties(
            dismissWithAnimation = true,
        )
    ) {
        Content(
            navController = navController,
            viewModel = viewModel,
            setShowBottomSheet = setShowBottomSheet,
            returnValue = returnValue,
            context = context,
            permissionLauncher = permissionLauncher,
            settingResultRequest = settingResultRequest
        )
    }

}

@Composable
private fun Content(
    navController: NavController,
    viewModel: ChooseYourLocationViewModel,
    setShowBottomSheet: (Boolean) -> Unit,
    returnValue: () -> Unit,
    context: Context,
    permissionLauncher: ManagedActivityResultLauncher<Array<String>, Map<String, Boolean>>,
    settingResultRequest: ManagedActivityResultLauncher<Intent, ActivityResult>,
) {
    Surface(
        color = MaterialTheme.colors.background,
        modifier = Modifier
            .wrapContentHeight()
            .fillMaxWidth(),
        shape = RoundedCornerShape(
            topStart = AppCornerShape.corner8,
            topEnd = AppCornerShape.corner8
        )
    ) {
        Column(
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start,
        ) {
            Spacer(modifier = Modifier.padding(AppMargin.dim4))
            CustomHandDivider()
            Spacer(modifier = Modifier.padding(AppMargin.dim8))

            //region Title

            Text(
                text = stringResource(id = R.string.strChooseYourDeliveryLocation),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = AppMargin.dim16),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                color = MaterialTheme.colors.onBackground,
                style = MaterialTheme.typography.subtitle2,
                fontWeight = FontWeight.W600
            )

            //endregion

            Spacer(modifier = Modifier.padding(AppMargin.dim8))

            //region Items Location

            ItemLocation(
                painter = painterResource(id = R.drawable.ic_current_location),
                text = stringResource(id = R.string.strDeliveryToMyCurrentLocation),
                onClick = {
                    if (PermissionHandler.hasLocationPermission(context)) {
                        if (LocationUtil.isGpsOpen(context)) {
                            returnValue()
                            setShowBottomSheet(false)
                        } else {
                            settingResultRequest.launch(Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS))
                        }
                    } else {
                        val permissions = PermissionHandler.updateOrRequestPermissionLocation(context)
                        if (permissions.isNotEmpty()) {
                            permissionLauncher.launch(permissions.toTypedArray())
                        }
                    }
                }
            )

            ItemLocation(
                painter = painterResource(id = R.drawable.ic_pin),
                text = stringResource(id = R.string.strPickLocationOnMap),
                onClick = {
                    navController.navigate(AppScreen.MapScreen.route)
                }
            )

            //endregion

            Spacer(modifier = Modifier.padding(AppMargin.dim8))

            if(AppPreferences.getCurrentUser() != null) {

                CustomDivider()

                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                Text(
                    text = stringResource(id = R.string.strMyRecentDeliveryLocations),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = AppMargin.dim16),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    color = MaterialTheme.colors.onBackground,
                    style = MaterialTheme.typography.subtitle2
                )

                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                ItemLocation(
                    painter = painterResource(id = R.drawable.ic_recent_location),
                    text = "Home, Zoo, Perth",
                    onClick = {}
                )

                ItemLocation(
                    painter = painterResource(id = R.drawable.ic_recent_location),
                    text = "Work, Murray Street, Perth",
                    onClick = {}
                )

                Spacer(modifier = Modifier.padding(AppMargin.dim8))

            }

            CustomDivider()

            Spacer(modifier = Modifier.padding(AppMargin.dim8))

            ItemLocation(
                painter = painterResource(id = R.drawable.ic_add),
                text = stringResource(id = R.string.strAddNewLocation),
                onClick = {
                    val addressId = "x"
                    navController.navigate(AppScreen.AddNewAddressScreen.route + "/${addressId}")
                }
            )

            Spacer(modifier = Modifier.padding(AppMargin.dim8))

        }
    }
}

@Composable
private fun ItemLocation(
    painter: Painter,
    text: String,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier.clickable {
            onClick()
        }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = AppMargin.dim16)
                .padding(vertical = AppMargin.dim8),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                painter = painter,
                contentDescription = null,
                tint = MaterialTheme.colors.primary,
                modifier = Modifier.size(AppSize.size20)
            )

            Spacer(modifier = Modifier.padding(AppMargin.dim4))

            Text(
                text = text,
                modifier = Modifier.weight(1.0f),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                color = MaterialTheme.colors.onBackground,
                style = MaterialTheme.typography.subtitle2
            )
        }
    }
}

