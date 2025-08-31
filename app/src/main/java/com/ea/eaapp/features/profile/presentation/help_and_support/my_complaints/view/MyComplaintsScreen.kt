package com.ea.eaapp.features.profile.presentation.help_and_support.my_complaints.view

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.component.ComposableLifecycle
import com.ea.eaapp.core.component.appbar.CustomAppBarSecondFigure
import com.ea.eaapp.core.functions.getCurrentDate
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize
import com.ea.eaapp.core.theme.colorBlue
import com.ea.eaapp.core.theme.colorGreen
import com.ea.eaapp.features.common.state_render.ContentScreen
import com.ea.eaapp.features.common.state_render.CustomEmptyState
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.profile.domain.model.Complaint
import com.ea.eaapp.features.profile.presentation.help_and_support.my_complaints.viewmodel.MyComplaintsEvent
import com.ea.eaapp.features.profile.presentation.help_and_support.my_complaints.viewmodel.MyComplaintsViewModel

@Composable
fun MyComplaintsScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    viewModel: MyComplaintsViewModel = hiltViewModel(),
    paddingValues: PaddingValues
) {
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))
    ComposableLifecycle { source, event ->
        when (event) {
            Lifecycle.Event.ON_CREATE -> {
                viewModel.onEvent(MyComplaintsEvent.GetMyComplaints)
                Log.d("TAG", "MyComplaintsScreen: onCreate")
            }
            Lifecycle.Event.ON_START -> {
                Log.d("TAG", "MyComplaintsScreen: ON_START")
            }
            Lifecycle.Event.ON_RESUME -> {
                Log.d("TAG", "MyComplaintsScreen: ON_RESUME")
            }
            Lifecycle.Event.ON_PAUSE -> {
                Log.d("TAG", "MyComplaintsScreen: ON_PAUSE")
            }
            Lifecycle.Event.ON_STOP -> {
                Log.d("TAG", "MyComplaintsScreen: ON_STOP")
            }
            Lifecycle.Event.ON_DESTROY -> {
                Log.d("TAG", "MyComplaintsScreen: ON_DESTROY")
            }
        }
    }
    Content(navController, viewModel, mainViewModel, paddingValues)
}

@Composable
private fun Content(
    navController: NavController,
    viewModel: MyComplaintsViewModel,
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
                title = stringResource(id = R.string.strMyComplaints),
                leadingOnClick = {
                    navController.popBackStack()
                },
                trailingOnClick = {
                    navController.navigate(AppScreen.NotificationsScreen.route)
                }
            )
            //endregion

            viewModel.myComplaintsState.value.ContentScreen {
                val complaints = if (it == null) listOf() else it as List<Complaint>
                if (complaints.isEmpty()) {
                    CustomEmptyState(stringResource(id = R.string.strEmptyData))
                } else {
                    ListContent(complaints, navController)
                }
            }
        }
    }
}

@Composable
private fun ListContent(
    complaints: List<Complaint>,
    navController: NavController
) {
    LazyColumn {
        item {
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
        }
        items(complaints.size) {
            ItemComplaint(complaints[it], navController)
        }
        item {
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
        }
    }
}

@Composable
private fun ItemComplaint(
    complaint: Complaint,
    navController: NavController
) {
    Column {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable {
//                    navController.currentBackStackEntry!!.savedStateHandle["complaint"] = complaint
                    navController.navigate(AppScreen.ComplaintDetailsScreen.route + "/${complaint.id}")
                },
            backgroundColor = MaterialTheme.colors.surface
        ) {
            Row(
                modifier = Modifier.padding(AppMargin.dim16),
            ) {
                Box(
                    modifier = Modifier
                        .size(AppSize.size35)
                        .background(shape = CircleShape, color = Color(0XFFF5F5F5))
                ) {
                    Icon(
                        painter = if (complaint.status == 0)
                            painterResource(id = R.drawable.ic_warning)
                        else
                            painterResource(id = R.drawable.ic_check),
                        contentDescription = "",
                        tint = MaterialTheme.colors.primary,
                        modifier = Modifier
                            .size(AppSize.size20)
                            .align(Alignment.Center)
                    )
                }

                Spacer(modifier = Modifier.padding(AppMargin.dim8))
                Column(modifier = Modifier.weight(1.0f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = complaint.description,
                            style = MaterialTheme.typography.h1,
                            color = MaterialTheme.colors.onSurface,
                            modifier = Modifier.weight(1.0f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = complaint.creationDate.getCurrentDate(),
                            style = MaterialTheme.typography.h2,
                            color = MaterialTheme.colors.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = if (complaint.status == 0) "On progress" else "Solved",
                            style = MaterialTheme.typography.h2,
                            color = if (complaint.status == 0) colorBlue else colorGreen,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
        Spacer(modifier = Modifier.padding(1.dp))
    }
}