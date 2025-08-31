package com.ea.eaapp.features.markets.data.repository.pagging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.ea.eaapp.features.markets.data.data_source.MarketRemoteDataSource
import com.ea.eaapp.features.markets.data.mapper.mapFromListModel9
import com.ea.eaapp.features.markets.domain.model.MarketReview
import com.ea.eaapp.features.restaurant.data.mapper.mapFromListModel4



class MarketReviewsPagingSource(
    private val marketId: String,
    private val marketRemoteDataSource: MarketRemoteDataSource,
) : PagingSource<Int, MarketReview>() {
    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, MarketReview> {
        val currentPage = params.key ?: 1
        return try {
            val response = marketRemoteDataSource.getMarketReview(marketId,currentPage)
            if (response.data!!.isNotEmpty()) {
                LoadResult.Page(
                    data = response.data.mapFromListModel9(),
                    prevKey = if (currentPage == 1) null else currentPage - 1,
                    nextKey = if (response.data.isEmpty()) null else currentPage + 1
                )
            } else {
                LoadResult.Page(
                    data = emptyList(),
                    prevKey = null,
                    nextKey = null
                )
            }
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, MarketReview>): Int? {
        return state.anchorPosition
    }
}