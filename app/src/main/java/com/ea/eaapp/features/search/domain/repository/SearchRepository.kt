package com.ea.eaapp.features.search.domain.repository

import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.search.domain.model.Search
import kotlinx.coroutines.flow.Flow

interface SearchRepository {
    suspend fun search(type: Int, value: String): Flow<DataState<List<Search>>>

}