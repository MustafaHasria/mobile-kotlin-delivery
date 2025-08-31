package com.ea.eaapp.features.home.data.data_source

import com.ea.eaapp.api.EAApi
import com.ea.eaapp.core.generic.dto.ResponseDto
import com.ea.eaapp.features.home.data.response.AdsResponseDto
import javax.inject.Inject

class HomeRemoteDataSourceImpl @Inject constructor(
    private val api: EAApi
) : HomeRemoteDataSource {
    override suspend fun getAds(): ResponseDto<List<AdsResponseDto>> {
        return api.getAds()
    }
}