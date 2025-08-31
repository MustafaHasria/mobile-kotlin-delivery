package com.ea.eaapp.features.profile.presentation.help_and_support.my_question.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.app.UiText
import com.ea.eaapp.core.component.appbar.CustomAppBarSecondFigure
import com.ea.eaapp.core.component.button.rectangle.CustomRectangleButton
import com.ea.eaapp.core.component.textfield.CustomTextFieldApp
import com.ea.eaapp.core.functions.hideKeyboard
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.profile.presentation.help_and_support.my_question.viewmodel.AddQuestionsEvent
import com.ea.eaapp.features.profile.presentation.help_and_support.my_question.viewmodel.AddQuestionsViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@Composable
fun AddQuestionScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    viewModel: AddQuestionsViewModel = hiltViewModel(),
    paddingValues: PaddingValues,
    coroutineScope: CoroutineScope,
    scaffoldState: ScaffoldState
) {
    val context = LocalContext.current
    val addQuestionsState = viewModel.addQuestionsState.value
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))
    LaunchedEffect(addQuestionsState) {
        when (addQuestionsState) {
            is DataState.Loading -> {
                hideKeyboard(context)
            }
            is DataState.Success -> {
                navController.popBackStack()
                val message = UiText.StringResource(resId = R.string.strQuestionAddedSuccessfully)
                    .asString(context)
                coroutineScope.launch {
                    scaffoldState.snackbarHostState.showSnackbar(message)
                }
                viewModel.onEvent(AddQuestionsEvent.DoneAddQuestion)
            }
            is DataState.Failure -> {
                val message =
                    addQuestionsState.message ?: addQuestionsState.uiText!!.asString(context)
                coroutineScope.launch {
                    scaffoldState.snackbarHostState.showSnackbar(message)
                }
            }
        }
    }
    Content(navController, viewModel, mainViewModel, paddingValues)
}

@Composable
private fun Content(
    navController: NavController,
    viewModel: AddQuestionsViewModel,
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
                title = stringResource(id = R.string.strAddQuestion),
                leadingOnClick = {
                    navController.popBackStack()
                },
                trailingOnClick = {
                    navController.navigate(AppScreen.NotificationsScreen.route)
                }
            )
            //endregion

            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .weight(1.0f),
                horizontalAlignment = Alignment.CenterHorizontally

            ) {
                Spacer(modifier = Modifier.padding(AppMargin.dim8))
                Text(
                    text = stringResource(id = R.string.strSendUsYourQuestionNowAndWeWillGetBackToYouAsSoonAsPossible),
                    style = MaterialTheme.typography.subtitle1,
                    color = Color.Gray,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(AppMargin.dim28),
                    textAlign = TextAlign.Center,
                )


                CustomTextFieldApp(
                    placeholder = stringResource(id = R.string.strQuestion),
                    onValueChange = {
                        viewModel.onEvent(AddQuestionsEvent.QuestionChange(it))
                    },
                    text = viewModel.formState.question,
                    padding = AppMargin.dim16,
                    isText = true,
                    isDone = false,
                    singleLine = false,
                    maxLine = 5,
                    isError = viewModel.formState.questionError != null,
                    errorMessage = viewModel.formState.questionError,
                    height = AppSize.size100
                )

                Spacer(modifier = Modifier.padding(AppMargin.dim8))

                Box(modifier = Modifier.fillMaxWidth()) {
                    if (viewModel.addQuestionsState.value is DataState.Loading) {
                        CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                    } else {
                        CustomRectangleButton(
                            {
                                viewModel.onEvent(AddQuestionsEvent.AddQuestion)
                            },
                            stringResource(id = R.string.strSave), AppMargin.dim20
                        )
                    }
                }


            }

        }
    }
}
