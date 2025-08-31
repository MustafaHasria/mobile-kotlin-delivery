package com.ea.eaapp.features.restaurant.domain.model

import com.google.android.gms.maps.model.LatLng

data class RestaurantRequest(
    val restaurantId: String,
    val latLng: LatLng
)