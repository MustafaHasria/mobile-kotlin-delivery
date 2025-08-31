package com.ea.eaapp.features.markets.data.response

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class MarketSubCategoryResponseDto(
    val id : Int,
    val name: String,

)
