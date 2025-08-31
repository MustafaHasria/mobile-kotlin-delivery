package com.ea.eaapp.features.combo.data.mapper

import com.ea.eaapp.core.functions.orEmpty
import com.ea.eaapp.features.combo.data.response.ComboCategoryResponseDto
import com.ea.eaapp.features.combo.data.response.ComboOfferResponseDto
import com.ea.eaapp.features.combo.data.response.ComboProductResponseDto
import com.ea.eaapp.features.combo.domain.model.ComboCategory
import com.ea.eaapp.features.combo.domain.model.ComboOffer
import com.ea.eaapp.features.combo.domain.model.ComboProduct

//region Combo

fun ComboOfferResponseDto.mapFromModel() = ComboOffer(
    id = this.id,
    name = this.name,
    price = this.price,
    rate = this.rate,
    noOfOrders = this.noOfOrders,
    description = this.description,
    productsCount = this.productsCount,
    expireDate = this.expireDate,
    imageUrl = this.imageUrl.orEmpty(),
    categories = this.categories.mapFromListModel1(),
)

fun ComboOffer.mapFromDomain() = ComboOfferResponseDto(
    id = this.id,
    name = this.name,
    price = this.price,
    rate = this.rate,
    noOfOrders = this.noOfOrders,
    description = this.description,
    productsCount = this.productsCount,
    expireDate = this.expireDate,
    imageUrl = this.imageUrl,
    categories = this.categories.mapFromListDomain1(),
)

fun List<ComboOfferResponseDto>.mapFromListModel(): List<ComboOffer> {
    return this.map {
        it.mapFromModel()
    }
}

fun List<ComboOffer>.mapFromListDomain(): List<ComboOfferResponseDto> {
    return this.map {
        it.mapFromDomain()
    }
}

//endregion

//region Category

fun ComboCategoryResponseDto.mapFromModel() = ComboCategory(
    categoryName = this.categoryName,
    products = this.products.mapFromListModel2(),
)

fun ComboCategory.mapFromDomain() = ComboCategoryResponseDto(
    categoryName = this.categoryName,
    products = this.products.mapFromListDomain2(),
)

fun List<ComboCategoryResponseDto>.mapFromListModel1(): List<ComboCategory> {
    return this.map {
        it.mapFromModel()
    }
}

fun List<ComboCategory>.mapFromListDomain1(): List<ComboCategoryResponseDto> {
    return this.map {
        it.mapFromDomain()
    }
}

//endregion

//region Product

fun ComboProductResponseDto.mapFromModel() = ComboProduct(
    id = this.id,
    name = this.name,
    numOfOrders = this.numOfOrders,
    imageUrl = this.imageUrl.orEmpty(),
    cal = this.cal,
    rate = this.rate,
    displayType = this.displayType
)

fun ComboProduct.mapFromDomain() = ComboProductResponseDto(
    id = this.id,
    name = this.name,
    numOfOrders = this.numOfOrders,
    imageUrl = this.imageUrl,
    cal = this.cal,
    rate = this.rate,
    displayType = this.displayType
)

fun List<ComboProductResponseDto>.mapFromListModel2(): List<ComboProduct> {
    return this.map {
        it.mapFromModel()
    }
}

fun List<ComboProduct>.mapFromListDomain2(): List<ComboProductResponseDto> {
    return this.map {
        it.mapFromDomain()
    }
}

//endregion


