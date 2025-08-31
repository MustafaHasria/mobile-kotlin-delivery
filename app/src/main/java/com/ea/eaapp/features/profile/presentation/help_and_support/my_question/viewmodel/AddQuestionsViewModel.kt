package com.ea.eaapp.features.profile.presentation.help_and_support.my_question.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ea.eaapp.R
import com.ea.eaapp.core.app.UiText
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.profile.domain.model.AddQuestion
import com.ea.eaapp.features.profile.domain.usecase.AddQuestionUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddQuestionsViewModel @Inject constructor(
    private val addQuestionUseCase: AddQuestionUseCase
) : ViewModel() {
    private val _addQuestionsState = mutableStateOf<DataState<Unit>>(DataState.Init)
    val addQuestionsState: State<DataState<Unit>> = _addQuestionsState

    var formState by mutableStateOf(AddQuestionsState())

    fun onEvent(event: AddQuestionsEvent) {
        viewModelScope.launch {
            when (event) {
                is AddQuestionsEvent.QuestionChange -> {
                    formState = formState.copy(question = event.question)
                    validateQuestion()
                }
                is AddQuestionsEvent.AddQuestion -> {
                    if (validateQuestion()) {
                        addQuestions()
                    }
                }
                is AddQuestionsEvent.DoneAddQuestion -> {
                    formState = AddQuestionsState()
                    _addQuestionsState.value = DataState.Init
                }
            }
        }
    }

    private suspend fun addQuestions() {
        addQuestionUseCase.execute(
            AddQuestion(
                question = formState.question
            )
        ).onEach {
            _addQuestionsState.value = it
        }.launchIn(viewModelScope)
    }

    private fun validateQuestion(): Boolean {
        //
        val questionError =
            if (formState.question.isEmpty())
                UiText.StringResource(resId = R.string.strTheQuestionCanNotBeBlank)
            else if (formState.question.length >= 250)
                UiText.StringResource(resId = R.string.strTheQuestionShouldNotExceed250Characters)
            else null
        formState = formState.copy(questionError = questionError)
        return formState.question.isNotEmpty()
    }

}

sealed class AddQuestionsEvent {
    data class QuestionChange(val question: String) : AddQuestionsEvent()
    object AddQuestion : AddQuestionsEvent()
    object DoneAddQuestion : AddQuestionsEvent()
}

data class AddQuestionsState(
    val question: String = "",
    val questionError: UiText? = null
)