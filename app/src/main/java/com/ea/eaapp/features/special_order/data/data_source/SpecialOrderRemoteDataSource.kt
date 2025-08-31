package com.ea.eaapp.features.special_order.data.data_source

import com.ea.eaapp.core.generic.dto.ResponseDto
import com.ea.eaapp.features.special_order.data.request.AddSpecialOrderRequestDto

interface SpecialOrderRemoteDataSource {

    suspend fun addSpecialOrder(
        token: String,
        model: AddSpecialOrderRequestDto
    ): ResponseDto<String>

}

