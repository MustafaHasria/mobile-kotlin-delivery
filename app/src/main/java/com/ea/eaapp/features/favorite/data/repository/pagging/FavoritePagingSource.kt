package com.ea.eaapp.features.favorite.data.repository.pagging

import android.util.Log
import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.ea.eaapp.features.favorite.data.data_source.FavoriteRemoteDataSource
import com.ea.eaapp.features.favorite.data.mapper.mapFromListModel
import com.ea.eaapp.features.favorite.domain.model.Restaurant
class FavoritePagingSource(
    private val token: String,
    private val favoriteDataSource: FavoriteRemoteDataSource,
    ) : PagingSource<Int,Restaurant>() {
    override suspend fun load(params: LoadParams<Int>): LoadResult<Int,Restaurant> {
        val currentPage = params.key ?: 0
        return try {
            val response =
                favoriteDataSource.getFavoriteRestaurant(token , currentPage)
            if (response.data!!.isNotEmpty()) {
                LoadResult.Page(
                    data = response.data.mapFromListModel(),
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
            Log.d("Tag" , e.message.toString())
            LoadResult.Error(e)
        }
    }


    override fun getRefreshKey(state: PagingState<Int, Restaurant>): Int? {
        return state.anchorPosition
    }
}