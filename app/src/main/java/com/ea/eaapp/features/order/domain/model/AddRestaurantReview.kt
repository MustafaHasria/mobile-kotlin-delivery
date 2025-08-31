package com.ea.eaapp.features.order.domain.model

data class AddRestaurantReview(
    val comment: String,
    val starsCount: Int,
    val resturantId: String
)
