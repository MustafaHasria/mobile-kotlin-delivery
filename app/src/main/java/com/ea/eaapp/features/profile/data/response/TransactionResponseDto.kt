package com.ea.eaapp.features.profile.data.response

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class TransactionResponseDto(
    val walletId: String,
    val creationDate: String,
    val amount: Int,
    val description: String?,
    val processType: Int,
    val id: String,
)



