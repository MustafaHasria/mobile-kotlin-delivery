package com.ea.eaapp.features.search.data.response

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class SearchResponseDto(
    val id: String,
    val name: String?,
    val secondName: String?,
    val imageUrl: String?,
)

