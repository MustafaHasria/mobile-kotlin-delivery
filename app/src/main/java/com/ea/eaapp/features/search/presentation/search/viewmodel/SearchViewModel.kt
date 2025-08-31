package com.ea.eaapp.features.search.presentation.search.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ea.eaapp.core.app.UiText
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.search.domain.SearchUseCase
import com.ea.eaapp.features.search.domain.model.Search
import com.ea.eaapp.features.search.domain.model.SearchValue
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val searchUseCase: SearchUseCase
) : ViewModel() {
    private val _searchResultState = mutableStateOf<DataState<List<Search>>>(DataState.Init)
    val searchResultState: State<DataState<List<Search>>> = _searchResultState

    var formState by mutableStateOf(SearchState())

    fun onEvent(event: SearchEvent) {
        viewModelScope.launch {
            when (event) {
                is SearchEvent.SearchValueChange -> {
                    onEvent(SearchEvent.IsSearchChange(false))
                    formState = formState.copy(searchValue = event.value)
                    searchUntilWrite()
                }
                is SearchEvent.SearchTypeChange -> {
                    formState = formState.copy(searchType = event.type)
                }
                is SearchEvent.IsSearchChange -> {
                    formState = formState.copy(isSearch = event.isSearch)
                }
                is SearchEvent.Search -> {
                    onEvent(SearchEvent.IsSearchChange(true))
                    search()
                }
            }
        }
    }

    private suspend fun search() {
        searchUseCase.execute(
            SearchValue(type = formState.searchType, value = formState.searchValue)
        ).collect {
            _searchResultState.value = it
        }
    }

    private suspend fun searchUntilWrite() {
        if(formState.searchValue.length >= 3) {
            val length = formState.searchValue.length
            delay(1500)
            if (formState.searchValue.length == length && !formState.isSearch) {
                search()
            }
        }
    }
}

sealed class SearchEvent {
    data class SearchValueChange(val value: String) : SearchEvent()
    data class SearchTypeChange(val type: Int) : SearchEvent()
    data class IsSearchChange(val isSearch: Boolean): SearchEvent()
    object Search : SearchEvent()
}

data class SearchState(
    val searchType: Int = 0,
    val searchValue: String = "",
    val searchValueError: UiText? = null,
    val isSearch: Boolean = false
)