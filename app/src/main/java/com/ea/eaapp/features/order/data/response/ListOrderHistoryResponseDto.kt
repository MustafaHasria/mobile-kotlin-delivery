package com.ea.eaapp.features.order.data.response

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class ListOrderHistoryResponseDto(
    val listOrdersHistory : List<OrderHistoryResponseDto>
)
