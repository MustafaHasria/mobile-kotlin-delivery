package com.ea.eaapp.features.markets.presentation.market_review.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.ea.eaapp.features.markets.domain.model.MarketReview
import com.ea.eaapp.features.markets.domain.usecase.GetMarketReviewsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch
import javax.inject.Inject



@HiltViewModel
class MarketReviewViewModel @Inject constructor(
    private val getMarketReviewsUseCase: GetMarketReviewsUseCase
) : ViewModel() {

    private val _marketReviewsState: MutableStateFlow<PagingData<MarketReview>> =
        MutableStateFlow(value = PagingData.empty())
    val marketReviewsState: StateFlow<PagingData<MarketReview>> get() = _marketReviewsState

    var formState by mutableStateOf(MarketReviewsState())

    fun onEvent(event: MarketReviewsEvent) {
        viewModelScope.launch {
            when(event) {
                is MarketReviewsEvent.GetMarketReviews -> {
                    getRestaurantReviews(event.marketId)
                }
            }
        }
    }

    private suspend fun getRestaurantReviews(restaurantId: String) {
        viewModelScope.launch {
            getMarketReviewsUseCase.execute(restaurantId)
                .distinctUntilChanged()
                .cachedIn(viewModelScope)
                .collect {
                    _marketReviewsState.value = it
                }
        }
    }
}

sealed class MarketReviewsEvent {
    data class GetMarketReviews(val marketId: String) : MarketReviewsEvent()

}

data class MarketReviewsState(
    val marketId: String = ""
)

