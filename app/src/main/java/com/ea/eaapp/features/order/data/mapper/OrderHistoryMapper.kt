package com.ea.eaapp.features.order.data.mapper

import com.ea.eaapp.features.order.data.request.AddRestaurantReviewRequestDTo
import com.ea.eaapp.features.order.data.response.*
import com.ea.eaapp.features.order.domain.model.*
//region Order History

fun OrderHistoryResponseDto.mapFromModel() = OrderHistory(
    status = this.status,
    productsCount = this.productsCount,
    facilityName = this.facilityName.orEmpty(),
    facilityImageUrl = this.facilityImageUrl.orEmpty(),
    date = this.date,
    deliveryCost = this.deliveryCost,
    orderNumber = this.orderNumber,
    isRated = this.isRated,
    orderId = this.orderId
)

fun OrderHistory.mapFromDomain() = OrderHistoryResponseDto(
    status = this.status,
    productsCount = this.productsCount,
    facilityName = this.facilityName,
    facilityImageUrl = this.facilityImageUrl,
    date = this.date,
    deliveryCost = this.deliveryCost,
    orderNumber = this.orderNumber,
    isRated = this.isRated,
    orderId = this.orderId

)

fun List<OrderHistoryResponseDto>.mapFromListModel4(): List<OrderHistory> {
    return this.map {
        it.mapFromModel()
    }
}

fun List<OrderHistory>.mapFromListDomain4(): List<OrderHistoryResponseDto> {
    return this.map {
        it.mapFromDomain()
    }
}

//endregion

//region Canceled Order

fun CanceledOrderDetailsResponseDto.mapFromModel1() = CanceledOrderDetails(
    facilityName = this.facilityName,
    imageUrl = this.imageUrl,
    status = this.status,
    productsCount = this.productsCount,
    date = this.date,
    products = this.products.mapFromListModel5(),
    invoiceSummary = this.invoiceSummary.mapFromModel4(),
    deliveryName = this.deliveryName.orEmpty(),
    deliveryImageUrl = this.deliveryImageUrl.orEmpty(),
    orderNumber = this.orderNumber,
    currency = this.currency
)

fun CanceledOrderDetails.mapFromDomain1() = CanceledOrderDetailsResponseDto(
    facilityName = this.facilityName,
    imageUrl = this.imageUrl,
    status = this.status,
    productsCount = this.productsCount,
    date = this.date,
    products = this.products.mapFromListDomain5(),
    invoiceSummary = this.invoiceSummary.mapFromDomain4(),
    deliveryName = this.deliveryName,
    deliveryImageUrl = this.deliveryImageUrl,
    orderNumber = this.orderNumber,
    currency = this.currency
)


fun DeliveredOrderDetailsResponseDto.mapFromModel5() = DeliveredOrderDetails(
    facilityName = this.facilityName,
    imageUrl = this.imageUrl,
    status = this.status,
    productsCount = this.productsCount,
    date = this.date,
    products = this.products.mapFromListModel5(),
    invoiceSummary = this.invoiceSummary.mapFromModel4(),
    orderNumber = this.orderNumber,
    currency = this.currency,
    deliveryImageUrl = this.deliveryImageUrl,
    deliveryName = this.deliveryName,
    isDeliveryRated = this.isDeliveryRated,
    isFacilityRated = this.isFacilityRated,
    isMealRated = this.isMealRated
)

fun DeliveredOrderDetails.mapFromDomain5() = DeliveredOrderDetailsResponseDto(
    facilityName = this.facilityName,
    imageUrl = this.imageUrl,
    status = this.status,
    productsCount = this.productsCount,
    date = this.date,
    products = this.products.mapFromListDomain5(),
    invoiceSummary = this.invoiceSummary.mapFromDomain4(),
    orderNumber = this.orderNumber,
    currency = this.currency,
    deliveryImageUrl = this.deliveryImageUrl,
    deliveryName = this.deliveryName,
    isDeliveryRated = this.isDeliveryRated,
    isFacilityRated = this.isFacilityRated,
    isMealRated = this.isMealRated

)

fun OnProgressOrderDetailsResponseDto.mapFromModel6() = OnProgressOrderDetails(
    facilityName = this.facilityName,
    imageUrl = this.imageUrl,
    status = this.status,
    productsCount = this.productsCount,
    date = this.date,
    products = this.products.mapFromListModel5(),
    invoiceSummary = this.invoiceSummary.mapFromModel4(),
    orderNumber = this.orderNumber,
    currency = this.currency,
    deliveryImageUrl = this.deliveryImageUrl,
    deliveryName = this.deliveryName,
    isDeliveryRated = this.isDeliveryRated,
    isFacilityRated = this.isFacilityRated,
    isMealRated = this.isMealRated
)

fun OnProgressOrderDetails.mapFromDomain6() = OnProgressOrderDetailsResponseDto(
    facilityName = this.facilityName,
    imageUrl = this.imageUrl,
    status = this.status,
    productsCount = this.productsCount,
    date = this.date,
    products = this.products.mapFromListDomain5(),
    invoiceSummary = this.invoiceSummary.mapFromDomain4(),
    orderNumber = this.orderNumber,
    currency = this.currency,
    deliveryImageUrl = this.deliveryImageUrl,
    deliveryName = this.deliveryName,
    isDeliveryRated = this.isDeliveryRated,
    isFacilityRated = this.isFacilityRated,
    isMealRated = this.isMealRated

)



fun CanceledProductResponseDto.mapFromModel3() = CanceledProduct(
    id = this.id,
    name = this.name,
    imageUrl = this.imageUrl,
    quantity = this.quantity,
    total = this.total
)

fun CanceledProduct.mapFromDomain3() = CanceledProductResponseDto(
    id = this.id,
    name = this.name,
    imageUrl = this.imageUrl,
    quantity = this.quantity,
    total = this.total
)

fun List<CanceledProductResponseDto>.mapFromListModel5(): List<CanceledProduct> {
    return this.map {
        it.mapFromModel3()
    }
}

fun List<CanceledProduct>.mapFromListDomain5(): List<CanceledProductResponseDto> {
    return this.map {
        it.mapFromDomain3()
    }
}

fun CanceledInvoiceSummaryResponseDto.mapFromModel4() = CanceledInvoiceSummary(
    subTotal = this.subTotal,
    deliveryCost = this.deliveryCost,
    digitalPaymentTax = this.digitalPaymentTax,
    serviceTax = this.serviceTax,
    phoneConfirmed = this.phoneConfirmed,
    total = this.total,
    tip = this.tip
)

fun CanceledInvoiceSummary.mapFromDomain4() = CanceledInvoiceSummaryResponseDto(
    subTotal = this.subTotal,
    deliveryCost = this.deliveryCost,
    digitalPaymentTax = this.digitalPaymentTax,
    serviceTax = this.serviceTax,
    phoneConfirmed = this.phoneConfirmed,
    total = this.total,
    tip = this.tip
)

//endregion

//region Restaurant Review

fun AddRestaurantReviewRequestDTo.mapFromModel7() = AddRestaurantReview(

    comment=this.comment,
    starsCount=this.starsCount,
    resturantId=this.resturantId,
)

fun AddRestaurantReview.mapFromDomain7() = AddRestaurantReviewRequestDTo(

    comment=this.comment,
    starsCount=this.starsCount,
    resturantId=this.resturantId,
)

//endregion