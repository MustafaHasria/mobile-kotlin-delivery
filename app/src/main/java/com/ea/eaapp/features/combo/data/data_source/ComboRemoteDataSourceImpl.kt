package com.ea.eaapp.features.combo.data.data_source

import com.ea.eaapp.api.EAApi
import com.ea.eaapp.core.functions.createPartFromString
import com.ea.eaapp.core.generic.dto.ResponseDto
import com.ea.eaapp.features.auth.data.request.ConfirmByEmailRequestDto
import com.ea.eaapp.features.auth.data.request.LoginRequestDto
import com.ea.eaapp.features.auth.data.request.RegisterRequestDto
import com.ea.eaapp.features.auth.data.request.ResetPasswordRequestDto
import com.ea.eaapp.features.auth.data.response.UserResponseDto
import com.ea.eaapp.features.combo.data.response.ComboOfferResponseDto
import javax.inject.Inject

class ComboRemoteDataSourceImpl @Inject constructor(
    private val api: EAApi
) : ComboRemoteDataSource {
    override suspend fun getComboOfferById(
        comboOfferId: String
    ): ResponseDto<ComboOfferResponseDto> {
        return api.getComboOfferById(comboOfferId = comboOfferId)
    }

}