package com.ea.eaapp.features.restaurant.presentation.restaurant_review.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.ea.eaapp.features.restaurant.domain.model.RestaurantReview
import com.ea.eaapp.features.restaurant.domain.usecase.GetRestaurantReviewsUseCase
import com.ea.eaapp.features.restaurant.presentation.restaurants.viewmodel.RestaurantsState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RestaurantReviewsViewModel @Inject constructor(
    private val getRestaurantReviewsUseCase: GetRestaurantReviewsUseCase
) : ViewModel() {
    private val _restaurantReviewsState: MutableStateFlow<PagingData<RestaurantReview>> =
        MutableStateFlow(value = PagingData.empty())
    val restaurantReviewsState: StateFlow<PagingData<RestaurantReview>> get() = _restaurantReviewsState

    var formState by mutableStateOf(RestaurantReviewsState())

    fun onEvent(event: RestaurantReviewsEvent) {
        viewModelScope.launch {
            when(event) {
                is RestaurantReviewsEvent.GetRestaurantReviews -> {
                    getRestaurantReviews(event.restaurantId)
                }
            }
        }
    }

    private suspend fun getRestaurantReviews(restaurantId: String) {
        viewModelScope.launch {
            getRestaurantReviewsUseCase.execute(restaurantId)
                .distinctUntilChanged()
                .cachedIn(viewModelScope)
                .collect {
                    _restaurantReviewsState.value = it
                }
        }
    }
}

sealed class RestaurantReviewsEvent {
    data class GetRestaurantReviews(val restaurantId: String) : RestaurantReviewsEvent()
}

data class RestaurantReviewsState(
    val restaurantId: String = ""
)