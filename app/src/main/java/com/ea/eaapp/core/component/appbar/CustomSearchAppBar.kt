package com.ea.eaapp.core.component.appbar

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import com.ea.eaapp.R
import com.ea.eaapp.core.component.button.circle.CustomCircleButton
import com.ea.eaapp.core.component.textfield.CustomTextFieldSearch
import com.ea.eaapp.core.theme.AppCornerShape
import com.ea.eaapp.core.theme.AppElevation
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize

/*
* App bar search screen
*/

@Composable
fun CustomSearchAppBar(
    backOnClick: () -> Unit,
    text: String,
    onValueChange: (String) -> Unit,
    onSearch: () -> Unit,
    clear: @Composable () -> Unit
) {
    Card(
        elevation = AppElevation.elevation8,
        shape = RoundedCornerShape(
            bottomEnd = AppCornerShape.corner16,
            bottomStart = AppCornerShape.corner16
        ),
        backgroundColor = MaterialTheme.colors.secondary
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    start = AppMargin.dim16,
                    end = AppMargin.dim16,
                    top = AppMargin.dim8,
                    bottom = AppMargin.dim16
                )
                .statusBarsPadding(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            CustomCircleButton(
                painter = painterResource(id = R.drawable.ic_back),
                iconColor = MaterialTheme.colors.onBackground,
                iconSize = AppSize.size15,
                onClick = { backOnClick() },
                withBorder = 1,
                isBackButton = true
            )
            Spacer(modifier = Modifier.padding(AppMargin.dim4))
            Box(modifier = Modifier.weight(1.0f)) {
                CustomTextFieldSearch(
                    onValueChange = onValueChange,
                    text = text,
                    onSearch = onSearch,
                    clear = clear
                )
            }
        }
    }
}