package com.ea.eaapp.features.restaurant.domain.model

import androidx.compose.runtime.MutableState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

data class Restaurant(
    val id: String,
    val name: String,
    val serviceDesc: String,
    val imageUrl: String?,
    val backgroundImageUrl: String?,
    val lat: Double,
    val lon: Double,
    var isFavorite: Boolean,
    val reviewsCount: Int,
    val priceToDeliver: Int,
    val isOpen: Boolean,
    val noOfOrders: Int,
    val distance: Double,
    val minimumOrderPrice: Int,
    val rating: Double,
    val offerPercentage: Int,
    val currency: String,
    val duration :String
)
