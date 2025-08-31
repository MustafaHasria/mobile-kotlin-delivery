package com.ea.eaapp.features.favorite.data.repository.pagging

import android.util.Log
import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.ea.eaapp.features.favorite.data.data_source.FavoriteRemoteDataSource
import com.ea.eaapp.features.favorite.data.mapper.mapFromListModel2
import com.ea.eaapp.features.favorite.domain.model.FavoriteMarket

class MarketPagingSource(
    private val token: String,
    private val favoriteDataSource: FavoriteRemoteDataSource,
): PagingSource<Int,FavoriteMarket>() {
    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, FavoriteMarket> {
        val currentPage = params.key ?: 0
        return try {
            val response =
                favoriteDataSource.getFavoriteMarket(token , currentPage)
            if (response.data!!.isNotEmpty()) {
                LoadResult.Page(
                    data = response.data.mapFromListModel2(),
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
            Log.d("Tag", e.toString())
            LoadResult.Error(e)
        }
    }


    override fun getRefreshKey(state: PagingState<Int, FavoriteMarket>): Int? {
        return state.anchorPosition
    }

}