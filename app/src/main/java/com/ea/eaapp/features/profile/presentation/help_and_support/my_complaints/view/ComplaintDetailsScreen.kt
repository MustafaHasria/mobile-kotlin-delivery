package com.ea.eaapp.features.profile.presentation.help_and_support.my_complaints.view

import android.util.Log
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Divider
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.component.ComposableLifecycle
import com.ea.eaapp.core.component.appbar.CustomAppBarSecondFigure
import com.ea.eaapp.core.functions.getCurrentDate
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.colorBlue
import com.ea.eaapp.core.theme.colorGreen
import com.ea.eaapp.core.theme.colorSilver
import com.ea.eaapp.features.common.state_render.ContentScreen
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.profile.domain.model.ComplaintDetails
import com.ea.eaapp.features.profile.presentation.help_and_support.my_complaints.viewmodel.ComplaintDetailsEvent
import com.ea.eaapp.features.profile.presentation.help_and_support.my_complaints.viewmodel.ComplaintDetailsViewModel

@Composable
fun ComplaintDetailsScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    viewModel: ComplaintDetailsViewModel = hiltViewModel(),
    paddingValues: PaddingValues,
    complaintId: String
) {
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))
    ComposableLifecycle { source, event ->
        when (event) {
            Lifecycle.Event.ON_CREATE -> {
                viewModel.onEvent(ComplaintDetailsEvent.GetComplaintDetails(complaintId))
                Log.d("TAG", "ComplaintDetailsScreen: onCreate")
            }
            Lifecycle.Event.ON_START -> {
                Log.d("TAG", "ComplaintDetailsScreen: ON_START")
            }
            Lifecycle.Event.ON_RESUME -> {
                Log.d("TAG", "ComplaintDetailsScreen: ON_RESUME")
            }
            Lifecycle.Event.ON_PAUSE -> {
                Log.d("TAG", "ComplaintDetailsScreen: ON_PAUSE")
            }
            Lifecycle.Event.ON_STOP -> {
                Log.d("TAG", "ComplaintDetailsScreen: ON_STOP")
            }
            Lifecycle.Event.ON_DESTROY -> {
                Log.d("TAG", "ComplaintDetailsScreen: ON_DESTROY")
            }
        }
    }
    Content(navController, viewModel, paddingValues)
}

@Composable
private fun Content(
    navController: NavController,
    viewModel: ComplaintDetailsViewModel,
    paddingValues: PaddingValues,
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
                title = stringResource(id = R.string.strComplainDetails),
                leadingOnClick = {
                    navController.popBackStack()
                },
                trailingOnClick = {
                    navController.navigate(AppScreen.NotificationsScreen.route)
                }
            )

            //endregion

            viewModel.complaintDetailsState.value.ContentScreen {
                val complaintDetails: ComplaintDetails? = it as ComplaintDetails?
                if (complaintDetails != null) {
                    Column(
                        modifier = Modifier
                            .weight(1.0f)
                            .verticalScroll(rememberScrollState())
                    ) {
                        Spacer(modifier = Modifier.padding(AppMargin.dim8))

                        ItemComplain(
                            stringResource(id = R.string.strComplainNumber),
                            "#${complaintDetails.number}"
                        )
                        ItemComplain(
                            stringResource(id = R.string.strComplainTitle),
                            complaintDetails.description
                        )
                        ItemComplain(
                            stringResource(id = R.string.strComplainDate),
                            complaintDetails.creationDate.getCurrentDate()
                        )
                        val state = if (complaintDetails.status == 0) "On progress" else "Solved"
                        val color = if (complaintDetails.status == 0) colorBlue else colorGreen
                        ItemComplain(stringResource(id = R.string.strComplainStatue), state, color)
                        ItemComplainDetail(
                            stringResource(id = R.string.strDetails),
                            complaintDetails.reply
                        )
                    }
                }
            }


        }
    }
}

@Composable
private fun ItemComplain(
    name: String,
    value: String,
    color: Color = colorSilver
) {
    Column(modifier = Modifier.fillMaxWidth()) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppMargin.dim16)
        ) {
            Text(
                text = name,
                color = MaterialTheme.colors.onSurface,
                style = MaterialTheme.typography.h1,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = " : ",
                color = MaterialTheme.colors.onSurface,
                style = MaterialTheme.typography.h1,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = value,
                color = color,
                style = MaterialTheme.typography.h1,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        Divider(
            modifier = Modifier.fillMaxWidth(),
            color = colorSilver
        )
    }
}

@Composable
private fun ItemComplainDetail(
    name: String,
    value: String
) {
    Column(modifier = Modifier.fillMaxWidth()) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppMargin.dim16)
        ) {
            Text(
                text = name,
                color = MaterialTheme.colors.onSurface,
                style = MaterialTheme.typography.subtitle2,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = " : ",
                color = MaterialTheme.colors.onSurface,
                style = MaterialTheme.typography.subtitle2,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = value,
                color = colorSilver,
                style = MaterialTheme.typography.subtitle2,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        Divider(
            modifier = Modifier.fillMaxWidth(),
            color = colorSilver
        )
    }
}