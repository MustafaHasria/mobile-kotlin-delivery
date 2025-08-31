package com.ea.eaapp.features.address.presentation.saved_addresses.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ea.eaapp.features.address.domain.model.AddressName
import com.ea.eaapp.features.address.domain.usecase.DeleteAddressUseCase
import com.ea.eaapp.features.address.domain.usecase.GetUseAddressesUseCase
import com.ea.eaapp.features.common.state_render.DataState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SavedAddressViewModel @Inject constructor(
    private val getUserAddressesUseCase: GetUseAddressesUseCase,
    private val deleteAddressUseCase: DeleteAddressUseCase,
) : ViewModel() {
    private val _addressesState = mutableStateOf<DataState<List<AddressName>>>(DataState.Init)
    val addressesState: State<DataState<List<AddressName>>> = _addressesState

    private val _deleteAddressState = mutableStateOf<DataState<Unit>>(DataState.Init)
    val deleteAddressState: State<DataState<Unit>> = _deleteAddressState

    var formState by mutableStateOf(SavedAddressState())

    fun onEvent(event: SavedAddressEvent) {
        viewModelScope.launch {
            when (event) {
                is SavedAddressEvent.DialogOpen -> {
                    formState = formState.copy(isDialogOpen = event.isDialogOpen)
                }
                is SavedAddressEvent.DeleteAddress -> {
                    deleteAddress(event.id)
                }
                is SavedAddressEvent.GetAddresses -> {
                    getAddresses()
                }
            }
        }
    }

    private suspend fun getAddresses() {
        getUserAddressesUseCase.execute(Unit).collect {
            _addressesState.value = it
        }
    }

    private suspend fun deleteAddress(id: String) {
        deleteAddressUseCase.execute(id).collect {
            _deleteAddressState.value = it
        }
    }

}

sealed class SavedAddressEvent {
    data class DialogOpen(val isDialogOpen: Boolean) : SavedAddressEvent()
    data class DeleteAddress(val id: String) : SavedAddressEvent()
    object GetAddresses : SavedAddressEvent()
    object DoneDeleteAddress : SavedAddressEvent()
}

data class SavedAddressState(
    val isOpenDeleteDialog: Boolean = false,
    val data: List<AddressName> = listOf(),
    val isDialogOpen: Boolean = false
//    val isLoading: Boolean = false,
//    val isError: Boolean = false,
//    val errorMessage: String? = null,
//    val done: Boolean = false
)