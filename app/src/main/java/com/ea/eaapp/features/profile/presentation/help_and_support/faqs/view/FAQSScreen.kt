package com.ea.eaapp.features.profile.presentation.help_and_support.faqs.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.component.appbar.CustomAppBarSecondFigure
import com.ea.eaapp.features.profile.presentation.component.item.ItemExpandedQuestionCard
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.features.common.state_render.ContentScreen
import com.ea.eaapp.features.common.state_render.CustomEmptyState
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.profile.domain.model.Question
import com.ea.eaapp.features.profile.presentation.help_and_support.faqs.viewmodel.FAQsViewModel

// Step 09
@Composable
fun FAQSScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    viewModel: FAQsViewModel = hiltViewModel(),
    paddingValues: PaddingValues
) {
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))
    Content(navController, viewModel, mainViewModel, paddingValues)
}


@Composable
private fun Content(
    navController: NavController,
    viewModel: FAQsViewModel,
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
                title = stringResource(id = R.string.strFAQS),
                leadingOnClick = {
                    navController.popBackStack()
                },
                trailingOnClick = {
                    navController.navigate(AppScreen.NotificationsScreen.route)
                }
            )
            //endregion

            viewModel.faqsState.value.ContentScreen {
                val faqs = if (it == null) listOf() else it as List<Question>
                if (faqs.isEmpty()) {
                    CustomEmptyState(stringResource(id = R.string.strEmptyData))
                } else {
                    ListContent(faqs)
                }
            }
        }
    }
}

@Composable
private fun ListContent(
    faqs: List<Question>,
) {
    var items by remember {
        mutableStateOf(faqs)
    }
    LazyColumn {
        item {
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
        }
        items(faqs.size) {
            ItemExpandedQuestionCard(
                question = items[it],
                onClick = {
                    items = items.mapIndexed { index, item ->
                        if (it == index) {
                            item.copy(isExpanded = !(item.isExpanded))
                        } else {
                            item
                        }
                    }
                }
            )
        }
        item {
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
        }
    }
}