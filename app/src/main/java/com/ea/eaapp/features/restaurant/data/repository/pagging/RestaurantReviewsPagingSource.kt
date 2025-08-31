package com.ea.eaapp.features.restaurant.data.repository.pagging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.ea.eaapp.features.restaurant.data.data_source.RestaurantRemoteDataSource
import com.ea.eaapp.features.restaurant.data.mapper.mapFromListModel4
import com.ea.eaapp.features.restaurant.domain.model.RestaurantReview

class RestaurantReviewsPagingSource(
    private val restaurantId: String,
    private val restaurantRemoteDataSource: RestaurantRemoteDataSource,
) : PagingSource<Int, RestaurantReview>() {
    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, RestaurantReview> {
        val currentPage = params.key ?: 1
        return try {
            val response = restaurantRemoteDataSource.getRestaurantReviews(currentPage, restaurantId)
            if (response.data!!.isNotEmpty()) {
                LoadResult.Page(
                    data = response.data.mapFromListModel4(),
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

    override fun getRefreshKey(state: PagingState<Int, RestaurantReview>): Int? {
        return state.anchorPosition
    }
}