package com.ea.eaapp.features.restaurant.data.repository.pagging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.ea.eaapp.features.restaurant.data.data_source.RestaurantRemoteDataSource
import com.ea.eaapp.features.restaurant.data.mapper.mapFromListModel
import com.ea.eaapp.features.restaurant.domain.model.Restaurant

class RestaurantsPagingSource(
    private val restaurantRemoteDataSource: RestaurantRemoteDataSource,
) : PagingSource<Int, Restaurant>() {
    val lat = 32.56234875
    val lon = 30.56234875
    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Restaurant> {
        val currentPage = params.key ?: 1
        return try {
            val response =
                restaurantRemoteDataSource.getRestaurants(currentPage, lat, lon)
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
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, Restaurant>): Int? {
        return state.anchorPosition
    }
}