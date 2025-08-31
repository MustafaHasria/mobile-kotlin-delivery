package com.ea.eaapp.features.meal.presentation.view.bottomsheet

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.component.button.rectangle.CustomRectangleButton
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.*
import com.ea.eaapp.features.meal.presentation.component.ItemRecentAddress
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun RecentAddressBottomSheet(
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
            horizontalAlignment = Alignment.Start,
            modifier = Modifier.padding(
                horizontal = AppMargin.dim16
            )
        ) {
            Spacer(modifier = Modifier.padding(AppMargin.dim4))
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
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
            Text(text = stringResource(id = R.string.strDeliveryTo))
            Spacer(modifier = Modifier.padding(AppMargin.dim4))
            Box(
                modifier = Modifier
                    .background(color = Color(0XFF1A676767))
                    .height(1.dp)
                    .fillMaxWidth()
            )
            Spacer(modifier = Modifier.padding(AppMargin.dim4))
            Column {
                ItemRecentAddress(title = "Home, Hay Street, Perth", true)
                ItemRecentAddress(title = "Home, Hay Street, Perth", false)
                ItemRecentAddress(title = "Home, Hay Street, Perth", false)
                ItemRecentAddress(title = "Home, Hay Street, Perth", false)
            }
            Spacer(modifier = Modifier.padding(AppMargin.dim4))
            Box(
                modifier = Modifier
                    .background(color = Color(0XFF1A676767))
                    .height(1.dp)
                    .fillMaxWidth()
            )

            Spacer(modifier = Modifier.padding(AppMargin.dim8))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(AppCornerShape.corner8))
                    .clickable {
                        navController.navigate(AppScreen.AddNewAddressScreen.route)
                        scope.launch {
                            sheetState.hide()
                        }
                    },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_add),
                    contentDescription = "",
                    modifier = Modifier.size(AppSize.size20),
                    tint = MaterialTheme.colors.primary
                )
                Spacer(modifier = Modifier.padding(AppMargin.dim4))
                Text(
                    text = stringResource(id = R.string.strAddNewLocation),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = AppMargin.dim8),
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1,
                    color = MaterialTheme.colors.primary
                )
            }

            Spacer(modifier = Modifier.padding(AppMargin.dim8))

            CustomRectangleButton(
                onClick = { },
                padding = 0.dp,
                text = stringResource(id = R.string.strConfirm),
                withElevation = false
            )
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
        }
    }
}
