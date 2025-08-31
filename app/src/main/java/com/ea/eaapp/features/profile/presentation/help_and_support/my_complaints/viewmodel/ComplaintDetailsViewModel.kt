package com.ea.eaapp.features.profile.presentation.help_and_support.my_complaints.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.profile.domain.model.ComplaintDetails
import com.ea.eaapp.features.profile.domain.usecase.GetComplaintDetailsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ComplaintDetailsViewModel @Inject constructor(
    private val getComplaintDetailsUseCase: GetComplaintDetailsUseCase
) : ViewModel() {
    private val _complaintDetailsState = mutableStateOf<DataState<ComplaintDetails>>(DataState.Init)
    val complaintDetailsState: State<DataState<ComplaintDetails>> = _complaintDetailsState

    fun onEvent(event: ComplaintDetailsEvent) {
        viewModelScope.launch {
            when (event) {
                is ComplaintDetailsEvent.GetComplaintDetails -> {
                    getComplaintDetails(event.complaintId)
                }
            }
        }
    }

    private suspend fun getComplaintDetails(complaintId: String) {
        getComplaintDetailsUseCase.execute(complaintId).onEach {
            _complaintDetailsState.value = it
        }.launchIn(viewModelScope)
    }

}

sealed class ComplaintDetailsEvent {
    data class GetComplaintDetails(val complaintId: String) : ComplaintDetailsEvent()
}

data class ComplaintDetailsState(
    val isOpenDeleteDialog: Boolean = false,
)