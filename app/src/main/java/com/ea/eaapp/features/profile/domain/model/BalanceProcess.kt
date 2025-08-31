package com.ea.eaapp.features.profile.domain.model

data class BalanceProcess(
    val balance : Int,
    val currency : String,
    val transactions : List<Transaction>
)
