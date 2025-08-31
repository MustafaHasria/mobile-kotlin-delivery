package com.ea.eaapp.features.order.domain.model

data class CanceledInvoiceSummary(
    val subTotal: Int,
    val deliveryCost: Int,
    val digitalPaymentTax: Double,
    val serviceTax: Double,
    val phoneConfirmed: Boolean,
    val total: Int,
    val tip: Int,
)
