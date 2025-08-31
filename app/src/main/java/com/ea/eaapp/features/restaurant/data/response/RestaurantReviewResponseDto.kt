package com.ea.eaapp.features.restaurant.data.response

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
class RestaurantReviewResponseDto(
    val comment: String,
    val starsCount: Float,
    val userName: String,
    val profilePictureUrl: String
)