package com.ea.eaapp.features.profile.presentation.help_and_support.my_question.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ea.eaapp.features.address.domain.model.AddressName
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.profile.domain.model.Question
import com.ea.eaapp.features.profile.domain.usecase.GetQuestionsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

// Step 08
@HiltViewModel
class MyQuestionsViewModel @Inject constructor(
    private val getQuestionsUseCase: GetQuestionsUseCase
) : ViewModel() {
    private val _myQuestionsState = mutableStateOf<DataState<List<Question>>>(DataState.Init)
        val myQuestionsState: State<DataState<List<Question>>> = _myQuestionsState

    fun onEvent(event: MyQuestionsEvent) {
        viewModelScope.launch {
            when (event) {
                is MyQuestionsEvent.GetQuestions -> {
                    getQuestions()
                }
                is MyQuestionsEvent.DoneQuestions -> {
                }
            }
        }
    }

    private suspend fun getQuestions() {
        getQuestionsUseCase.execute(Unit).onEach {
            _myQuestionsState.value = it
        }.launchIn(viewModelScope)
    }

}

sealed class MyQuestionsEvent {
    object GetQuestions : MyQuestionsEvent()
    object DoneQuestions : MyQuestionsEvent()
}

data class MyQuestionsState(
    val isOpenDeleteDialog: Boolean = false,
    val data: List<AddressName> = listOf(),
    val isDialogOpen: Boolean = false
)