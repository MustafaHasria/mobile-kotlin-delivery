package com.ea.eaapp.features.profile.data.response

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class BalanceProcessResponseDto(
    val balance : Int,
    val currency : String,
    val transactions : List<TransactionResponseDto>
)
