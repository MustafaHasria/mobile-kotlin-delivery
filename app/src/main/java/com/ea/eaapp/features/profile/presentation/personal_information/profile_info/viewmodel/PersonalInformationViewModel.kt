package com.ea.eaapp.features.profile.presentation.personal_information.profile_info.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ea.eaapp.core.app.UiText
import com.ea.eaapp.features.auth.domain.usercase.ValidateNameUseCase
import com.ea.eaapp.features.auth.domain.usercase.ValidatePhoneNumberUseCase
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.profile.domain.model.Profile
import com.ea.eaapp.features.profile.domain.model.UpdateProfile
import com.ea.eaapp.features.profile.domain.usecase.GetCustomerProfileUseCase
import com.ea.eaapp.features.profile.domain.usecase.UpdateProfilePhotoUseCase
import com.ea.eaapp.features.profile.domain.usecase.UpdateProfileUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import java.io.File
import javax.inject.Inject

@HiltViewModel
class PersonalInformationViewModel @Inject constructor(
    private val validateNameUseCase: ValidateNameUseCase,
    private val validatePhoneNumberUseCase: ValidatePhoneNumberUseCase,
    private val updateProfileUseCase: UpdateProfileUseCase,
    private val getCustomerProfileUseCase: GetCustomerProfileUseCase,
    private val updateProfilePhotoUseCase: UpdateProfilePhotoUseCase
) : ViewModel() {

    private val _getCustomerProfileState = mutableStateOf<DataState<Profile>>(DataState.Init)
    val getCustomerProfileState: State<DataState<Profile>> = _getCustomerProfileState


    private val _updateCustomerProfileState = mutableStateOf<DataState<Profile>>(DataState.Init)
    val updateCustomerProfileState: State<DataState<Profile>> = _updateCustomerProfileState

    private val _updateProfilePhotoState = mutableStateOf<DataState<Unit>>(DataState.Init)
    val updateProfilePhotoState: State<DataState<Unit>> = _updateProfilePhotoState

    var formState by mutableStateOf(PersonalInformationState())

    init {
        viewModelScope.launch {
            getCustomerProfile()
        }
    }

    fun onEvent(event: PersonalInformationEvent) {
        viewModelScope.launch {
            when (event) {
                is PersonalInformationEvent.PhotoChange -> {
                    formState = formState.copy(photo = event.photo)
                }
                is PersonalInformationEvent.FirstNameChanged -> {
                    formState = formState.copy(firstName = event.firstName)
                    validateFirstName()
                }
                is PersonalInformationEvent.LastNameChanged -> {
                    formState = formState.copy(lastName = event.lastName)
                    validateLastName()
                }
                is PersonalInformationEvent.PhoneNumberChanged -> {
                    formState = formState.copy(phoneNumber = event.phoneNumber)
                    validatePhoneNumber()
                }
                is PersonalInformationEvent.DateOfBrithChanged -> {
                    formState = formState.copy(dateOfBrith = event.dateOfBrith)
                }
                is PersonalInformationEvent.GenderChanged -> {
                    formState = formState.copy(gender = event.gender)
                }
                is PersonalInformationEvent.Submit -> {
                    if (validateFirstName() && validateLastName() && validatePhoneNumber()) {
                        submit()
                    }
                }
                is PersonalInformationEvent.UpdateProfilePhoto -> {
                    updateProfilePhoto(event.file)
                }
                is PersonalInformationEvent.DoneGetCustomerProfile -> {
                    _getCustomerProfileState.value = DataState.Init
                }
                is PersonalInformationEvent.DoneUpdateCustomerProfile -> {
                    _updateCustomerProfileState.value = DataState.Init
                }
                is PersonalInformationEvent.DoneUpdateProfilePhoto -> {
                    _updateProfilePhotoState.value = DataState.Init
                }
            }
        }
    }

    private suspend fun updateProfilePhoto(file: File) {
        val requestImageFile = file.asRequestBody("multipart/form-data".toMediaTypeOrNull())
        val filePart = MultipartBody.Part.createFormData("file", file.name, requestImageFile)
        updateProfilePhotoUseCase.execute(filePart).onEach {
            _updateProfilePhotoState.value = it
            if (it is DataState.Success) {
                getCustomerProfile()
            }
        }.launchIn(viewModelScope)
    }

    private suspend fun getCustomerProfile() {
        getCustomerProfileUseCase.execute(Unit).collect {
            _getCustomerProfileState.value = it
            if (it is DataState.Success) {
                onEvent(PersonalInformationEvent.FirstNameChanged(it.data.firstName))
                onEvent(PersonalInformationEvent.LastNameChanged(it.data.lastName))
                onEvent(PersonalInformationEvent.PhoneNumberChanged(it.data.phoneNumber))
                onEvent(PersonalInformationEvent.DateOfBrithChanged(it.data.dateOfBirth))
                onEvent(PersonalInformationEvent.GenderChanged(it.data.gender))
                onEvent(PersonalInformationEvent.PhotoChange(it.data.profilePictureUrl))
                onEvent(PersonalInformationEvent.DoneGetCustomerProfile)
            }
        }
    }

    private suspend fun submit() {
        updateProfileUseCase.execute(
            UpdateProfile(
                firstName = formState.firstName,
                lastName = formState.lastName,
                phoneNumber = formState.phoneNumber,
                email = formState.email,
                gender = formState.gender,
                dateOfBirth = formState.dateOfBrith,
            )
        ).collect {
            _updateCustomerProfileState.value = it
        }
    }

    private suspend fun validateFirstName(): Boolean {
        val firstNameResult = validateNameUseCase.execute(formState.firstName)
        formState = formState.copy(firstNameError = firstNameResult.errorMessage)
        return firstNameResult.successful
    }

    private suspend fun validateLastName(): Boolean {
        val lastNameResult = validateNameUseCase.execute(formState.lastName)
        formState = formState.copy(lastNameError = lastNameResult.errorMessage)
        return lastNameResult.successful
    }

    private suspend fun validatePhoneNumber(): Boolean {
        val phoneNumberResult = validatePhoneNumberUseCase.execute(formState.phoneNumber)
        formState = formState.copy(phoneNumberError = phoneNumberResult.errorMessage)
        return phoneNumberResult.successful
    }

}

sealed class PersonalInformationEvent {
    data class PhotoChange(val photo: String) : PersonalInformationEvent()
    data class FirstNameChanged(val firstName: String) : PersonalInformationEvent()
    data class LastNameChanged(val lastName: String) : PersonalInformationEvent()
    data class PhoneNumberChanged(val phoneNumber: String) : PersonalInformationEvent()
    data class DateOfBrithChanged(val dateOfBrith: String) : PersonalInformationEvent()
    data class GenderChanged(val gender: Int) : PersonalInformationEvent()
    object Submit : PersonalInformationEvent()
    data class UpdateProfilePhoto(val file: File) : PersonalInformationEvent()
    object DoneGetCustomerProfile : PersonalInformationEvent()
    object DoneUpdateCustomerProfile : PersonalInformationEvent()
    object DoneUpdateProfilePhoto : PersonalInformationEvent()
}

data class PersonalInformationState(
    val photo: String = "",
    val firstName: String = "",
    val firstNameError: UiText? = null,
    val lastName: String = "",
    val lastNameError: UiText? = null,
    val phoneNumber: String = "",
    val phoneNumberError: UiText? = null,
    val email: String = "",
    val dateOfBrith: String = "",
    val gender: Int = 0,
)


