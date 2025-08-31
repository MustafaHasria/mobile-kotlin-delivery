package com.ea.eaapp.features.combo.data.response

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class ComboCategoryResponseDto(
    val categoryName : String,
    val products : List<ComboProductResponseDto>
)