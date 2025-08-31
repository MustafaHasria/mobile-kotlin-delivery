package com.ea.eaapp.features.profile.presentation.help_and_support.my_complaints.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ea.eaapp.features.address.domain.model.AddressName
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.profile.domain.model.Complaint
import com.ea.eaapp.features.profile.domain.usecase.GetComplaintsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MyComplaintsViewModel @Inject constructor(
    private val getComplaintsUseCase: GetComplaintsUseCase
) : ViewModel() {
    private val _myComplaintsState = mutableStateOf<DataState<List<Complaint>>>(DataState.Init)
    val myComplaintsState: State<DataState<List<Complaint>>> = _myComplaintsState

    fun onEvent(event: MyComplaintsEvent) {
        viewModelScope.launch {
            when (event) {
                is MyComplaintsEvent.GetMyComplaints -> {
                    getComplaints()
                }
                is MyComplaintsEvent.DoneMyComplaints -> {
                }
            }
        }
    }

    private suspend fun getComplaints() {
        getComplaintsUseCase.execute(Unit).onEach {
            _myComplaintsState.value = it
        }.launchIn(viewModelScope)
    }

}

sealed class MyComplaintsEvent {
    object GetMyComplaints : MyComplaintsEvent()
    object DoneMyComplaints : MyComplaintsEvent()
}

data class MyComplaintsState(
    val isOpenDeleteDialog: Boolean = false,
    val data: List<AddressName> = listOf(),
    val isDialogOpen: Boolean = false
)