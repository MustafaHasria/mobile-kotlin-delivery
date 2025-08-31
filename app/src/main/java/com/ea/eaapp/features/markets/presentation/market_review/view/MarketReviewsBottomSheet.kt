package com.ea.eaapp.features.markets.presentation.market_review.view

import android.content.Context
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import coil.annotation.ExperimentalCoilApi
import com.ea.eaapp.R
import com.ea.eaapp.core.app.Constants
import com.ea.eaapp.core.component.divider.CustomDivider
import com.ea.eaapp.core.component.divider.CustomHandDivider
import com.ea.eaapp.core.component.image.CustomCircleImage
import com.ea.eaapp.core.component.shimmer.AnimatedShimmer
import com.ea.eaapp.core.component.shimmer.ShimmerItemReviewRestaurant
import com.ea.eaapp.core.theme.*
import com.ea.eaapp.features.markets.domain.model.MarketReview
import com.ea.eaapp.features.markets.presentation.market_review.viewmodel.MarketReviewViewModel
import com.ea.eaapp.features.markets.presentation.market_review.viewmodel.MarketReviewsEvent
import com.holix.android.bottomsheetdialog.compose.BottomSheetBehaviorProperties
import com.holix.android.bottomsheetdialog.compose.BottomSheetDialog
import com.holix.android.bottomsheetdialog.compose.BottomSheetDialogProperties


@Composable
fun MarketReviewsBottomSheet(
    viewModel: MarketReviewViewModel = hiltViewModel(),
    navController: NavController,
    setShowBottomSheet: (Boolean) -> Unit,
    returnValue: () -> Unit,
    marketId: String
) {
    val context = LocalContext.current
    viewModel.onEvent(MarketReviewsEvent.GetMarketReviews(marketId = marketId))
    BottomSheetDialog(
        onDismissRequest = { setShowBottomSheet(false) },
        properties = BottomSheetDialogProperties(
            dismissWithAnimation = true,
            behaviorProperties = BottomSheetBehaviorProperties(
                skipCollapsed = true,
                halfExpandedRatio = 0.7f,
            )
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
    viewModel: MarketReviewViewModel,
    setShowBottomSheet: (Boolean) -> Unit,
    returnValue: () -> Unit,
    context: Context
) {
    val marketReviews = viewModel.marketReviewsState.collectAsLazyPagingItems()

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
                Text(
                    text = stringResource(id = R.string.strRatingsAndReviews),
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

            Spacer(modifier = Modifier.padding(AppMargin.dim8))
            ListContent(marketReviews, navController, viewModel)

        }
    }

}

@ExperimentalCoilApi
@Composable
fun ListContent(
    marketReviews: LazyPagingItems<MarketReview>,
    navController: NavController,
    viewModel: MarketReviewViewModel,
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
    ) {
        when (marketReviews.loadState.refresh) { //FIRST LOAD
            is LoadState.Error -> {
                item {
                    EmptyData(
                        modifier = Modifier.fillParentMaxSize(),
                        painter = painterResource(id = R.drawable.ic_no_internet),
                        text = stringResource(id = R.string.strWhoops)
                    )
                }
            }
            is LoadState.Loading -> {
                item {
                    Column(
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        repeat(10) {
                            AnimatedShimmer {
                                ShimmerItemReviewRestaurant(it)
                            }
                        }
                    }
                }
            }
            else -> {
                if (marketReviews.itemCount == 0) {
                    item {

                    }
                }
                items(
                    count = marketReviews.itemCount,
                    key = { marketReviews[it]!!.comment }
                ) {
                    ItemMarketReview(marketReviews[it]!!)
                }
            }
        }

        when (marketReviews.loadState.append) { // Pagination
            is LoadState.Error -> {
            }
            is LoadState.Loading -> { // Pagination Loading UI
                item {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        CircularProgressIndicator(
                            modifier = Modifier.align(Alignment.Center),
                            color = MaterialTheme.colors.primary
                        )
                    }
                }
            }
            else -> {}
        }
    }
}

@Composable
private fun ItemMarketReview(marketReview: MarketReview) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = AppMargin.dim16),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            CustomCircleImage(
                size = AppSize.size24,
                onClick = { },
                url = Constants.IMAGE_PATH_USER + marketReview.profilePictureUrl,
                placeHolder = R.drawable.img_male_place_holder,
            )
            Spacer(modifier = Modifier.padding(AppMargin.dim4))
            Text(
                text = marketReview.userName,
                maxLines = 1,
                color = MaterialTheme.colors.onSurface,
                style = MaterialTheme.typography.h1,
                fontWeight = FontWeight.W300,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.padding(AppMargin.dim4))
            Box(
                modifier = Modifier.background(
                    color = MaterialTheme.colors.primary,
                    shape = RoundedCornerShape(AppCornerShape.corner4)
                )
            ) {
                Text(
                    text = marketReview.starsCount.toString(),
                    maxLines = 1,
                    color = colorWhite,
                    style = MaterialTheme.typography.h2,
                    overflow = TextOverflow.Ellipsis,
                    fontWeight = FontWeight.W300,
                    modifier = Modifier.padding(horizontal = AppMargin.dim4)
                )
            }
        }
        Text(
            text = marketReview.comment,
            color = colorSilver,
            textAlign = TextAlign.Start,
            fontWeight = FontWeight.W300,
            style = MaterialTheme.typography.h2,
        )
        Spacer(modifier = Modifier.padding(AppMargin.dim4))
    }
}

@Composable
private fun EmptyData(
    modifier: Modifier,
    painter: Painter,
    text: String
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painter,
            contentDescription = null,
            modifier = Modifier.size(AppSize.size200)
        )

        Text(
            text = text,
            style = MaterialTheme.typography.subtitle1,
            color = MaterialTheme.colors.onBackground,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = AppMargin.dim20)
        )
        Spacer(modifier = Modifier.padding(AppMargin.dim20))
    }
}
