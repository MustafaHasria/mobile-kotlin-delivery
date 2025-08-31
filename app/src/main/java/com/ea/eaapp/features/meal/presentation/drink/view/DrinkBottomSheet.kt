package com.ea.eaapp.features.meal.presentation.drink.view

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.ea.eaapp.features.meal.presentation.drink.viewmodel.DrinkViewModel
import com.holix.android.bottomsheetdialog.compose.BottomSheetDialog

@Composable
fun DrinkBottomSheet(
    viewModel: DrinkViewModel = hiltViewModel(),
    navController: NavController,
    setShowBottomSheet: (Boolean) -> Unit,
    returnValue: () -> Unit,
    productId: String
) {
    BottomSheetDialog(
        onDismissRequest = { setShowBottomSheet(false) }) {
        Column(modifier = Modifier
            .height(100.dp)
            .fillMaxWidth()
            .background(color = MaterialTheme.colors.surface)
        ) {
            Log.d("TAG", "DrinkBottomSheet: ${productId}")
        }
    }

//    val context = LocalContext.current
//    viewModel.onEvent(WorkTimeEvent.RestaurantIdChange(restaurantId))
//    viewModel.onEvent(WorkTimeEvent.GetRestaurantWorkTimes)
//    BottomSheetDialog(
//        onDismissRequest = { setShowBottomSheet(false) },
//        properties = BottomSheetDialogProperties(
//            dismissWithAnimation = true,
//        )
//    ) {
//        Content(
//            navController = navController,
//            viewModel = viewModel,
//            setShowBottomSheet = setShowBottomSheet,
//            returnValue = returnValue,
//            context = context
//        )
//    }
}