package com.ea.eaapp.features.order.data.response


import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class CanceledOrderDetailsResponseDto(
    val facilityName: String,
    val imageUrl:String,
    val status: Int,
    val productsCount: Int,
    val date: String,
    val products: List<CanceledProductResponseDto>,
    val invoiceSummary: CanceledInvoiceSummaryResponseDto,
    val deliveryName:String? ,
    val deliveryImageUrl: String?,
    val orderNumber: String,
    val currency: String,
)

