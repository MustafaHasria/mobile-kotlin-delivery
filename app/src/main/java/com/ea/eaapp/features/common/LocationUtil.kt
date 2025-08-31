package com.ea.eaapp.features.common

import android.content.Context
import android.location.Location
import android.location.LocationManager
import com.ea.eaapp.features.auth.domain.model.User
import com.ea.eaapp.features.common.state_render.DataState
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.gms.maps.model.LatLng
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

object LocationUtil {

    var latLng = LatLng(0.0, 0.0)

    fun isGpsOpen(context: Context): Boolean {
        val locationManger = context.getSystemService(Context.LOCATION_SERVICE) as LocationManager
        return locationManger.isProviderEnabled(LocationManager.GPS_PROVIDER)
    }

    fun getMyLocation(
        context: Context,
        onMyLocation: (LatLng) -> Unit
    ) {
        try {
            val fusedLocationClient =
                LocationServices.getFusedLocationProviderClient(context)
            fusedLocationClient.lastLocation.addOnSuccessListener { location: Location? ->
                location?.let {
                    val currentLocation = LatLng(location.latitude, location.longitude)
                    onMyLocation(currentLocation)
                } ?: run {}
            }

        } catch (e: SecurityException) {
            e.printStackTrace()
        }
    }

}

class LocationManger @Inject constructor() {
    suspend fun getCurrentLocation(context: Context): Flow<DataState<LatLng>> = flow {
        emit(DataState.Loading)
        try {
            val fusedLocationClient = LocationServices.getFusedLocationProviderClient(context)
            val response = fusedLocationClient.lastLocation.result
            val currentLocation = LatLng(response.latitude, response.longitude)
            emit(DataState.Success(currentLocation))
        } catch (e: SecurityException) {
            e.printStackTrace()
            emit(DataState.Failure(""))
        }
    }
}