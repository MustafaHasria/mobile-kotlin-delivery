package com.ea.eaapp.features.favorite.domain.usecase

import androidx.paging.PagingData
import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.favorite.domain.model.FavoriteMarket
import com.ea.eaapp.features.favorite.domain.repository.FavoriteRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetFavoriteMarketUseCase @Inject constructor(
    private val repository: FavoriteRepository
) : BaseUseCase<Unit, Flow<PagingData<FavoriteMarket>>> {
    override suspend fun execute(input: Unit): Flow<PagingData<FavoriteMarket>> {
        return repository.getFavoriteMarkets()
    }
}