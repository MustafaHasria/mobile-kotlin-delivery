package com.ea.eaapp.features.main

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ea.eaapp.core.app.AppPreferences
import com.ea.eaapp.core.app.Constants
import com.ea.eaapp.core.rout.AppBottomSheet
import com.ea.eaapp.core.theme.AppTheme
import com.google.android.gms.maps.model.LatLng
import kotlinx.coroutines.launch
import javax.inject.Inject

class MainViewModel @Inject constructor() : ViewModel() {

    var formState by mutableStateOf(MainState())

    val currentBottomSheet = mutableStateOf(AppBottomSheet.RecentAddressBottomSheet.route)

    fun onEvent(event: MainEvent) {
        viewModelScope.launch {
            when(event) {
                is MainEvent.ReturnLatLng -> {
                    formState = formState.copy(latLng = event.latLng)
                }
                is MainEvent.ThemeChange -> {
                    formState = formState.copy(theme = event.theme)
                }
                is MainEvent.VisibleBottomNavigationChange -> {
                    formState = formState.copy(isBottomNavigationVisible = event.isBottomNavigationVisible)
                    formState = formState.copy(currentStatusBar = event.currentStatusBar)
                }
                is MainEvent.IndexBottomNavigationChange -> {
                    formState = formState.copy(currentIndexBottomNavigation = event.currentIndexBottomNavigation)
                }
            }
        }
    }

}

sealed class MainEvent {
    data class ReturnLatLng(val latLng: LatLng): MainEvent()
    data class ThemeChange(val theme: AppTheme): MainEvent()
    data class VisibleBottomNavigationChange(val isBottomNavigationVisible: Boolean, val currentStatusBar: Int = 0): MainEvent()
    data class IndexBottomNavigationChange(val currentIndexBottomNavigation: Int): MainEvent()
}

data class MainState(
    val latLng: LatLng? = null,
    val theme: AppTheme = AppPreferences.getTheme(),
    val isBottomNavigationVisible: Boolean = false,
    val currentIndexBottomNavigation: Int = Constants.HIDE_BOTTOM_NAVIGATION,
    val currentStatusBar: Int = 0,
)