package com.ea.eaapp.features.meal.data.mapper

import com.ea.eaapp.features.meal.data.request.AddOrderRequestDto
import com.ea.eaapp.features.meal.data.request.ComboOfferRequestDto
import com.ea.eaapp.features.meal.data.request.OrderItemRequestDto
import com.ea.eaapp.features.meal.data.request.TempAddressRequestDto
import com.ea.eaapp.features.meal.data.response.ProductResponseDto
import com.ea.eaapp.features.meal.data.response.ProductAdditionResponseDto
import com.ea.eaapp.features.meal.data.response.ProductInfoResponseDto
import com.ea.eaapp.features.meal.data.response.ProductSizeResponseDto
import com.ea.eaapp.features.meal.domain.model.*

//region Meal

fun ProductResponseDto.mapFromModel() = Product(
    id = this.id,
    name = this.name,
    rate = this.rate,
    cal = this.cal,
    numberOrdered = this.numberOrdered,
    descreption = this.descreption,
    imageUrl = this.imageUrl,
    sizes = this.sizes.mapFromListModel2(),
    additions = this.additions.mapFromListModel1(),
)

fun Product.mapFromDomain() = ProductResponseDto(
    id = this.id,
    name = this.name,
    rate = this.rate,
    cal = this.cal,
    numberOrdered = this.numberOrdered,
    descreption = this.descreption,
    imageUrl = this.imageUrl,
    sizes = this.sizes.mapFromListDomain2(),
    additions = this.additions.mapFromListDomain1(),
)

fun List<ProductResponseDto>.mapFromListModel(): List<Product> {
    return this.map {
        it.mapFromModel()
    }
}

fun List<Product>.mapFromListDomain(): List<ProductResponseDto> {
    return this.map {
        it.mapFromDomain()
    }
}

//endregion

//region Product Addition

fun ProductAdditionResponseDto.mapFromModel() = ProductAddition(
    id = this.id,
    name = this.name,
    price = this.price
)

fun ProductAddition.mapFromDomain() = ProductAdditionResponseDto(
    id = this.id,
    name = this.name,
    price = this.price
)

fun List<ProductAdditionResponseDto>.mapFromListModel1(): List<ProductAddition> {
    return this.map {
        it.mapFromModel()
    }
}

fun List<ProductAddition>.mapFromListDomain1(): List<ProductAdditionResponseDto> {
    return this.map {
        it.mapFromDomain()
    }
}

//endregion

//region Product Size

fun ProductSizeResponseDto.mapFromModel() = ProductSize(
    id = this.id,
    name = this.name,
    price = this.price,
)

fun ProductSize.mapFromDomain() = ProductSizeResponseDto(
    id = this.id,
    name = this.name,
    price = this.price,
)

fun List<ProductSizeResponseDto>.mapFromListModel2(): List<ProductSize> {
    return this.map {
        it.mapFromModel()
    }
}

fun List<ProductSize>.mapFromListDomain2(): List<ProductSizeResponseDto> {
    return this.map {
        it.mapFromDomain()
    }
}

//endregion

//region AddOrder

fun AddOrderRequestDto.mapFromModel() = AddOrder(
    address = this.address?.mapFromModel(),
    addressId = this.addressId,
    notes = this.notes,
    orderItems = this.orderItems.mapFromListModel5(),
    comboOffers = this.comboOffers.mapFromListModel4(),
)

fun AddOrder.mapFromDomain() = AddOrderRequestDto(
    address = this.address?.mapFromDomain(),
    addressId = this.addressId,
    notes = this.notes,
    orderItems = this.orderItems.mapFromListDomain5(),
    comboOffers = this.comboOffers.mapFromListDomain4(),
)

fun List<AddOrderRequestDto>.mapFromListModel3(): List<AddOrder> {
    return this.map {
        it.mapFromModel()
    }
}

fun List<AddOrder>.mapFromListDomain3(): List<AddOrderRequestDto> {
    return this.map {
        it.mapFromDomain()
    }
}

//endregion

//region ComboOffer

fun ComboOfferRequestDto.mapFromModel() = ComboOffer(
    comboOfferCategId = this.comboOfferCategId,
    productId = this.productId,
    comboNumber = this.comboNumber,
)

fun ComboOffer.mapFromDomain() = ComboOfferRequestDto(
    comboOfferCategId = this.comboOfferCategId,
    productId = this.productId,
    comboNumber = this.comboNumber,
)

fun List<ComboOfferRequestDto>.mapFromListModel4(): List<ComboOffer> {
    return this.map {
        it.mapFromModel()
    }
}

fun List<ComboOffer>.mapFromListDomain4(): List<ComboOfferRequestDto> {
    return this.map {
        it.mapFromDomain()
    }
}

//endregion

//region OrderItem

fun OrderItemRequestDto.mapFromModel() = OrderItem(
    productId = this.productId,
    quantity = this.quantity,
    note = this.note,
)

fun OrderItem.mapFromDomain() = OrderItemRequestDto(
    productId = this.productId,
    quantity = this.quantity,
    note = this.note,
)

fun List<OrderItemRequestDto>.mapFromListModel5(): List<OrderItem> {
    return this.map {
        it.mapFromModel()
    }
}

fun List<OrderItem>.mapFromListDomain5(): List<OrderItemRequestDto> {
    return this.map {
        it.mapFromDomain()
    }
}

//endregion

//region Temp Address

fun TempAddressRequestDto.mapFromModel() = TempAddress(
    latitude = this.latitude,
    longitude = this.longitude,
    floor = this.floor,
    building = this.building,
    apartment = this.apartment,
    nearTo = this.nearTo,
    addressPhoneNumber = this.addressPhoneNumber,
)

fun TempAddress.mapFromDomain() = TempAddressRequestDto(
    latitude = this.latitude,
    longitude = this.longitude,
    floor = this.floor,
    building = this.building,
    apartment = this.apartment,
    nearTo = this.nearTo,
    addressPhoneNumber = this.addressPhoneNumber,
)

fun List<TempAddressRequestDto>.mapFromListModel6(): List<TempAddress> {
    return this.map {
        it.mapFromModel()
    }
}

fun List<TempAddress>.mapFromListDomain6(): List<TempAddressRequestDto> {
    return this.map {
        it.mapFromDomain()
    }
}

//endregion


//region ProductInfo

fun ProductInfoResponseDto.mapFromModel() = ProductInfo(
    id = this.id,
    imageUrl = this.imageUrl,
    name = this.name,
    price = this.price,
)

fun ProductInfo.mapFromDomain() = ProductInfoResponseDto(
    id = this.id,
    imageUrl = this.imageUrl,
    name = this.name,
    price = this.price,
)

fun List<ProductInfoResponseDto>.mapFromListModel8(): List<ProductInfo> {
    return this.map {
        it.mapFromModel()
    }
}

fun List<ProductInfo>.mapFromListDomain8(): List<ProductInfoResponseDto> {
    return this.map {
        it.mapFromDomain()
    }
}


//endregion