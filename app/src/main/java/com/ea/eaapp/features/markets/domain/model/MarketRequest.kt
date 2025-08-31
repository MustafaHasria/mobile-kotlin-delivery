package com.ea.eaapp.features.markets.domain.model

import com.google.android.gms.maps.model.LatLng

data class MarketRequest(
    val marketId: String,
    val latLng: LatLng
)
