package com.ea.eaapp.features.markets.presentation.market_details.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.markets.data.response.MarketProductPartResponseDto
import com.ea.eaapp.features.markets.domain.model.*
import com.ea.eaapp.features.markets.domain.usecase.GetMarketCategory
import com.ea.eaapp.features.markets.domain.usecase.GetMarketDetailsUseCase
import com.ea.eaapp.features.markets.domain.usecase.GetMarketProductPart
import com.ea.eaapp.features.markets.domain.usecase.GetMarketSubCategoryUseCase
import com.ea.eaapp.features.order.presentation.viewmodel.OrderHistoryOnEvent
import com.ea.eaapp.features.restaurant.presentation.restaurant_details.viewmodel.RestaurantDetailsEvent
import com.google.android.gms.maps.model.LatLng
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MarketDetailsViewModel @Inject constructor(
    private val getMarketDetailsUseCase: GetMarketDetailsUseCase,
    private val getMarketCategoryUseCase: GetMarketCategory,
    private val getMarketSubCategoryUseCase: GetMarketSubCategoryUseCase,
    private val getMarketProductPart: GetMarketProductPart,
):ViewModel() {

    val observeScrollerLazyColumn = MutableLiveData(0)

    private val _marketDetailsState = mutableStateOf<DataState<MarketDetails>>(DataState.Init)
    val marketDetailsState : State<DataState<MarketDetails>> = _marketDetailsState

    private val _marketCategoryState = mutableStateOf<DataState<List<MarketCategory>>>(DataState.Init)
    val marketCategoryState : State<DataState<List<MarketCategory>>> = _marketCategoryState

    private val _marketSubCategoryState = mutableStateOf<DataState<List<MarketSubCategory>>>(DataState.Init)
    val marketSubCategoryState: State<DataState<List<MarketSubCategory>>> = _marketSubCategoryState

    private val _marketProductPartState = mutableStateOf<DataState<List<MarketProductPart>>>(DataState.Init)
    val marketProductPartState: State<DataState<List<MarketProductPart>>> = _marketProductPartState

    var formState by mutableStateOf(MarketDetailsState())

    init {

    }

    fun onEvent(event : MarketDetailsEvent){
        viewModelScope.launch {
            when(event){
                is MarketDetailsEvent.ChangeName ->{
                    formState = formState.copy(name = event.name)
                }
                is MarketDetailsEvent.ChangeList ->{
                    formState = formState.copy(listProduct = event.listProduct)
                }
                is MarketDetailsEvent.ChangeListGrid ->{
                    formState = formState.copy(listProductGrid = event.listProductGrid)
                }
                is MarketDetailsEvent.SetMarketId ->{
                    formState = formState.copy(marketId = event.marketId)
                }
                is MarketDetailsEvent.SetCategories ->{
                    formState = formState.copy(categories = event.categories)
                }
                is MarketDetailsEvent.SetProductId ->{
                    formState = formState.copy(productId = event.productId)
                }
                is MarketDetailsEvent.ModeChanged -> {
                    formState = formState.copy(mode = event.mode)
                }
                is MarketDetailsEvent.ModeOneChanged -> {
                    formState = formState.copy(modeOne = event.modeOne)
                }
                is MarketDetailsEvent.DataChange -> {
                    formState = formState.copy(latLng = event.latLng)
                }
                is MarketDetailsEvent.GetMarketDetails->{
                    getMarketDetails(event.marketId)
                }
                is MarketDetailsEvent.GetMarketProductPart->{
                    getMarketProductPart(event.categoryId)
                }
                is MarketDetailsEvent.GetMarketSubCategory->{
                    getMarketSubCategory(event.categoryId)
                }
                is MarketDetailsEvent.GetMarketCategory->{
                    getMarketCategory(event.marketId)
                }
                is MarketDetailsEvent.OpenWorkTimeBottomSheetChange -> {
                    formState = formState.copy(isOpenWorkTimeBottomSheet = event.isOpenWorkTimeBottomSheet)
                }
                is MarketDetailsEvent.OpenReviewsBottomSheetChange -> {
                    formState = formState.copy(isOpenReviewsBottomSheet = event.isOpenReviewsBottomSheet)
                }
                is MarketDetailsEvent.OpenProductDetailsBottomSheetChange -> {
                    formState = formState.copy(isOpenProductDetailsBottomSheet = event.isOpenProductDetailsBottomSheet)
                }
                is MarketDetailsEvent.OpenCategoryBottomSheetChange -> {
                    formState = formState.copy(isOpenCategoryBottomSheet = event.isOpenCategoryBottomSheet)
                }
            }
        }
    }

    private suspend fun getMarketDetails(marketId: String){
        getMarketDetailsUseCase.execute(
            MarketRequest(
            marketId = marketId,
            latLng = formState.latLng
            )
            ).collect {
            _marketDetailsState.value = it
        }
    }


    private suspend fun getMarketCategory(marketId: String){
        getMarketCategoryUseCase.execute(marketId
        ).collect{
            _marketCategoryState.value = it
        }
    }

    private suspend fun getMarketSubCategory(categoryId: Int){
        getMarketSubCategoryUseCase.execute(
            MarketCategoryRequest(
                marketId = formState.marketId,
                categoryId = categoryId
            )
        ).collect{
            _marketSubCategoryState.value = it
        }
    }


    private suspend fun getMarketProductPart(categoryId: Int){
        getMarketProductPart.execute(
            MarketCategoryRequest(
                marketId = formState.marketId,
                categoryId = categoryId
            )
        ).collect {
            _marketProductPartState.value = it
        }
    }

}

sealed class MarketDetailsEvent{

    data class ModeChanged(val mode: Int) : MarketDetailsEvent()

    data class ModeOneChanged(val modeOne: Int) : MarketDetailsEvent()

    data class SetMarketId(val marketId: String) : MarketDetailsEvent()

    data class SetProductId(val productId: String) : MarketDetailsEvent()

    data class SetCategories(val categories: List<MarketCategory>) : MarketDetailsEvent()

    data class ChangeName(val name: String) : MarketDetailsEvent()

    data class ChangeList(val listProduct: List<MarketCardProductDetails>) : MarketDetailsEvent()

    data class ChangeListGrid(val listProductGrid: List<MarketCardProductDetails>) : MarketDetailsEvent()

    data class OpenWorkTimeBottomSheetChange(val isOpenWorkTimeBottomSheet: Boolean): MarketDetailsEvent()

    data class OpenProductDetailsBottomSheetChange(val isOpenProductDetailsBottomSheet: Boolean): MarketDetailsEvent()

    data class OpenReviewsBottomSheetChange(val isOpenReviewsBottomSheet: Boolean): MarketDetailsEvent()

    data class OpenCategoryBottomSheetChange(val isOpenCategoryBottomSheet: Boolean): MarketDetailsEvent()

    data class GetMarketCategory(val marketId : String): MarketDetailsEvent()

    data class GetMarketSubCategory(val categoryId : Int): MarketDetailsEvent()

    data class GetMarketProductPart(val categoryId : Int): MarketDetailsEvent()

    data class GetMarketDetails(val marketId: String) : MarketDetailsEvent()

    data class DataChange(val latLng: LatLng): MarketDetailsEvent()
}


data class MarketDetailsState(
    val marketId: String = "",
    val productId: String = "",
    val name: String = "",
    val categories: List<MarketCategory> = listOf(),
    val mode: Int = 0,
    val modeOne: Int = 0,
    val latLng: LatLng = LatLng(32.56234875,30.56234875),
    val isRefresh: Boolean = false,
    val displayWay: Int = 0,
    val isOpenWorkTimeBottomSheet: Boolean = false,
    val isOpenReviewsBottomSheet: Boolean = false,
    val isOpenProductDetailsBottomSheet: Boolean = false,
    val isOpenCategoryBottomSheet: Boolean = false,
    val listProduct: List<MarketCardProductDetails> = listOf(),
    val listProductGrid: List<MarketCardProductDetails> = listOf()
)



