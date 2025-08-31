package com.ea.eaapp.features.order.domain.model



data class DeliveredOrderDetails(
    val facilityName: String,
    val imageUrl:String,
    val status: Int,
    val productsCount: Int,
    val date: String,
    val products: List<CanceledProduct>,
    val invoiceSummary: CanceledInvoiceSummary,
    val isMealRated:Boolean,
    val isFacilityRated: Boolean,
    val isDeliveryRated:Boolean,
    val deliveryName:String,
    val deliveryImageUrl: String,
    val orderNumber: String,
    val currency: String,
)
