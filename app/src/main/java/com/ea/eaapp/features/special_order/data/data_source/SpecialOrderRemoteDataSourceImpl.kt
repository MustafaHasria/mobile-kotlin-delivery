package com.ea.eaapp.features.special_order.data.data_source

import com.ea.eaapp.api.EAApi
import com.ea.eaapp.core.generic.dto.ResponseDto
import com.ea.eaapp.features.special_order.data.request.AddSpecialOrderRequestDto
import javax.inject.Inject

class SpecialOrderRemoteDataSourceImpl @Inject constructor(
    private val api: EAApi
) : SpecialOrderRemoteDataSource {

    override suspend fun addSpecialOrder(
        token: String,
        model: AddSpecialOrderRequestDto
    ): ResponseDto<String> {
        return api.addSpecialOrder(
            token = token,
            model = model
        )
    }


}