package com.ea.eaapp.features.meal.presentation.component

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.app.AppPreferences
import com.ea.eaapp.core.component.button.circle.CustomFloatActionButton
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.AppSize

@Composable
fun CartButton(
    navController: NavController
) {
    val context = LocalContext.current
    FloatingActionButton(
        onClick = {
            if (AppPreferences.getCartItems().isEmpty()) {
                Toast.makeText(
                    context,
                    context.resources.getString(R.string.strTheCartIsEmpty),
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                navController.navigate(AppScreen.CheckOutScreen.route)
            }
        },
        shape = CircleShape,
        backgroundColor = MaterialTheme.colors.secondary,
        modifier = Modifier.size(AppSize.size48)
    ) {
        Icon(
            painter = painterResource(id = R.drawable.ic_cart_empty),
            contentDescription = null,
            tint = MaterialTheme.colors.onBackground,
            modifier = Modifier.size(AppSize.size20)
        )
    }
}