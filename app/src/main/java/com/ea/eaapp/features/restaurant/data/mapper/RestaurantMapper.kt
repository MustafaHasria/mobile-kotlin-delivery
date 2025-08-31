package com.ea.eaapp.features.restaurant.data.mapper

import com.ea.eaapp.core.functions.orEmpty
import com.ea.eaapp.features.restaurant.data.response.*
import com.ea.eaapp.features.restaurant.domain.model.*

//region Restaurant


fun RestaurantResponseDto.mapFromModel() = Restaurant(
    id = this.id,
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
    currency = this.currency.orEmpty()
)

fun Restaurant.mapFromDomain() = RestaurantResponseDto(
    id = this.id,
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
    currency = this.currency,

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

//region Restaurant Category

fun RestaurantCategoryResponseDto.mapFromModel() = RestaurantCategory(
    id = this.id,
    name = this.name,
    secondName = ""
)

fun RestaurantCategory.mapFromDomain() = RestaurantCategoryResponseDto(
    id = this.id,
    name = this.name,
// todo    secondName = this.secondName
)

fun List<RestaurantCategoryResponseDto>.mapFromListModel1(): List<RestaurantCategory> {
    return this.map {
        it.mapFromModel()
    }
}

fun List<RestaurantCategory>.mapFromListDomain1(): List<RestaurantCategoryResponseDto> {
    return this.map {
        it.mapFromDomain()
    }
}


//endregion

//region Restaurant Meal

fun RestaurantMealResponseDto.mapFromModel() = RestaurantMeal(
    categoryId = this.categoryId,
    categoryName = this.categoryName,
    products = this.products.mapFromListModel2()
)

fun RestaurantMeal.mapFromDomain() = RestaurantMealResponseDto(
    categoryId = this.categoryId,
    categoryName = this.categoryName,
    products = this.products.mapFromListDomain2()
)

fun List<RestaurantMealResponseDto>.mapFromListModel5(): List<RestaurantMeal> {
    return this.map {
        it.mapFromModel()
    }
}

fun List<RestaurantMeal>.mapFromListDomain5(): List<RestaurantMealResponseDto> {
    return this.map {
        it.mapFromDomain()
    }
}

//endregion

//region Restaurant Product

fun RestaurantProductResponseDto.mapFromModel() = RestaurantProduct(
    id = this.id,
    name = this.name,
    numOfOrders = this.numOfOrders,
    imageUrl = this.imageUrl.orEmpty(),
    cal = this.cal,
    rate = this.rate,
    price = this.price,
    displayType = this.displayType
)

fun RestaurantProduct.mapFromDomain() = RestaurantProductResponseDto(
    id = this.id,
    name = this.name,
    numOfOrders = this.numOfOrders,
    imageUrl = this.imageUrl,
    cal = this.cal,
    rate = this.rate,
    price = this.price,
    displayType = this.displayType
)

fun List<RestaurantProductResponseDto>.mapFromListModel2(): List<RestaurantProduct> {
    return this.map {
        it.mapFromModel()
    }
}

fun List<RestaurantProduct>.mapFromListDomain2(): List<RestaurantProductResponseDto> {
    return this.map {
        it.mapFromDomain()
    }
}

//endregion

//region Restaurants Filter

fun CategoryResponseDto.mapFromModel() = Category(
    id = this.id,
    name = this.name,
    isSelected = this.isSelected
)

fun Category.mapFromDomain() = CategoryResponseDto(
    id = this.id,
    name = this.name,
    isSelected = this.isSelected
)

fun FilterResponseDto.mapFromModel() = Filter(
    categories = this.categories.map {
        it.mapFromModel()
    },
    popular = this.popular.map {
        it.mapFromModel()
    },
    sortBy = this.sortBy.map {
        it.mapFromModel()
    }
)

fun Filter.mapFromDomain() = FilterResponseDto(
    categories = this.categories.map {
        it.mapFromDomain()
    },
    popular = this.popular.map {
        it.mapFromDomain()
    },
    sortBy = this.sortBy.map {
        it.mapFromDomain()
    }
)

//endregion

//region Work Time

fun WorkTimeResponseDto.mapFromModel() = WorkTime(
    enName = this.enName,
    arName = this.arName,
    openTime = this.openTime,
    closeTime = this.closeTime,
)

fun WorkTime.mapFromDomain() = WorkTimeResponseDto(
    enName = this.enName,
    arName = this.arName,
    openTime = this.openTime,
    closeTime = this.closeTime,
)

fun List<WorkTimeResponseDto>.mapFromListModel3(): List<WorkTime> {
    return this.map {
        it.mapFromModel()
    }
}

fun List<WorkTime>.mapFromListDomain3(): List<WorkTimeResponseDto> {
    return this.map {
        it.mapFromDomain()
    }
}

//endregion

//region Restaurant Review


fun RestaurantReviewResponseDto.mapFromModel() = RestaurantReview(
    comment = this.comment,
    starsCount = this.starsCount,
    userName = this.userName,
    profilePictureUrl = this.profilePictureUrl,
)

fun RestaurantReview.mapFromDomain() = RestaurantReviewResponseDto(
    comment = this.comment,
    starsCount = this.starsCount,
    userName = this.userName,
    profilePictureUrl = this.profilePictureUrl,
)

fun List<RestaurantReviewResponseDto>.mapFromListModel4(): List<RestaurantReview> {
    return this.map {
        it.mapFromModel()
    }
}

fun List<RestaurantReview>.mapFromListDomain4(): List<RestaurantReviewResponseDto> {
    return this.map {
        it.mapFromDomain()
    }
}

//endregion
