package com.ea.eaapp.features.payment.presentation.view.bottomsheet

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.component.button.rectangle.CustomRectangleButton
import com.ea.eaapp.core.theme.AppCornerShape
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize
import com.ea.eaapp.core.theme.colorSilver
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun PayWithBottomSheet(
    navController: NavController,
    sheetState: ModalBottomSheetState,
    scope: CoroutineScope
) {
    Surface(
        color = MaterialTheme.colors.background,
        modifier = Modifier
            .wrapContentHeight()
            .fillMaxWidth()
    ) {
        Column(
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start
        ) {
            Spacer(modifier = Modifier.padding(AppMargin.dim4))

            //region Dash

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Box(
                    modifier = Modifier
                        .width(AppMargin.dim50)
                        .height(AppMargin.dim4)
                        .background(color = colorSilver)
                )
            }

            Spacer(modifier = Modifier.padding(AppMargin.dim4))

            //endregion

            //region Title

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = AppMargin.dim16),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = stringResource(id = R.string.strFilters),
                    color = MaterialTheme.colors.onBackground,
                    modifier = Modifier.fillMaxWidth(),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Icon(
                    painter = painterResource(id = R.drawable.ic_add),
                    contentDescription = "close",
                    tint = MaterialTheme.colors.onBackground,
                    modifier = Modifier
                        .size(AppSize.size20)
                        .graphicsLayer {
                            rotationZ = 45f
                        }
                        .clip(shape = CircleShape)
                        .clickable {
                            scope.launch {
                                sheetState.hide()
                            }
                        }
                )

            }

            //endregion

            //region Add New Card

            AddNewCard()

            //endregion

            //region Button

            CustomRectangleButton(
                onClick = {},
                text = stringResource(id = R.string.strPay),
                withElevation = false
            )
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
            //endregion
        }
    }
}

@Composable
private fun AddNewCard() {
    Row(modifier = Modifier.padding(horizontal = AppMargin.dim16)) {
        Card(
            modifier = Modifier.size(AppSize.size50),
            backgroundColor = MaterialTheme.colors.primary,
            shape = RoundedCornerShape(AppCornerShape.corner4)
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_add),
                contentDescription = "",
                modifier = Modifier.size(AppSize.size10)
            )
        }
        Spacer(modifier = Modifier.padding(AppMargin.dim2))
        Text(
            text = stringResource(id = R.string.strAddNewCard),
            color = MaterialTheme.colors.onBackground
        )
    }
}

