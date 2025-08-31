package com.ea.eaapp.features.markets.domain.usecase

import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.markets.domain.model.MarketCategory
import com.ea.eaapp.features.markets.domain.repository.MarketRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetMarketCategory @Inject constructor(
    private val repository: MarketRepository
): BaseUseCase <String,Flow<DataState<List<MarketCategory>>>>{
    override suspend fun execute(input: String): Flow<DataState<List<MarketCategory>>> {
        return repository.getMarketCategoryByMarketId(input)
    }
}