package com.ea.eaapp.features.markets.domain.usecase

import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.markets.domain.model.MarketDetails
import com.ea.eaapp.features.markets.domain.model.MarketRequest
import com.ea.eaapp.features.markets.domain.repository.MarketRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetMarketDetailsUseCase @Inject constructor(
    private val repository: MarketRepository
): BaseUseCase<MarketRequest, Flow<DataState<MarketDetails>>>{
    override suspend fun execute(input: MarketRequest): Flow<DataState<MarketDetails>> {
        return repository.getMarketDetails(input)
    }

}