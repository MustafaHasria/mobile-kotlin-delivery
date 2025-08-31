package com.ea.eaapp.features.auth.data.data_source

import com.ea.eaapp.core.generic.dto.ResponseDto
import com.ea.eaapp.features.auth.data.request.ConfirmByEmailRequestDto
import com.ea.eaapp.features.auth.data.request.LoginRequestDto
import com.ea.eaapp.features.auth.data.request.RegisterRequestDto
import com.ea.eaapp.features.auth.data.request.ResetPasswordRequestDto
import com.ea.eaapp.features.auth.data.response.UserResponseDto


interface AuthRemoteDataSource {
    suspend fun login(model: LoginRequestDto): ResponseDto<UserResponseDto>

    suspend fun register(model: RegisterRequestDto): ResponseDto<Unit>

    suspend fun confirmEmail(
        model: ConfirmByEmailRequestDto
    ): ResponseDto<UserResponseDto>

    suspend fun validateEmail(email: String): ResponseDto<Unit>

    suspend fun confirmPasswordCode(
        model: ConfirmByEmailRequestDto
    ): ResponseDto<Unit>

    suspend fun resetPassword(model: ResetPasswordRequestDto): ResponseDto<Unit>

}

