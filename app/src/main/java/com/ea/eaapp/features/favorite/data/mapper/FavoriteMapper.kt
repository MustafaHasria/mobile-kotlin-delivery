package com.ea.eaapp.features.favorite.data.mapper

import com.ea.eaapp.core.functions.orEmpty
import com.ea.eaapp.features.favorite.data.response.MarketResponseDto
import com.ea.eaapp.features.favorite.data.response.RestaurantResponseDto
import com.ea.eaapp.features.favorite.domain.model.FavoriteMarket
import com.ea.eaapp.features.favorite.domain.model.Restaurant

//region Favorite Restaurant

fun RestaurantResponseDto.mapFromModel() = Restaurant(
    id = this.id,
    resturantId = this.resturantId,
    name = this.name,
    serviceDesc = this.serviceDesc,
    imageUrl = this.imageUrl,
    backgroundImageUrl = this.backgroundImageUrl,
    lat = this.lat,
    lon = this.lon,
    isFavorite = this.isFavorite,
    reviewsCount = this.reviewsCount,
    priceToDeliver = this.priceToDeliver,
    isOpen = this.isOpen,
    noOfOrders = this.noOfOrders,
    distance = this.distance,
    minimumOrderPrice = this.minimumOrderPrice,
    rating = this.rating,
    offerPercentage = this.offerPercentage,
    duration = this.duration,
    currency = this.currency
)

fun Restaurant.mapFromDomain() = RestaurantResponseDto(
    id = this.id,
    resturantId = this.resturantId,
    name = this.name,
    serviceDesc = this.serviceDesc,
    imageUrl = this.imageUrl.orEmpty(),
    backgroundImageUrl = this.backgroundImageUrl.orEmpty(),
    lat = this.lat,
    lon = this.lon,
    isFavorite = this.isFavorite,
    reviewsCount = this.reviewsCount,
    priceToDeliver = this.priceToDeliver,
    isOpen = this.isOpen,
    noOfOrders = this.noOfOrders,
    distance = this.distance,
    minimumOrderPrice = this.minimumOrderPrice,
    rating = this.rating,
    offerPercentage = this.offerPercentage,
    duration = this.duration,
    currency = this.currency
)

fun List<RestaurantResponseDto>.mapFromListModel(): List<Restaurant> {
    return this.map {
        it.mapFromModel()
    }
}

fun List<Restaurant>.mapFromListDomain(): List<RestaurantResponseDto> {
    return this.map {
        it.mapFromDomain()
    }
}

//endregion

//region Restaurant

fun MarketResponseDto.mapFromModel() = FavoriteMarket(
    id = this.id,
    name = this.name,
    imageUrl = this.imageUrl.orEmpty(),
    backgroundImageUrl = this.backgroundImageUrl.orEmpty(),
    latitude = this.latitude,
    longitude = this.longitude,
    reviewsCount = this.reviewsCount,
    priceToDeliver = this.priceToDeliver,
    isOpen = this.isOpen,
    ordersCount = this.ordersCount,
    distance = this.distance,
    minimumOrderPrice = this.minimumOrderPrice,
    rating = this.rating,
    offerPercentage = this.offerPercentage,
    currency = this.currency,
    duration = this.duration,
    marketId = this.marketId,
    type = this.type,
    isFavorite = this.isFavorite
)

fun FavoriteMarket.mapFromDomain() = MarketResponseDto(
    id = this.id,
    name = this.name,
    imageUrl = this.imageUrl.orEmpty(),
    backgroundImageUrl = this.backgroundImageUrl.orEmpty(),
    latitude = this.latitude,
    longitude = this.longitude,
    reviewsCount = this.reviewsCount,
    priceToDeliver = this.priceToDeliver,
    isOpen = this.isOpen,
    ordersCount = this.ordersCount,
    distance = this.distance,
    minimumOrderPrice = this.minimumOrderPrice,
    rating = this.rating,
    offerPercentage = this.offerPercentage,
    currency = this.currency,
    duration = this.duration,
    marketId = this.marketId,
    type = this.type,
    isFavorite = this.isFavorite
)

fun List<MarketResponseDto>.mapFromListModel2(): List<FavoriteMarket> {
    return this.map {
        it.mapFromModel()
    }
}

fun List<FavoriteMarket>.mapFromListDomain2(): List<MarketResponseDto> {
    return this.map {
        it.mapFromDomain()
    }
}

//endregion