package com.ea.eaapp.features.profile.presentation.help_and_support.my_question.view

import android.util.Log
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.component.ComposableLifecycle
import com.ea.eaapp.core.component.appbar.CustomAppBarSecondFigure
import com.ea.eaapp.core.component.button.withtext.CustomButtonWithEndText
import com.ea.eaapp.features.profile.presentation.component.item.ItemExpandedQuestionCard
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.features.common.state_render.ContentScreen
import com.ea.eaapp.features.common.state_render.CustomEmptyState
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.profile.domain.model.Question
import com.ea.eaapp.features.profile.presentation.help_and_support.my_question.viewmodel.MyQuestionsEvent
import com.ea.eaapp.features.profile.presentation.help_and_support.my_question.viewmodel.MyQuestionsViewModel

@Composable
fun MyQuestionsScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    viewModel: MyQuestionsViewModel = hiltViewModel(),
    paddingValues: PaddingValues
) {
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))
    ComposableLifecycle { source, event ->
        when (event) {
            Lifecycle.Event.ON_CREATE -> {
                viewModel.onEvent(MyQuestionsEvent.GetQuestions)
                Log.d("TAG", "MyQuestionsScreen: onCreate")
            }
            Lifecycle.Event.ON_START -> {
                Log.d("TAG", "MyQuestionsScreen: ON_START")
            }
            Lifecycle.Event.ON_RESUME -> {
                Log.d("TAG", "MyQuestionsScreen: ON_RESUME")
            }
            Lifecycle.Event.ON_PAUSE -> {
                Log.d("TAG", "MyQuestionsScreen: ON_PAUSE")
            }
            Lifecycle.Event.ON_STOP -> {
                Log.d("TAG", "MyQuestionsScreen: ON_STOP")
            }
            Lifecycle.Event.ON_DESTROY -> {
                Log.d("TAG", "SignInScreen: ON_DESTROY")
            }
        }
    }

    Content(navController, viewModel, mainViewModel, paddingValues)
}

@Composable
private fun Content(
    navController: NavController,
    viewModel: MyQuestionsViewModel,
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
                title = stringResource(id = R.string.strMyQuestions),
                leadingOnClick = {
                    navController.popBackStack()
                },
                trailingOnClick = {
                    navController.navigate(AppScreen.NotificationsScreen.route)
                }
            )
            //endregion

            Spacer(modifier = Modifier.padding(AppMargin.dim8))

            CustomButtonWithEndText(
                onClick = { navController.navigate(AppScreen.AddQuestionScreen.route) },
                painter = painterResource(id = R.drawable.ic_add),
                text = stringResource(id = R.string.strAddNewQuestion)
            )

            viewModel.myQuestionsState.value.ContentScreen {
                val questions = if (it == null) listOf() else it as List<Question>
                if (questions.isEmpty()) {
                    CustomEmptyState(stringResource(id = R.string.strEmptyData))
                } else {
                    ListContent(questions)
                }
            }

        }
    }
}

@Composable
private fun ListContent(
    questions: List<Question>,
) {
    var items by remember {
        mutableStateOf(questions)
    }
    LazyColumn {
        item {
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
        }
        items(questions.size) {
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
