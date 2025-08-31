package com.ea.eaapp.features.home.data.data_source

import com.ea.eaapp.core.generic.dto.ResponseDto
import com.ea.eaapp.features.home.data.response.AdsResponseDto

interface HomeRemoteDataSource {

    suspend fun getAds(): ResponseDto<List<AdsResponseDto>>
}