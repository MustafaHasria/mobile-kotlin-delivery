package com.ea.eaapp.features.profile.presentation.help_and_support.faqs.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ea.eaapp.features.address.domain.model.AddressName
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.profile.domain.model.Question
import com.ea.eaapp.features.profile.domain.usecase.GetFAQsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FAQsViewModel @Inject constructor(
    private val getFAQsUseCase: GetFAQsUseCase
) : ViewModel() {
    private val _faqsState = mutableStateOf<DataState<List<Question>>>(DataState.Init)
    val faqsState: State<DataState<List<Question>>> = _faqsState

    init {
        onEvent(FAQsEvent.GetFAQs)
    }

    fun onEvent(event: FAQsEvent) {
        viewModelScope.launch {
            when (event) {
                is FAQsEvent.GetFAQs -> {
                    getFAQs()
                }
                is FAQsEvent.DoneFAQs -> {
                }
            }
        }
    }

    private suspend fun getFAQs() {
        getFAQsUseCase.execute(Unit).onEach {
            _faqsState.value = it
        }.launchIn(viewModelScope)
    }

}

sealed class FAQsEvent {
    object GetFAQs : FAQsEvent()
    object DoneFAQs : FAQsEvent()
}

data class FAQsState(
    val isOpenDeleteDialog: Boolean = false,
    val data: List<AddressName> = listOf(),
    val isDialogOpen: Boolean = false
)