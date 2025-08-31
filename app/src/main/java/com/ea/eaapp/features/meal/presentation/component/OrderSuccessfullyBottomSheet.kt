package com.ea.eaapp.features.meal.presentation.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.Card
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import com.ea.eaapp.R
import com.ea.eaapp.core.theme.*

@Composable
fun OrderSuccessfullyBottomSheet() {
    Card(
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.padding(AppMargin.dim4))
            Box(
                modifier = Modifier
                    .width(AppMargin.dim50)
                    .height(AppMargin.dim4)
                    .background(color = colorBlack)
            )
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
            //Title
            Text(
                text = stringResource(id = R.string.strYouPlaceTheOrderSuccessfully),
                color = MaterialTheme.colors.primary,
                modifier = Modifier.padding(AppMargin.dim16)
            )
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
            Text(
                text = "You placed the order successfully. You will get your food within 25 minutes. Thanks for using our services. Enjoy your food :)",
                color = Color(0xFF717171),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(AppMargin.dim16)
            )
            Spacer(modifier = Modifier.padding(AppMargin.dim8))

            Text(
                text = stringResource(id = R.string.strTrackYourOrder),
                color = MaterialTheme.colors.primary,
                textDecoration = TextDecoration.Underline,
                modifier = Modifier.padding(AppMargin.dim16)
            )
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
        }
    }
}


@Preview(showBackground = true)
@Composable
private fun prev() {
    OrderSuccessfullyBottomSheet()
}