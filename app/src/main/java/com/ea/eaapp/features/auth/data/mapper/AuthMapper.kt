package com.ea.eaapp.features.auth.data.mapper

import com.ea.eaapp.core.functions.orEmpty
import com.ea.eaapp.features.auth.data.request.ConfirmByEmailRequestDto
import com.ea.eaapp.features.auth.data.request.LoginRequestDto
import com.ea.eaapp.features.auth.data.request.RegisterRequestDto
import com.ea.eaapp.features.auth.data.request.ResetPasswordRequestDto
import com.ea.eaapp.features.auth.data.response.UserResponseDto
import com.ea.eaapp.features.auth.domain.model.*

fun ConfirmByEmailRequestDto.mapFromModel() = ConfirmByEmail(
    email = this.email,
    verifyCode = this.verifyCode,
    isEmailUpdated = this.isEmailUpdated
)

fun ConfirmByEmail.mapFromDomain() = ConfirmByEmailRequestDto(
    email = this.email,
    verifyCode = this.verifyCode,
    isEmailUpdated = this.isEmailUpdated
)

fun LoginRequestDto.mapFromModel() = Login(
    email = this.email,
    password = this.password,
)

fun Login.mapFromDomain() = LoginRequestDto(
    email = this.email,
    password = this.password,
)

fun RegisterRequestDto.mapFromModel() = Register(
    firstName = this.firstName,
    lastName = this.lastName,
    phoneNumber = this.phoneNumber,
    gender = this.gender,
    email = this.email,
    password = this.password,
    dateOfBirth = this.dateOfBirth,
    profilePicture = this.profilePicture
)

fun Register.mapFromDomain() = RegisterRequestDto(
    firstName = this.firstName,
    lastName = this.lastName,
    phoneNumber = this.phoneNumber,
    gender = this.gender,
    email = this.email,
    password = this.password,
    dateOfBirth = this.dateOfBirth,
    profilePicture = this.profilePicture
)

fun ResetPasswordRequestDto.mapFromModel() = ResetPassword(
    email = this.email,
    password = this.password,
    role = this.role
)

fun ResetPassword.mapFromDomain() = ResetPasswordRequestDto(
    email = this.email,
    password = this.password,
    role = this.role
)

// region User

fun UserResponseDto.mapFromModel() = User(
    id = this.id,
    token = this.token,
    firstName = this.firstName,
    lastName = this.lastName,
    email = this.email,
    phoneNumber = this.phoneNumber,
    profilePictureUrl = this.profilePictureUrl.orEmpty()
)

fun User.mapFromDomain() = UserResponseDto(
    id = this.id,
    token = this.token,
    firstName = this.firstName,
    lastName = this.lastName,
    email = this.email,
    phoneNumber = this.phoneNumber,
    profilePictureUrl = this.profilePictureUrl
)

fun List<UserResponseDto>.mapFromListModel(): List<User> {
    return this.map {
        it.mapFromModel()
    }
}

fun List<User>.mapFromListDomain(): List<UserResponseDto> {
    return this.map {
        it.mapFromDomain()
    }
}

//endregion1
