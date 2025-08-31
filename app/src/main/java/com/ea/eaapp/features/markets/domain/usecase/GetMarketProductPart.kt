package com.ea.eaapp.features.markets.domain.usecase

import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.markets.domain.model.MarketCategoryRequest
import com.ea.eaapp.features.markets.domain.model.MarketProductPart
import com.ea.eaapp.features.markets.domain.repository.MarketRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetMarketProductPart @Inject constructor(
    private  val marketRepository: MarketRepository
):BaseUseCase<MarketCategoryRequest, Flow<DataState<List<MarketProductPart>>>> {
    override suspend fun execute(input: MarketCategoryRequest): Flow<DataState<List<MarketProductPart>>> {
        return marketRepository.getMarketSubCategoryWithProduct(input)
    }
}