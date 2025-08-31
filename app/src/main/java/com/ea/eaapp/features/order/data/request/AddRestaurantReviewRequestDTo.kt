package com.ea.eaapp.features.order.data.request

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class AddRestaurantReviewRequestDTo(
    val comment: String,
    val starsCount: Int,
    val resturantId: String
)
