package com.ea.eaapp.features.search.data.data_source

import com.ea.eaapp.api.EAApi
import com.ea.eaapp.core.generic.dto.ResponseDto
import com.ea.eaapp.features.search.data.response.SearchResponseDto
import javax.inject.Inject

class SearchRemoteDataSourceImpl @Inject constructor(
    private val api: EAApi
): SearchRemoteDataSource {

    override suspend fun searchRestaurants(
        value: String
    ): ResponseDto<List<SearchResponseDto>> {
       return api.searchRestaurants(value = value)
    }

    override suspend fun searchMarkets(
        value: String
    ): ResponseDto<List<SearchResponseDto>> {
        return api.searchMarkets(value = value)
    }

}

