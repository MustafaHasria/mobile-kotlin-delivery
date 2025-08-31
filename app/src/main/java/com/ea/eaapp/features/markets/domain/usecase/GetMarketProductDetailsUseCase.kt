package com.ea.eaapp.features.markets.domain.usecase

import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.markets.domain.model.MarketProduct
import com.ea.eaapp.features.markets.domain.repository.MarketRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetMarketProductDetailsUseCase @Inject constructor(
  private val repository: MarketRepository
):BaseUseCase<String , Flow<DataState<MarketProduct>>> {
    override suspend fun execute(input: String): Flow<DataState<MarketProduct>> {
        return repository.getMarketProductDetails(input)
    }
}