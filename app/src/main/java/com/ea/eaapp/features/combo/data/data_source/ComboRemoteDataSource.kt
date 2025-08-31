package com.ea.eaapp.features.combo.data.data_source

import com.ea.eaapp.core.generic.dto.ResponseDto
import com.ea.eaapp.features.combo.data.response.ComboOfferResponseDto

interface ComboRemoteDataSource {
    suspend fun getComboOfferById(comboOfferId: String): ResponseDto<ComboOfferResponseDto>
}

