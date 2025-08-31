package com.ea.eaapp.features.search.data.data_source

import com.ea.eaapp.core.generic.dto.ResponseDto
import com.ea.eaapp.features.search.data.response.SearchResponseDto

interface SearchRemoteDataSource {

    suspend fun searchRestaurants(value: String): ResponseDto<List<SearchResponseDto>>

    suspend fun searchMarkets(value: String): ResponseDto<List<SearchResponseDto>>
}

