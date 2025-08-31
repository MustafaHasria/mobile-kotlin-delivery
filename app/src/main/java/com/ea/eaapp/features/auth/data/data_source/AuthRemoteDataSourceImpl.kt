package com.ea.eaapp.features.auth.data.data_source

import com.ea.eaapp.api.EAApi
import com.ea.eaapp.core.functions.createPartFromString
import com.ea.eaapp.core.generic.dto.ResponseDto
import com.ea.eaapp.features.auth.data.request.ConfirmByEmailRequestDto
import com.ea.eaapp.features.auth.data.request.LoginRequestDto
import com.ea.eaapp.features.auth.data.request.RegisterRequestDto
import com.ea.eaapp.features.auth.data.request.ResetPasswordRequestDto
import com.ea.eaapp.features.auth.data.response.UserResponseDto
import javax.inject.Inject

class AuthRemoteDataSourceImpl @Inject constructor(
    private val api: EAApi
) : AuthRemoteDataSource {
    override suspend fun login(
        model: LoginRequestDto
    ): ResponseDto<UserResponseDto> {
        return api.login(model = model)
    }

    override suspend fun register(model: RegisterRequestDto): ResponseDto<Unit> {
        return api.register(
            firstName = model.firstName.createPartFromString(),
            lastName = model.lastName.createPartFromString(),
            phoneNumber = model.phoneNumber.createPartFromString(),
            gender = model.gender.toString().createPartFromString(),
            email = model.email.createPartFromString(),
            password = model.password.createPartFromString(),
            dateOfBirth = model.dateOfBirth.createPartFromString()
        )
    }

    override suspend fun confirmEmail(
        model: ConfirmByEmailRequestDto
    ): ResponseDto<UserResponseDto> {
        return api.confirmEmail(model = model)
    }

    override suspend fun validateEmail(email: String): ResponseDto<Unit> {
        return api.validateEmail(email = email)
    }

    override suspend fun confirmPasswordCode(
        model: ConfirmByEmailRequestDto
    ): ResponseDto<Unit> {
        return api.confirmPasswordCode(model = model)
    }

    override suspend fun resetPassword(
        model: ResetPasswordRequestDto
    ): ResponseDto<Unit> {
        return api.resetPassword(model = model)
    }
}