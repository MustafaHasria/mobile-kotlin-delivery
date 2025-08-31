package com.ea.eaapp.features.search.domain

import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.search.domain.model.Search
import com.ea.eaapp.features.search.domain.model.SearchValue
import com.ea.eaapp.features.search.domain.repository.SearchRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class SearchUseCase @Inject constructor(
    private val repository: SearchRepository
) : BaseUseCase<SearchValue, Flow<DataState<List<Search>>>> {
    override suspend fun execute(input: SearchValue): Flow<DataState<List<Search>>> {
        return repository.search(type = input.type, value = input.value)
    }
}