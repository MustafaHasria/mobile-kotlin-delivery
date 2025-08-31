package com.ea.eaapp.features.address.presentation.add_address.viewmodel

import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ea.eaapp.core.app.Constants
import com.ea.eaapp.core.app.UiText
import com.ea.eaapp.features.address.domain.model.AddAddress
import com.ea.eaapp.features.address.domain.usecase.AddAddressUseCase
import com.ea.eaapp.features.common.state_render.DataState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject
import com.ea.eaapp.R
import com.ea.eaapp.features.address.domain.model.AddressDetails
import com.ea.eaapp.features.address.domain.model.UpdateAddress
import com.ea.eaapp.features.address.domain.usecase.GetAddressDetailsUseCase
import com.ea.eaapp.features.address.domain.usecase.UpdateAddressUseCase
import com.ea.eaapp.features.auth.domain.usercase.ValidatePhoneNumberUseCase
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach

@HiltViewModel
class AddNewAddressViewModel @Inject constructor(
    private val addAddressUseCase: AddAddressUseCase,
    private val updateAddressUseCase: UpdateAddressUseCase,
    private val getAddressDetailsUseCase: GetAddressDetailsUseCase,
) : ViewModel() {
    private val _addressState = mutableStateOf<DataState<Unit>>(DataState.Init)
    val addressState: State<DataState<Unit>> = _addressState

    private val _addressDetailsState = mutableStateOf<DataState<AddressDetails>>(DataState.Init)
    val addressDetailsState: State<DataState<AddressDetails>> = _addressDetailsState

    var formState by mutableStateOf(AddAddressState())

    fun onEvent(event: AddAddressEvent) {
        viewModelScope.launch {
            when (event) {
                is AddAddressEvent.AddressNameChanged -> {
                    formState = formState.copy(addressName = event.addressName)
                    validateAddressName()
                }
                is AddAddressEvent.AreaChanged -> {
                    formState = formState.copy(area = event.area)
                    validateArea()
                }
                is AddAddressEvent.BuildingChanged -> {
                    formState = formState.copy(building = event.building)
                    validateBuilding()
                }
                is AddAddressEvent.FloorChanged -> {
                    formState = formState.copy(floor = event.floor)
                    validateFloor()
                }
                is AddAddressEvent.ApartmentChanged -> {
                    formState = formState.copy(apartment = event.apartment)
                    validateApartment()
                }
                is AddAddressEvent.LandMarkChanged -> {
                    formState = formState.copy(landmark = event.landmark)
                    validateLandMark()
                }
                is AddAddressEvent.PhoneNumberChanged -> {
                    formState = formState.copy(phoneNumber = event.phoneNumber)
                }
                is AddAddressEvent.AddAddress -> {
                    if (
                        validateAddressName() || validateArea()
                        || validateBuilding() || validateFloor() ||
                        validateApartment() || validateLandMark()
                    ) {
                        addAddress()
                    }
                }
                is AddAddressEvent.GetAddressDetails -> {
                    getAddressDetails(event.addressId)
                }
                is AddAddressEvent.UpdateAddressDetails -> {
                    updateAddress(event.addressId)
                }
            }
        }
    }

    private suspend fun addAddress() {
        addAddressUseCase.execute(
            AddAddress(
                latitude = 30.215,
                longitude = 30.215,
                floor = formState.floor,
                building = formState.building,
                apartment = formState.apartment,
                nearTo = formState.landmark,
                addressPhoneNumber = formState.phoneNumber,
                name = formState.addressName,
                role = Constants.USER_ROLE_CUSTOMER,
            )
        ).onEach {
            _addressState.value = it
        }.launchIn(viewModelScope)
    }

    private suspend fun updateAddress(addressId: String) {
        updateAddressUseCase.execute(
            UpdateAddress(
                id = addressId,
                latitude = 30.215,
                longitude = 30.215,
                floor = formState.floor,
                building = formState.building,
                apartment = formState.apartment,
                nearTo = formState.landmark,
                addressPhoneNumber = formState.phoneNumber,
                name = formState.addressName,
                role = Constants.USER_ROLE_CUSTOMER,
            )
        ).onEach {
            _addressState.value = it
        }.launchIn(viewModelScope)
    }

    private suspend fun getAddressDetails(addressId: String) {
        getAddressDetailsUseCase.execute(addressId).onEach {
            _addressDetailsState.value = it
            if (it is DataState.Success) {
                onEvent(AddAddressEvent.AddressNameChanged(it.data.name))
                onEvent(AddAddressEvent.AreaChanged("m"))
                onEvent(AddAddressEvent.BuildingChanged(it.data.building))
                onEvent(AddAddressEvent.FloorChanged(it.data.floor))
                onEvent(AddAddressEvent.ApartmentChanged(it.data.apartment))
                onEvent(AddAddressEvent.ApartmentChanged(it.data.apartment))
                onEvent(AddAddressEvent.LandMarkChanged(it.data.nearTo))
                onEvent(AddAddressEvent.PhoneNumberChanged(it.data.addressPhoneNumber))
            }
        }.launchIn(viewModelScope)
    }

    private fun validateAddressName(): Boolean {
        val addressNameError = if (formState.addressName.isEmpty())
            UiText.StringResource(resId = R.string.strTheAddressNameCanNotBeBlank)
        else null
        formState = formState.copy(addressNameError = addressNameError)
        return addressNameError == null
    }

    private fun validateArea(): Boolean {
        val areaError = if (formState.area.isEmpty())
            UiText.StringResource(resId = R.string.strTheAreaCanNotBeBlank)
        else null
        formState = formState.copy(areaError = areaError)
        return areaError == null
    }

    private fun validateBuilding(): Boolean {
        val buildingError = if (formState.building.isEmpty())
            UiText.StringResource(resId = R.string.strTheBuildingCanNotBeBlank)
        else null
        formState = formState.copy(buildingError = buildingError)
        return buildingError == null
    }

    private fun validateFloor(): Boolean {
        val floorError = if (formState.floor.isEmpty())
            UiText.StringResource(resId = R.string.strTheFloorCanNotBeBlank)
        else null
        formState = formState.copy(floorError = floorError)
        return floorError == null
    }

    private fun validateApartment(): Boolean {
        val apartmentError = if (formState.apartment.isEmpty())
            UiText.StringResource(resId = R.string.strTheApartmentCanNotBeBlank)
        else null
        formState = formState.copy(apartmentError = apartmentError)
        return apartmentError == null
    }

    private fun validateLandMark(): Boolean {
        val landMarkError = if (formState.landmark.isEmpty())
            UiText.StringResource(resId = R.string.strTheAddressNameCanNotBeBlank)
        else null
        formState = formState.copy(landmarkError = landMarkError)
        return landMarkError == null
    }

}

sealed class AddAddressEvent {
    data class AddressNameChanged(val addressName: String) : AddAddressEvent()
    data class AreaChanged(val area: String) : AddAddressEvent()
    data class BuildingChanged(val building: String) : AddAddressEvent()
    data class FloorChanged(val floor: String) : AddAddressEvent()
    data class ApartmentChanged(val apartment: String) : AddAddressEvent()
    data class LandMarkChanged(val landmark: String) : AddAddressEvent()
    data class PhoneNumberChanged(val phoneNumber: String) : AddAddressEvent()
    object AddAddress : AddAddressEvent()
    data class GetAddressDetails(val addressId: String) : AddAddressEvent()
    data class UpdateAddressDetails(val addressId: String) : AddAddressEvent()

}

data class AddAddressState(
    val addressName: String = "",
    val addressNameError: UiText? = null,
    val area: String = "",
    val areaError: UiText? = null,
    val building: String = "",
    val buildingError: UiText? = null,
    val floor: String = "",
    val floorError: UiText? = null,
    val apartment: String = "",
    val apartmentError: UiText? = null,
    val landmark: String = "",
    val landmarkError: UiText? = null,
    val phoneNumber: String = "",
    val phoneNumberError: UiText? = null,
)