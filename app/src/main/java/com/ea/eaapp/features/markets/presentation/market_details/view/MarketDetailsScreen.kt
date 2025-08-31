package com.ea.eaapp.features.markets.presentation.market_details.view

import android.annotation.SuppressLint
import android.util.Log
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyGridState
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.BlurEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.debugInspectorInfo
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.lerp
import androidx.compose.ui.zIndex
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import coil.request.ImageRequest
import com.ea.eaapp.R
import com.ea.eaapp.core.app.AppPreferences
import com.ea.eaapp.core.app.Constants
import com.ea.eaapp.core.component.ComposableLifecycle
import com.ea.eaapp.core.component.button.circle.CustomCircleButton
import com.ea.eaapp.core.component.button.circle.CustomFloatActionButton
import com.ea.eaapp.core.component.button.toggle.CustomToggleButton
import com.ea.eaapp.core.component.divider.CustomDivider
import com.ea.eaapp.core.component.shimmer.AnimatedShimmer
import com.ea.eaapp.core.component.shimmer.ShimmerMarketCategories
import com.ea.eaapp.core.component.shimmer.ShimmerMarketInfo
import com.ea.eaapp.core.component.shimmer.ShimmerRestaurantProducts
import com.ea.eaapp.core.functions.shareWith
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.*
import com.ea.eaapp.features.common.state_render.ContentScreen
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.markets.domain.model.MarketCategory
import com.ea.eaapp.features.markets.domain.model.MarketDetails
import com.ea.eaapp.features.markets.domain.model.MarketSubCategory
import com.ea.eaapp.features.markets.presentation.composable.item.ItemGridMarketProduct
import com.ea.eaapp.features.markets.presentation.composable.item.ItemProductMarket
import com.ea.eaapp.features.markets.presentation.market_category.view.MarketCategoryBottomSheet
import com.ea.eaapp.features.markets.presentation.market_details.viewmodel.MarketDetailsEvent
import com.ea.eaapp.features.markets.presentation.market_details.viewmodel.MarketDetailsViewModel
import com.ea.eaapp.features.markets.presentation.market_product.view.MarketProductDetailsBottomSheet
import com.ea.eaapp.features.markets.presentation.market_review.view.MarketReviewsBottomSheet
import com.ea.eaapp.features.markets.presentation.market_work_time.view.MarketWorkTimeBottomSheet
import com.ea.eaapp.features.restaurant.presentation.restaurant_details.view.customTabIndicatorOffset
import kotlinx.coroutines.launch


val headerHeight = 175.dp
val toolbarHeight = 85.dp
val collapseRange = headerHeight - toolbarHeight
val avatarSize = 90.dp
val avatarPadding = 3.dp
val paddingMedium = 16.dp
val paddingSmall = 4.dp

val isArabic = AppPreferences.getLocale() == Constants.ARABIC_LOCALE_LANG

@Composable
fun MarketDetailsScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    viewModel: MarketDetailsViewModel = hiltViewModel(),
    paddingValues: PaddingValues,
    marketId: String,
) {
//    val marketId = "d0a8255e-5ac3-4bf2-a07d-08db342b1bf8"
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false, 1))
    Content(navController = navController, viewModel = viewModel)

    ComposableLifecycle { source, event ->
        when (event) {
            Lifecycle.Event.ON_CREATE -> {
                viewModel.onEvent(MarketDetailsEvent.GetMarketDetails(marketId))
                viewModel.onEvent(MarketDetailsEvent.GetMarketCategory(marketId))
                viewModel.onEvent(MarketDetailsEvent.SetMarketId(marketId = marketId))
            }
            Lifecycle.Event.ON_START -> {
            }
            Lifecycle.Event.ON_RESUME -> {
            }
            Lifecycle.Event.ON_PAUSE -> {
            }
            Lifecycle.Event.ON_STOP -> {
            }
            Lifecycle.Event.ON_DESTROY -> {
            }
        }
    }

    if (viewModel.formState.isOpenWorkTimeBottomSheet) {
        MarketWorkTimeBottomSheet(
            navController = navController,
            setShowBottomSheet = {
                viewModel.onEvent(MarketDetailsEvent.OpenWorkTimeBottomSheetChange(it))
            },
            returnValue = {},
            marketId = marketId
        )
    }
    if (viewModel.formState.isOpenReviewsBottomSheet) {
        MarketReviewsBottomSheet(
            navController = navController,
            setShowBottomSheet = {
                viewModel.onEvent(MarketDetailsEvent.OpenReviewsBottomSheetChange(it))
            },
            returnValue = {},
            marketId = marketId
        )
    }
    if (viewModel.formState.isOpenProductDetailsBottomSheet) {
        MarketProductDetailsBottomSheet(
            navController = navController,
            setShowBottomSheet = {
                viewModel.onEvent(MarketDetailsEvent.OpenProductDetailsBottomSheetChange(it))
            },
            returnValue = {},
            productId = viewModel.formState.productId,
            marketName = viewModel.formState.name
        )
    }
    if (viewModel.formState.isOpenCategoryBottomSheet) {
        MarketCategoryBottomSheet(
            navController = navController,
            setShowBottomSheet = {
                viewModel.onEvent(MarketDetailsEvent.OpenCategoryBottomSheetChange(it))
            },
            returnValue = {},
            viewModel = viewModel,
            categories = viewModel.formState.categories
        )
    }
}

@Composable
private fun Content(
    navController: NavController,
    viewModel: MarketDetailsViewModel,
) {
    val marketDetailsState = viewModel.marketDetailsState.value

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colors.background
    ) {
        when (marketDetailsState) {
            is DataState.Loading -> {
                AnimatedShimmer {
                    ShimmerMarketInfo(brush = it)
                }
            }
            is DataState.Success -> {
                LargeAppBar(
                    viewModel = viewModel,
                    navController = navController,
                    marketDetails = marketDetailsState.data
                )
            }
            is DataState.Failure -> {
            }
        }
    }
}

//region Collapsing

@Composable
fun LargeAppBar(
    viewModel: MarketDetailsViewModel,
    navController: NavController,
    marketDetails: MarketDetails,
) {
    val scrollState = rememberScrollState()
    val titleHeight = remember { mutableStateOf(0f) }
    val collapseRangePx = with(LocalDensity.current) { collapseRange.toPx() }
    val avatarSizePx = with(LocalDensity.current) { avatarSize.toPx() }
    val profileNameTopPaddingPx = with(LocalDensity.current) { paddingSmall.toPx() }
    val paddingMediumPx = with(LocalDensity.current) { paddingMedium.toPx() }

    val collapseRangeReached = remember {
        derivedStateOf {
            scrollState.value >= (collapseRangePx)
        }
    }

    val avatarZIndex = remember {
        derivedStateOf {
            if (collapseRangeReached.value)
                0f
            else
                2f
        }
    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        BodyMarket(
            scrollState,
            titleHeight,
            Modifier.zIndex(0f),
            viewModel,
            navController,
            marketDetails = marketDetails
        )
        ImageHeader(scrollState, collapseRangePx, Modifier.zIndex(1f), marketDetails)
        Avatar(
            scrollState,
            collapseRangePx,
            paddingMediumPx,
            collapseRangeReached,
            avatarZIndex,
            marketDetails
        )
//        Toolbar(
//            scrollState,
//            collapseRangePx,
//            titleHeight,
//            avatarSizePx,
//            profileNameTopPaddingPx,
//            collapseRangeReached,
//            Modifier.zIndex(3f)
//        )
        ToolbarActions(
            viewModel,
            Modifier
                .zIndex(4f)
                .statusBarsPadding(), navController
        )
    }
}

@Composable
fun ImageHeader(
    scrollState: ScrollState,
    collapseRangePx: Float,
    modifier: Modifier,
    marketDetails: MarketDetails,
) {
    val context = LocalContext.current
    val image = rememberAsyncImagePainter(
        model = ImageRequest.Builder(context)
            .diskCacheKey(Constants.IMAGE_PATH_MARKET + marketDetails.backgroundImageUrl)
            .memoryCacheKey(Constants.IMAGE_PATH_MARKET + marketDetails.backgroundImageUrl)
            .data(Constants.IMAGE_PATH_MARKET + marketDetails.backgroundImageUrl)
            .build(),
        placeholder = painterResource(id = R.drawable.img_restaurant_place_holder),
        error = painterResource(id = R.drawable.img_restaurant_place_holder),
    )
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(headerHeight)
            .graphicsLayer {
                val collapseFraction = (scrollState.value / collapseRangePx).coerceIn(0f, 1f)
                val yTranslation = lerp(
                    0.dp,
                    -(headerHeight - toolbarHeight),
                    collapseFraction
                )
                translationY = yTranslation.toPx()

                val blur = lerp(0.dp, 3.dp, collapseFraction)
                if (blur != 0.dp) {
                    renderEffect = BlurEffect(blur.toPx(), blur.toPx(), TileMode.Decal)
                }
            }
    ) {
        Image(
            painter = image,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .clip(
                    RoundedCornerShape(
                        bottomEnd = AppCornerShape.corner8,
                        bottomStart = AppCornerShape.corner8
                    )
                )
        )
    }
}

@Composable
fun Avatar(
    scrollState: ScrollState,
    collapseRangePx: Float,
    paddingPx: Float,
    switch: State<Boolean>,
    avatarZIndex: State<Float>,
    marketDetails: MarketDetails,
) {
    val context = LocalContext.current
    val image = rememberAsyncImagePainter(
        model = ImageRequest.Builder(context)
            .diskCacheKey(Constants.IMAGE_PATH_MARKET + marketDetails.imageUrl)
            .memoryCacheKey(Constants.IMAGE_PATH_MARKET + marketDetails.imageUrl)
            .data(Constants.IMAGE_PATH_MARKET + marketDetails.imageUrl)
            .build(),
        placeholder = painterResource(id = R.drawable.img_restaurant_place_holder),
        error = painterResource(id = R.drawable.img_restaurant_place_holder),
    )
    Box(
        modifier = Modifier
            .zIndex(avatarZIndex.value)
            .graphicsLayer {
                val collapseFraction = (scrollState.value / collapseRangePx).coerceIn(0f, 1f)
                val scaleXY = lerp(
                    1.dp,
                    0.5.dp,
                    collapseFraction
                )

                val yTranslation = lerp(
                    headerHeight - (avatarSize / 2),
                    toolbarHeight - (avatarSize * ((1.dp - scaleXY) / 2.dp)),
                    collapseFraction
                )

                translationY = if (switch.value)
                    (toolbarHeight.toPx() - (avatarSize.toPx() * ((1.dp - scaleXY) / 2.dp)) -
                            (scrollState.value - collapseRange.toPx()))
                else
                    yTranslation.toPx()

                translationX = paddingPx

                scaleX = scaleXY.value
                scaleY = scaleXY.value
            }
    ) {
        Image(
            painter = image,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(avatarSize)
                .clip(CircleShape)
                .border(
                    width = avatarPadding,
                    color = MaterialTheme.colors.surface,
                    shape = CircleShape
                )
        )
    }
}

@Composable
fun ToolbarActions(
    viewModel: MarketDetailsViewModel,
    modifier: Modifier,
    navController: NavController,
) {
    val context = LocalContext.current
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = AppMargin.dim8)
            .padding(horizontal = AppMargin.dim16),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        CustomCircleButton(
            painter = painterResource(id = R.drawable.ic_back),
            iconColor = MaterialTheme.colors.onBackground,
            onClick = {
                if (viewModel.formState.mode == 1)
                    viewModel.onEvent(MarketDetailsEvent.ModeChanged(0))
                else
                    navController.popBackStack()
            },
            withBorder = 1,
            isBackButton = true,
        )
        Spacer(modifier = Modifier.weight(1f))

        Row(
            verticalAlignment = Alignment.CenterVertically,
        ) {
            CustomCircleButton(
                painter = painterResource(id = R.drawable.ic_search),
                iconColor = MaterialTheme.colors.onBackground,
                onClick = {
                    navController.navigate(AppScreen.SearchScreen.route)
                },
                withBorder = 1,
            )
            Spacer(modifier = Modifier.width(AppSize.size8))
            CustomCircleButton(
                painter = painterResource(id = R.drawable.ic_share),
                iconColor = MaterialTheme.colors.onBackground,
                onClick = {
                    shareWith(context, "Test Message")
                },
                withBorder = 1,
            )
        }
    }
}

@Composable
fun SmallAppBar(
    scrollState: ScrollState,
    collapseRangePx: Float,
    titleHeight: MutableState<Float>,
    avatarSizePx: Float,
    profileNameTopPaddingPx: Float,
    showToolbar: State<Boolean>,
    modifier: Modifier,
) {
    val showTitle by remember {
        derivedStateOf {
            scrollState.value >=
                    collapseRangePx + avatarSizePx / 2 + profileNameTopPaddingPx + titleHeight.value
        }
    }

    val title = buildAnnotatedString {
        withStyle(
            style = SpanStyle(
                fontSize = AppText.dim16,
                fontWeight = FontWeight.W600,
                fontStyle = FontStyle.Normal,
                fontFamily = fontPoppins,
                color = MaterialTheme.colors.onBackground
            )
        ) {
            append("mac")
        }
    }

    AnimatedVisibility(
        visible = showToolbar.value,
        enter = fadeIn(animationSpec = tween(600)),
        exit = fadeOut(animationSpec = tween(600)),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(colorGreen)
        ) {
            Spacer(modifier = Modifier.statusBarsPadding())
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = paddingMedium)
                    .height(toolbarHeight),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (showTitle) {
                    Spacer(modifier = Modifier.padding(35.dp))
                    Image(
                        painter = painterResource(id = R.drawable.img_pizza),
                        contentDescription = "",
                        modifier = Modifier
                            .size(AppSize.size35)
                            .clip(CircleShape)
                            .border(avatarPadding, MaterialTheme.colors.onBackground, CircleShape)
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim4))
                    Text(text = title)
                }
            }
        }
    }
}

//endregion

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun BodyMarket(
    scrollState: ScrollState,
    titleHeight: MutableState<Float>,
    modifier: Modifier,
    viewModel: MarketDetailsViewModel,
    navController: NavController,
    marketDetails: MarketDetails,
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxSize()
//            .verticalScroll(scrollState)
    ) {
        val lazyGridScrollState = rememberLazyGridState()
        Spacer(Modifier.height(headerHeight))

        val lazyScrollState = rememberLazyListState()

        //region cart

        Box(
            modifier = Modifier
                .align(Alignment.End)
                .padding(horizontal = AppMargin.dim16)
                .padding(top = AppMargin.dim8)
        ) {
            CustomFloatActionButton(
                painter = painterResource(id = R.drawable.ic_cart_empty),
                iconColor = MaterialTheme.colors.onBackground,
                withBorder = 2,
                onClick = {
                    // todo  navController.navigate(AppScreen.CheckOutMealScreen.route)
                },
            )
        }

        //endregion

        //region Restaurant Name

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = AppMargin.dim16),
            verticalAlignment = Alignment.CenterVertically
        ) {
            CompositionLocalProvider(LocalMinimumTouchTargetEnforcement provides false) {
                IconButton(
                    onClick = {
                        viewModel.onEvent(MarketDetailsEvent.OpenWorkTimeBottomSheetChange(true))
                    }
                ) {
                    Icon(
                        painter = if (marketDetails.isOpen)
                            painterResource(id = R.drawable.ic_open)
                        else
                            painterResource(id = R.drawable.ic_close),
                        contentDescription = null,
                        tint = if (marketDetails.isOpen)
                            MaterialTheme.colors.primary
                        else
                            MaterialTheme.colors.error,
                        modifier = Modifier.width(AppSize.size25)
                    )
                }
            }

            Text(
                text = marketDetails.name,
                modifier = Modifier
                    .weight(1.0f)
                    .padding(horizontal = AppMargin.dim8),
                style = MaterialTheme.typography.subtitle1,
                color = MaterialTheme.colors.onBackground,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        //endregion

        //region Info

        Spacer(modifier = Modifier.padding(AppMargin.dim8))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = AppMargin.dim16)
        ) {
            Column(modifier = Modifier.weight(1.2f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_star),
                        contentDescription = null,
                        modifier = Modifier.size(AppSize.size20),
                        tint = MaterialTheme.colors.primary
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim2))
                    Text(
                        text = marketDetails.rate.toString(),
                        color = MaterialTheme.colors.onSurface,
                        style = MaterialTheme.typography.subtitle2,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim4))
                    Text(
                        text = marketDetails.reviewsCount.toString() + " " + stringResource(id = R.string.strReviews),
                        color = MaterialTheme.colors.onSurface,
                        style = MaterialTheme.typography.subtitle2,
                        maxLines = 1,
                        textDecoration = TextDecoration.Underline,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.clickable {
                            viewModel.onEvent(
                                MarketDetailsEvent.OpenReviewsBottomSheetChange(
                                    true
                                )
                            )
                        }
                    )
                }
                Spacer(modifier = Modifier.padding(AppMargin.dim8))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_wallet),
                        contentDescription = null,
                        modifier = Modifier.size(AppSize.size20),
                        tint = MaterialTheme.colors.primary
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim4))
                    Text(
                        text = marketDetails.minimumOrderPrice.toString(),
                        color = MaterialTheme.colors.onSurface,
                        style = MaterialTheme.typography.subtitle2,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim4))
                    Text(
                        text = stringResource(id = R.string.strMinimumOrder),
                        color = MaterialTheme.colors.onSurface,
                        style = MaterialTheme.typography.subtitle2,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
            Column(modifier = Modifier.weight(0.8f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_outline_location),
                        contentDescription = null,
                        modifier = Modifier.size(AppSize.size20),
                        tint = MaterialTheme.colors.primary
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim4))
                    Text(
                        text = marketDetails.cityName,
                        color = MaterialTheme.colors.onSurface,
                        style = MaterialTheme.typography.subtitle2,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Spacer(modifier = Modifier.padding(AppMargin.dim8))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_outline_delevary),
                        contentDescription = null,
                        modifier = Modifier.size(AppSize.size20),
                        tint = MaterialTheme.colors.primary
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim4))
                    Text(
                        text = marketDetails.deliveryCost.toString() + "$",
                        color = MaterialTheme.colors.onSurface,
                        style = MaterialTheme.typography.subtitle2,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim4))
                    Text(
                        text = stringResource(id = R.string.strDelivery),
                        color = MaterialTheme.colors.onSurface,
                        style = MaterialTheme.typography.subtitle2,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }

        //endregion

        //region Categories

        if (viewModel.formState.mode == 0) {
            Divider(
                modifier = Modifier
                    .padding(AppMargin.dim12)
                    .fillMaxWidth(),
                color = colorSilver
            )

            Box(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = stringResource(id = R.string.strCategories),
                    modifier = Modifier
                        .padding(horizontal = AppMargin.dim12),
                    style = MaterialTheme.typography.subtitle1,
                    color = MaterialTheme.colors.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.padding(AppMargin.dim8))

            val marketCategoriesState = viewModel.marketCategoryState.value

            when (marketCategoriesState) {
                is DataState.Loading -> {
                    AnimatedShimmer {
                        ShimmerMarketCategories(brush = it)
                    }
                }
                is DataState.Success -> {
                    if (marketCategoriesState.data.isNotEmpty()) {
                        viewModel.onEvent(MarketDetailsEvent.SetCategories(marketCategoriesState.data))
                        Categories(
                            lazyGridScrollState,
                            categories = marketCategoriesState.data,
                            viewModel = viewModel
                        )
                    }
                }
                is DataState.Failure -> {

                }
            }
        }

        //endregion

        //region Product

        else {

            val lazyGridProductScrollState = rememberLazyGridState()

            Box(modifier = Modifier.fillMaxWidth()) {
                CustomToggleButton(
                    state = viewModel.formState.modeOne,
                    onClickCard = { viewModel.onEvent(MarketDetailsEvent.ModeOneChanged(0)) },
                    onClickList = { viewModel.onEvent(MarketDetailsEvent.ModeOneChanged(1)) },
                    modifier = Modifier.padding(
                        start = AppMargin.dim16,
                        end = AppMargin.dim16,
                        bottom = AppMargin.dim16,
                        top = AppMargin.dim16
                    )
                )
            }

            Divider(
                modifier = Modifier
                    .padding(horizontal = AppMargin.dim12)
                    .fillMaxWidth(),
                color = colorSilver
            )

            val marketSubCategoriesState = viewModel.marketSubCategoryState.value

            when (marketSubCategoriesState) {
                is DataState.Loading -> {
                    Spacer(modifier = Modifier.padding(top = AppMargin.dim8))
                    AnimatedShimmer {
                        ShimmerMarketCategories(brush = it)
                    }
                }
                is DataState.Success -> {
                    if (marketSubCategoriesState.data.isNotEmpty()) {

                        SubCategories(
                            lazyGridScrollState,
                            subCategories = marketSubCategoriesState.data,
                            viewModel = viewModel
                        )
                    }
                }
                is DataState.Failure -> {

                }
            }

            Spacer(modifier = Modifier.padding(AppMargin.dim4))

            val marketProductsState = viewModel.marketProductPartState.value

            when (marketProductsState) {
                is DataState.Loading -> {
                    repeat(3) {
                        AnimatedShimmer {
                            ShimmerRestaurantProducts(brush = it)
                            Spacer(modifier = Modifier.padding(AppMargin.dim4))
                        }
                    }
                }
                is DataState.Success -> {
                    val result = marketProductsState.data
                    if (viewModel.formState.modeOne == 1) {
                        LazyColumn(
                            state = lazyScrollState
                        ) {

                            items(marketProductsState.data.size) {
                                viewModel.observeScrollerLazyColumn.value = it
                                viewModel.onEvent(MarketDetailsEvent.ChangeList(result[it].products))
                                Row(modifier = Modifier.fillMaxWidth()) {
                                    Text(
                                        text = result[it].name,
                                        modifier = Modifier
                                            .padding(start = AppMargin.dim12),
                                        style = MaterialTheme.typography.body2,
                                        color = MaterialTheme.colors.onBackground,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )

                                    Spacer(modifier = Modifier.padding(AppMargin.dim4))

                                    Text(
                                        text = "(${result[it].productsCount})",
                                        style = MaterialTheme.typography.body2,
                                        color = colorSilver,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                        textDecoration = TextDecoration.Underline
                                    )
                                }

                                viewModel.formState.listProduct.forEach {

                                    Spacer(modifier = Modifier.padding(AppMargin.dim4))

                                    ItemProductMarket(
                                        product = it,
                                        onClick = {
                                            viewModel.onEvent(MarketDetailsEvent.SetProductId(it.id))
                                            viewModel.onEvent(
                                                MarketDetailsEvent.OpenProductDetailsBottomSheetChange(
                                                    true
                                                )
                                            )
                                        })

                                }
                            }

                        }
                    } else {

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .verticalScroll(rememberScrollState())
                        ) {


                        marketProductsState.data.forEach {

                            viewModel.onEvent(MarketDetailsEvent.ChangeListGrid(it.products))

                            Row(modifier = Modifier.fillMaxWidth()) {
                                Text(
                                    text = it.name,
                                    modifier = Modifier
                                        .padding(start = AppMargin.dim12),
                                    style = MaterialTheme.typography.body2,
                                    color = MaterialTheme.colors.onBackground,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )

                                Spacer(modifier = Modifier.padding(AppMargin.dim4))

                                Text(
                                    text = "(${it.productsCount})",
                                    style = MaterialTheme.typography.body2,
                                    color = colorSilver,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    textDecoration = TextDecoration.Underline
                                )
                            }

                            Spacer(modifier = Modifier.padding(AppMargin.dim4))

                            ItemGridMarketProduct(
                                product = viewModel.formState.listProductGrid,
                                lazyGridScrollState = lazyGridProductScrollState,
                                onClick = {
                                    viewModel.onEvent(MarketDetailsEvent.SetProductId(it))
                                    viewModel.onEvent(
                                        MarketDetailsEvent.OpenProductDetailsBottomSheetChange(
                                            true
                                        ))
                                }
                            )

                        }
                    }
                    }

                }

                is DataState.Failure -> {

                }
            }


        }


        //endregion


        //endregion
    }
}

@Composable
fun SubCategories(
    lazyGridScrollState: LazyGridState,
    subCategories: List<MarketSubCategory>,
    viewModel: MarketDetailsViewModel,
) {
    val coroutineScope = rememberCoroutineScope()
    val density = LocalDensity.current
    val tabWidths = remember {
        val tabWidthStateList = mutableStateListOf<Dp>()
        repeat(subCategories.size) {
            tabWidthStateList.add(0.dp)
        }
        tabWidthStateList
    }
    var selectedTabIndex by remember {
        mutableStateOf(0)
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = AppMargin.dim12),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {

        Row(
            modifier = Modifier
                .wrapContentSize()
                .background(
                    shape = RoundedCornerShape(AppCornerShape.corner8),
                    color = MaterialTheme.colors.primary
                )
                .clip(RoundedCornerShape(AppCornerShape.corner8))
                .clickable {
                    viewModel.onEvent(MarketDetailsEvent.OpenCategoryBottomSheetChange(true))
                }
                .padding(
                    start = AppMargin.dim8,
                    top = AppMargin.dim4,
                    bottom = AppMargin.dim4,
                    end = AppMargin.dim4
                ),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_category),
                contentDescription = null,
                modifier = Modifier
                    .size(AppSize.size15),
                tint = colorWhite,
            )
            Spacer(modifier = Modifier.padding(AppMargin.dim2))
            Text(
                text = if (!viewModel.formState.name.isEmpty()) viewModel.formState.name else "",
                style = MaterialTheme.typography.subtitle2,
                color = colorWhite,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(end = AppMargin.dim8)
            )
        }

        Row(
            modifier = Modifier
                .weight(0.8f)
                .padding(AppMargin.dim4)
        ) {


            ScrollableTabRow(
                edgePadding = 0.dp,
                selectedTabIndex = selectedTabIndex,
                backgroundColor = Color.Transparent,
                contentColor = MaterialTheme.colors.primary,
                indicator = { tabPositions ->
                    TabRowDefaults.Indicator(
                        modifier = Modifier.customTabIndicatorOffset(
                            currentTabPosition = tabPositions[selectedTabIndex],
                            tabWidth = tabWidths[selectedTabIndex]
                        )
                    )
                },
                divider = {
                    CustomDivider()
                }
            ) {
                subCategories.forEachIndexed { tabIndex, tab ->
                    Tab(
                        selected = selectedTabIndex == tabIndex,
                        onClick = {
                            selectedTabIndex = tabIndex
                            coroutineScope.launch {
//                        val index = meals.indices.find { it -> meals[it].categoryId == categories[tabIndex].id }
//                        if (index != null) {
//                            lazyGridScrollState.animateScrollToItem(index = index)
//                        }
                            }
                        },
                        selectedContentColor = MaterialTheme.colors.primary,
                        unselectedContentColor = MaterialTheme.colors.onSurface,
                        text = {
                            Text(
                                text = tab.name,
                                style = MaterialTheme.typography.subtitle2,
                                onTextLayout = { textLayoutResult ->
                                    tabWidths[tabIndex] =
                                        with(density) { textLayoutResult.size.width.toDp() }
                                }
                            )
                        }
                    )
                }
            }
        }

    }

}

//region Categories

@Composable
private fun Categories(
    lazyGridScrollState: LazyGridState,
    categories: List<MarketCategory>,
    viewModel: MarketDetailsViewModel,
) {
    LazyVerticalGrid(
        state = lazyGridScrollState,
        modifier = Modifier.padding(horizontal = AppMargin.dim4),
        columns = GridCells.Fixed(3),
        content = {
            items(categories.size) {
                val context = LocalContext.current
                val url = Constants.IMAGE_PATH_MARKET + categories[it].imageUrl
                val image = rememberAsyncImagePainter(
                    model = ImageRequest.Builder(context)
                        .diskCacheKey(url)
                        .memoryCacheKey(url)
                        .data(url)
                        .build(),
                    placeholder = painterResource(id = R.drawable.img_restaurant_place_holder),
                    error = painterResource(id = R.drawable.img_restaurant_place_holder),
                )
                Column(
                    modifier = Modifier
                        .padding(vertical = AppMargin.dim2)
                        .clickable {
                            viewModel.onEvent(MarketDetailsEvent.ChangeName(categories[it].name))
                            viewModel.onEvent(MarketDetailsEvent.ModeChanged(1))
                            viewModel.onEvent(MarketDetailsEvent.GetMarketSubCategory(categories[it].id))
                            viewModel.onEvent(MarketDetailsEvent.GetMarketProductPart(categories[it].id))
                        },
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Image(
                        painter = image,
                        contentScale = ContentScale.FillHeight,
                        contentDescription = null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(AppSize.size100)
                            .clip(CutCornerShape(AppCornerShape.corner16))
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim2))
                    Text(
                        text = categories[it].name,
                        color = MaterialTheme.colors.primary,
                        style = MaterialTheme.typography.subtitle2,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )

                }
            }
        }
    )

}

fun Modifier.customTabIndicatorOffset(
    currentTabPosition: TabPosition,
    tabWidth: Dp,
): Modifier = composed(
    inspectorInfo = debugInspectorInfo {
        name = "customTabIndicatorOffset"
        value = currentTabPosition
    }
) {
    val currentTabWidth by animateDpAsState(
        targetValue = tabWidth,
        animationSpec = tween(durationMillis = 250, easing = FastOutSlowInEasing)
    )
    val indicatorOffset by animateDpAsState(
        targetValue = ((currentTabPosition.left + currentTabPosition.right - tabWidth) / 2),
        animationSpec = tween(durationMillis = 250, easing = FastOutSlowInEasing)
    )
    fillMaxWidth()
        .wrapContentSize(Alignment.BottomStart)
        .offset(x = indicatorOffset)
        .width(currentTabWidth)
        .height(3.dp)
        .clip(RoundedCornerShape(AppCornerShape.corner4))
        .background(
            color = MaterialTheme.colors.primary,
            shape = RoundedCornerShape(AppCornerShape.corner4)
        )
}


