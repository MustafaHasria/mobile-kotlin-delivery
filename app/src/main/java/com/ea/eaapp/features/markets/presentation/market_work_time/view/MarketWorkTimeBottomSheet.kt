package com.ea.eaapp.features.markets.presentation.market_work_time.view

import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.app.AppPreferences
import com.ea.eaapp.core.app.Constants
import com.ea.eaapp.core.component.divider.CustomDivider
import com.ea.eaapp.core.component.divider.CustomHandDivider
import com.ea.eaapp.core.component.shimmer.AnimatedShimmer
import com.ea.eaapp.core.component.shimmer.ShimmerItemWorkTime
import com.ea.eaapp.core.functions.getCurrentWorkTime
import com.ea.eaapp.core.theme.AppCornerShape
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.markets.domain.model.MarketWorkTime
import com.ea.eaapp.features.markets.presentation.market_work_time.viewmodel.MarketWorkTimeEvent
import com.ea.eaapp.features.markets.presentation.market_work_time.viewmodel.MarketWorkTimeViewModel
import com.ea.eaapp.features.restaurant.domain.model.WorkTime
import com.ea.eaapp.features.restaurant.presentation.work_time.viewmodel.WorkTimeEvent
import com.ea.eaapp.features.restaurant.presentation.work_time.viewmodel.WorkTimeViewModel
import com.holix.android.bottomsheetdialog.compose.BottomSheetDialog
import com.holix.android.bottomsheetdialog.compose.BottomSheetDialogProperties

@Composable
fun MarketWorkTimeBottomSheet(
    viewModel: MarketWorkTimeViewModel = hiltViewModel(),
    navController: NavController,
    setShowBottomSheet: (Boolean) -> Unit,
    returnValue: () -> Unit,
    marketId: String
) {
    val context = LocalContext.current
    viewModel.onEvent(MarketWorkTimeEvent.MarketIdChange(marketId))
    viewModel.onEvent(MarketWorkTimeEvent.GetMarketWorkTimes)
    BottomSheetDialog(
        onDismissRequest = { setShowBottomSheet(false) },
        properties = BottomSheetDialogProperties(
            dismissWithAnimation = true,
        )
    ) {
        Content(
            navController = navController,
            viewModel = viewModel,
            setShowBottomSheet = setShowBottomSheet,
            returnValue = returnValue,
            context = context
        )
    }
}

@OptIn(ExperimentalMaterialApi::class)
@Composable
private fun Content(
    navController: NavController,
    viewModel: MarketWorkTimeViewModel,
    setShowBottomSheet: (Boolean) -> Unit,
    returnValue: () -> Unit,
    context: Context
) {
    Surface(
        color = MaterialTheme.colors.background,
        modifier = Modifier
            .wrapContentHeight()
            .fillMaxWidth(),
        shape = RoundedCornerShape(
            topStart = AppCornerShape.corner8,
            topEnd = AppCornerShape.corner8
        )
    ) {
        Column(
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start,
        ) {
            Spacer(modifier = Modifier.padding(AppMargin.dim4))
            CustomHandDivider()
            Spacer(modifier = Modifier.padding(AppMargin.dim8))

            //region Title

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = AppMargin.dim16),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_time),
                    contentDescription = null,
                    modifier = Modifier.size(AppSize.size20),
                    tint = MaterialTheme.colors.primary
                )
                Spacer(modifier = Modifier.padding(AppMargin.dim4))
                Text(
                    text = stringResource(id = R.string.strWorkingDays),
                    modifier = Modifier
                        .weight(1.0f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    color = MaterialTheme.colors.onBackground,
                    style = MaterialTheme.typography.subtitle2,
                    fontWeight = FontWeight.W600
                )
                CompositionLocalProvider(LocalMinimumTouchTargetEnforcement provides false) {
                    IconButton(
                        onClick = { setShowBottomSheet(false) }
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_add),
                            contentDescription = null,
                            tint = MaterialTheme.colors.onBackground,
                            modifier = Modifier
                                .size(AppSize.size15)
                                .graphicsLayer {
                                    rotationZ = 45f
                                }
                        )
                    }
                }
            }

            //endregion

            Spacer(modifier = Modifier.padding(AppMargin.dim8))

            CustomDivider()

            val workTimeState = viewModel.getMarketWorkTimesState.value
            when (workTimeState) {
                is DataState.Loading -> {
                    repeat(7) {
                        AnimatedShimmer {
                            ShimmerItemWorkTime(brush = it)
                        }
                    }
                }
                is DataState.Success -> {
                    val workTimes = workTimeState.data
                    if (workTimes.isEmpty()) {
                        EmptyData()
                    } else {
                        ListContent(navController = navController, workTimes = workTimes, viewModel = viewModel)
                    }
                }
                is DataState.Failure -> {}
            }
        }
    }
}

@Composable
private fun ListContent(
    navController: NavController,
    workTimes: List<MarketWorkTime>,
    viewModel: MarketWorkTimeViewModel
) {
    val items by remember {
        mutableStateOf(workTimes)
    }

    LazyColumn {
        items(items.size) {
            ItemWorkTime(items[it])
        }
        item {
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
        }
    }
}

@Composable
private fun ItemWorkTime(
    marketWorkTime: MarketWorkTime
) {
    val isArabic = AppPreferences.getLocale() == Constants.ARABIC_LOCALE_LANG
    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppMargin.dim16)
        ) {
            Text(
                text = if (isArabic) marketWorkTime.arName else marketWorkTime.enName,
                style = MaterialTheme.typography.h1,
                fontWeight = FontWeight.W400,
                color = MaterialTheme.colors.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.weight(1.0f))
            val open = marketWorkTime.openTime.getCurrentWorkTime()
            val close = marketWorkTime.closeTime.getCurrentWorkTime()
            Text(
                text = "$open $close",
                style = MaterialTheme.typography.h1,
                fontWeight = FontWeight.W400,
                color = MaterialTheme.colors.primary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

        }
        Spacer(modifier = Modifier.padding(AppMargin.dim2))
    }
}

@Composable
private fun EmptyData() {
    Column(
        modifier = Modifier
            .height(AppSize.size150)
            .fillMaxWidth(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(id = R.string.strVerificationCodeExpired),
            style = MaterialTheme.typography.subtitle2,
            color = MaterialTheme.colors.onSurface,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}