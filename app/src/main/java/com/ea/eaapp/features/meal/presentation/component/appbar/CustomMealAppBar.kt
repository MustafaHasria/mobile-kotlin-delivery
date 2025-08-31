package com.ea.eaapp.features.meal.presentation.component

import androidx.compose.foundation.layout.*
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import com.ea.eaapp.R
import com.ea.eaapp.core.component.button.circle.CustomFloatActionButton
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize

@Composable
fun CustomMealAppBar(
    backOnClick: () -> Unit,
    shareOnClick: () -> Unit,
) {
    val text = remember {
        mutableStateOf("")
    }
    Row(
        modifier = Modifier
            .statusBarsPadding()
            .padding(horizontal = AppMargin.dim16),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceAround
    ) {
        CustomFloatActionButton(
            painter = painterResource(id = R.drawable.ic_back),
            iconColor = MaterialTheme.colors.onBackground,
            iconSize = AppSize.size15,
            onClick = backOnClick
        )
        Spacer(modifier = Modifier.weight(1.0f))
        Spacer(modifier = Modifier.padding(AppMargin.dim4))
        CustomFloatActionButton(
            painter = painterResource(id = R.drawable.ic_share),
            iconColor = MaterialTheme.colors.onBackground,
            onClick = shareOnClick
        )
    }
}