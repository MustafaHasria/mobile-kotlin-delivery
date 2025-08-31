package com.ea.eaapp.features.home.presentation.map.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.ea.eaapp.core.component.appbar.CustomAuthAppBar
import com.ea.eaapp.features.home.presentation.map.viewmodel.MapViewModel
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState
import com.google.maps.android.compose.*
import com.ea.eaapp.R
import com.ea.eaapp.core.component.textfield.CustomTextFieldSearch
import com.ea.eaapp.core.theme.AppMargin

@Composable
fun MapScreen(
    navController: NavController,
    viewModel: MapViewModel = hiltViewModel(),
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
) {
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(LatLng(0.0, 0.0), 10f)
    }
    val markerState = MarkerState(position = LatLng(0.0, 0.0))
    val context = LocalContext.current
    Content(navController, viewModel, cameraPositionState, markerState)
}

@Composable
private fun Content(
    navController: NavController,
    viewModel: MapViewModel,
    cameraPositionState: CameraPositionState,
    markerState: MarkerState
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colors.background
    ) {
        Column(modifier = Modifier.fillMaxSize()) {

            //region AppBar

            CustomAuthAppBar(
                title = stringResource(id =R.string.strPickLocationOnMap),
                backOnClick = { navController.popBackStack() },
                skipOnClick = {  },
                isSkip = false
            )

            //endregion

            Box(modifier = Modifier.weight(1.0f)) {
                Image(
                    painter = painterResource(id = R.drawable.test_map),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )

                Column(Modifier.fillMaxSize()) {
                    Spacer(modifier = Modifier.padding(AppMargin.dim8))
                    Box(modifier = Modifier.padding(horizontal = AppMargin.dim16)) {
                        CustomTextFieldSearch()
                    }
                    Spacer(modifier = Modifier.weight(1.0f))
                }
            }

        }
//        GoogleMap(
//            modifier = Modifier.fillMaxSize(),
//            cameraPositionState = cameraPositionState
//        ) {
//            MarkerInfoWindow(
//                state = markerState,
//            ) { marker ->
//                Column(
//                    Modifier
//                        .background(Color.White, RoundedCornerShape(8.dp))
//                        .padding(horizontal = 16.dp)
//                ) {
//                    Text(marker.title ?: "Default Marker Title", color = Color.Red)
//                    Text(marker.snippet ?: "Default Marker Snippet", color = Color.Red)
//                }
//            }
//            markerState.showInfoWindow()
//        }
    }
}