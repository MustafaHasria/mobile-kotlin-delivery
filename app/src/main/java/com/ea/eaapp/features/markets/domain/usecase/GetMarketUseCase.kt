package com.ea.eaapp.features.markets.domain.usecase

import androidx.paging.PagingData
import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.markets.domain.model.Market
import com.ea.eaapp.features.markets.domain.repository.MarketRepository
import com.google.android.gms.maps.model.LatLng
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetMarketUseCase @Inject constructor(
    private val repository: MarketRepository

):BaseUseCase <LatLng, Flow<PagingData<Market>>> {
    override suspend fun execute(input: LatLng): Flow<PagingData<Market>> {
        return repository.getMarkets(input)
    }
}