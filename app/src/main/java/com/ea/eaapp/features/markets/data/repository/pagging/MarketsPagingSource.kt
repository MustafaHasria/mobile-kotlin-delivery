package com.ea.eaapp.features.markets.data.repository.pagging

import android.util.Log
import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.ea.eaapp.features.markets.data.data_source.MarketRemoteDataSource
import com.ea.eaapp.features.markets.data.mapper.mapFromListModel44
import com.ea.eaapp.features.markets.domain.model.Market


class MarketsPagingSource(
    private val marketsRemoteDataSource: MarketRemoteDataSource
): PagingSource<Int,Market>() {

    val lat = 32.56234875
    val lon = 30.56234875
    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Market> {
        val currentPage = params.key ?: 1
        return try {
            val response =
                marketsRemoteDataSource.getMarkets(currentPage, lat, lon)
            if (response.data!!.isNotEmpty()) {
                LoadResult.Page(
                    data = response.data.mapFromListModel44(),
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
            Log.d("Tag ",e.message.toString())
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, Market>): Int? {
        return state.anchorPosition
    }
}