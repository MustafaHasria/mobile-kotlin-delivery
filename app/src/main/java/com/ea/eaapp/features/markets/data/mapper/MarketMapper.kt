package com.ea.eaapp.features.markets.data.mapper

import com.ea.eaapp.features.markets.data.request.FavoriteRequestDto
import com.ea.eaapp.features.markets.data.response.*
import com.ea.eaapp.features.markets.domain.model.*
import com.ea.eaapp.features.profile.data.mapper.mapFromListModel4
import com.ea.eaapp.features.profile.data.mapper.mapFromModel
import com.ea.eaapp.features.restaurant.data.response.RestaurantReviewResponseDto
import com.ea.eaapp.features.restaurant.domain.model.RestaurantReview


//region Market

fun MarketDetailsResponseDto.mapFromModel() = MarketDetails(
    imageUrl = this.imageUrl.orEmpty(),
    backgroundImageUrl = this.backgroundImageUrl.orEmpty(),
    name = this.name,
    reviewsCount = this.reviewsCount,
    rate = this.rate,
    isOpen = this.isOpen,
    cityName = this.cityName,
    minimumOrderPrice = this.minimumOrderPrice,
    deliveryCost = this.deliveryCost
)

fun MarketDetails.mapFromDomain() = MarketDetails(
    imageUrl = this.imageUrl.orEmpty(),
    backgroundImageUrl = this.backgroundImageUrl.orEmpty(),
    name = this.name,
    reviewsCount = this.reviewsCount,
    rate = this.rate,
    isOpen = this.isOpen,
    cityName = this.cityName,
    minimumOrderPrice = this.minimumOrderPrice,
    deliveryCost = this.deliveryCost
)

fun MarketResponseDto.mapFromModel1() = Market(
    id = this.id,
    name = this.name,
    imageUrl = this.imageUrl.orEmpty(),
    backgoroundImageUrl = this.backgoroundImageUrl.orEmpty(),
    lat = this.lat,
    lon = this.lon,
    isFavorite = this.isFavorite,
    isOpen = this.isOpen,
    noOfOrders = this.noOfOrders,
    distance = this.distance,
    duration = this.duration,
    priceToDeliver = this.priceToDeliver,
    minimumOrderPrice = this.minimumOrderPrice,
    rating = this.rating,
    offerPercentage = this.offerPercentage,
    currency = this.currency,
    type= this.type

)


fun Market.mapFromDomain1() = MarketResponseDto(
    id = this.id,
    name = this.name,
    imageUrl = this.imageUrl.orEmpty(),
    backgoroundImageUrl = this.backgoroundImageUrl.orEmpty(),
    lat = this.lat,
    lon = this.lon,
    isFavorite = this.isFavorite,
    isOpen = this.isOpen,
    noOfOrders = this.noOfOrders,
    distance = this.distance,
    duration = this.duration,
    priceToDeliver = this.priceToDeliver,
    minimumOrderPrice = this.minimumOrderPrice,
    rating = this.rating,
    offerPercentage = this.offerPercentage,
    currency = this.currency,
    type= this.type
)

fun List<MarketResponseDto>.mapFromListModel44(): List<Market> {
    return this.map {
        it.mapFromModel1()
    }
}

fun List<Market>.mapFromListDomain(): List<MarketResponseDto> {
    return this.map {
        it.mapFromDomain1()
    }
}

fun MarketCategoryResponseDto.mapFromModel2() = MarketCategory(
    id = this.id,
    name = this.name,
    imageUrl = this.imageUrl.orEmpty()
)

fun MarketCategory.mapFromDomain2() = MarketCategoryResponseDto(
    id = this.id,
    name = this.name,
    imageUrl = this.imageUrl
)

fun List<MarketCategoryResponseDto>.mapFromListModel45(): List<MarketCategory> {
    return this.map {
        it.mapFromModel2()
    }
}

fun List<MarketCategory>.mapFromListDomain45(): List<MarketCategoryResponseDto> {
    return this.map {
        it.mapFromDomain2()
    }
}


fun MarketSubCategoryResponseDto.mapFromModel2() = MarketSubCategory(
    id = this.id,
    name = this.name,
)

fun MarketSubCategory.mapFromDomain2() = MarketSubCategoryResponseDto(
    id = this.id,
    name = this.name,
)

fun List<MarketSubCategoryResponseDto>.mapFromListModel4(): List<MarketSubCategory> {
    return this.map {
        it.mapFromModel2()
    }
}

fun List<MarketSubCategory>.mapFromListDomain4(): List<MarketSubCategoryResponseDto> {
    return this.map {
        it.mapFromDomain2()
    }
}

fun MarketCardProductDetailsResponseDto.mapFromModel6() = MarketCardProductDetails(
    imageUrl = this.imageUrl.orEmpty(),
    name = this.name,
    price = this.price,
    offerPrice = this.offerPrice,
    quantity = this.quantity,
    id = this.id
)

fun MarketCardProductDetails.mapFromDomain6() = MarketCardProductDetailsResponseDto(
    imageUrl = this.imageUrl.orEmpty(),
    name = this.name,
    price = this.price,
    offerPrice = this.offerPrice,
    quantity = this.quantity,
    id = this.id
)

fun List<MarketCardProductDetailsResponseDto>.mapFromListModel6(): List<MarketCardProductDetails> {
    return this.map {
        it.mapFromModel6()
    }
}

fun List<MarketCardProductDetails>.mapFromListDomain6(): List<MarketCardProductDetailsResponseDto> {
    return this.map {
        it.mapFromDomain6()
    }
}

fun MarketProductPartResponseDto.mapFromModel7() = MarketProductPart(
    subCategoryId = this.subCategoryId,
    name = this.name,
    currency = this.currency,
    productsCount = this.productsCount,
    products = this.products.mapFromListModel6()
)

fun MarketProductPart.mapFromDomain7() = MarketProductPartResponseDto(
    subCategoryId = this.subCategoryId,
    name = this.name,
    currency = this.currency,
    productsCount = this.productsCount,
    products = this.products.mapFromListDomain6()
)

fun List<MarketProductPartResponseDto>.mapFromListModel7(): List<MarketProductPart> {
    return this.map {
        it.mapFromModel7()
    }
}

fun List<MarketProductPart>.mapFromListDomain7(): List<MarketProductPartResponseDto> {
    return this.map {
        it.mapFromDomain7()
    }
}

//endregion


fun MarketReviewResponseDto.mapFromModel8() = MarketReview(
    comment = this.comment,
    starsCount = this.starsCount,
    userName = this.userName,
    profilePictureUrl = this.profilePictureUrl.orEmpty(),
)

fun MarketReview.mapFromDomain8() = MarketReviewResponseDto(
    comment = this.comment,
    starsCount = this.starsCount,
    userName = this.userName,
    profilePictureUrl = this.profilePictureUrl.orEmpty(),
)

fun List<MarketReviewResponseDto>.mapFromListModel9(): List<MarketReview> {
    return this.map {
        it.mapFromModel8()
    }
}

fun List<MarketReview>.mapFromListDomain9(): List<MarketReviewResponseDto> {
    return this.map {
        it.mapFromDomain8()
    }
}
fun MarketProductResponseDto.mapFromModel10() = MarketProduct(
    name = this.name,
    description = this.description,
    price = this.price,
    imageUrl = this.imageUrl.orEmpty(),
    isOffered = this.isOffered,
    offerPrice = this.offerPrice,
    offerStartDate = this.offerStartDate.orEmpty(),
    offerEndDate = this.offerEndDate.orEmpty(),
    visibility = this.visibility,
)

fun MarketProduct.mapFromDomain10() = MarketProductResponseDto(
    name = this.name,
    description = this.description,
    price = this.price,
    imageUrl = this.imageUrl.orEmpty(),
    isOffered = this.isOffered,
    offerPrice = this.offerPrice,
    offerStartDate = this.offerStartDate,
    offerEndDate = this.offerEndDate,
    visibility = this.visibility,
)

fun FavoriteRequestDto.mapFromModel11() = FavoriteRequest(
    MarketId = this.MarketId
)

fun FavoriteRequest.mapFromDomain11() = FavoriteRequestDto(
    MarketId = this.MarketId
)