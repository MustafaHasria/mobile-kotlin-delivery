package com.ea.eaapp.features.markets.domain.usecase

import androidx.paging.PagingData
import com.ea.eaapp.core.generic.usecase.BaseUseCase
import com.ea.eaapp.features.markets.domain.model.MarketReview
import com.ea.eaapp.features.markets.domain.repository.MarketRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetMarketReviewsUseCase @Inject constructor(
    private val marketRepository: MarketRepository
):BaseUseCase<String, Flow<PagingData<MarketReview>>> {
    override suspend fun execute(input: String): Flow<PagingData<MarketReview>> {
        return marketRepository.getMarketReview(input)
    }
}