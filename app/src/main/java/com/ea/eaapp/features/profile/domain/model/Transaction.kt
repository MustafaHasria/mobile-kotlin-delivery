package com.ea.eaapp.features.profile.domain.model

data class Transaction(
    val walletId: String,
    val creationDate: String,
    val amount: Int,
    val description: String?,
    val processType: Int,
    val id: String,
)
