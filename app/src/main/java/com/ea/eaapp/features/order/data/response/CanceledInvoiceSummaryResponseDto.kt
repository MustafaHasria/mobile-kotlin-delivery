package com.ea.eaapp.features.order.data.response

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class CanceledInvoiceSummaryResponseDto(
    val subTotal: Int,
    val deliveryCost: Int,
    val digitalPaymentTax: Double,
    val serviceTax: Double,
    val phoneConfirmed: Boolean,
    val total: Int,
    val tip: Int,

)
