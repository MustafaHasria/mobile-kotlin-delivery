package com.ea.eaapp.features.markets.domain.usecase

import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.markets.domain.model.FavoriteRequest
import com.ea.eaapp.features.markets.domain.repository.MarketRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class DeleteFavoriteMarketUseCase @Inject constructor(
    private val repository: MarketRepository
): BaseUseCase<FavoriteRequest, Flow<DataState<Unit>>> {
    override suspend fun execute(input: FavoriteRequest): Flow<DataState<Unit>> {
        return repository.deleteFavoriteMarket(input)
    }
}