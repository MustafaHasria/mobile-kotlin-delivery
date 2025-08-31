package com.ea.eaapp.features.search.data.mapper

import com.ea.eaapp.core.functions.orEmpty
import com.ea.eaapp.features.search.data.response.SearchResponseDto
import com.ea.eaapp.features.search.domain.model.Search

//region Search

fun SearchResponseDto.mapFromModel() = Search(
    id = this.id,
    name = this.name.orEmpty(),
    secondName = this.secondName.orEmpty(),
    imageUrl = this.imageUrl.orEmpty()
)

fun Search.mapFromDomain() = SearchResponseDto(
    id = this.id,
    name = this.name,
    secondName = this.secondName,
    imageUrl = this.imageUrl.orEmpty()
)

fun List<SearchResponseDto>.mapFromListModel(): List<Search> {
    return this.map {
        it.mapFromModel()
    }
}

fun List<Search>.mapFromListDomain(): List<SearchResponseDto> {
    return this.map {
        it.mapFromDomain()
    }
}

//endregion
