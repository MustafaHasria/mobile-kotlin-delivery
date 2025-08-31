package com.ea.eaapp.features.restaurant.presentation.restaurant_details.view

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.*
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
import com.ea.eaapp.core.component.shimmer.ShimmerRestaurantCategories
import com.ea.eaapp.core.component.shimmer.ShimmerRestaurantInfo
import com.ea.eaapp.core.component.shimmer.ShimmerRestaurantProducts
import com.ea.eaapp.core.functions.shareWith
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.*
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.meal.presentation.drink.view.DrinkBottomSheet
import com.ea.eaapp.features.restaurant.domain.model.Restaurant
import com.ea.eaapp.features.restaurant.domain.model.RestaurantCategory
import com.ea.eaapp.features.restaurant.domain.model.RestaurantMeal
import com.ea.eaapp.features.restaurant.presentation.component.item.ItemRestaurantMealCard
import com.ea.eaapp.features.restaurant.presentation.component.item.ItemRestaurantMealList
import com.ea.eaapp.features.restaurant.presentation.restaurant_details.viewmodel.RestaurantDetailsEvent
import com.ea.eaapp.features.restaurant.presentation.restaurant_details.viewmodel.RestaurantDetailsViewModel
import com.ea.eaapp.features.restaurant.presentation.restaurant_review.view.RestaurantReviewsBottomSheet
import com.ea.eaapp.features.restaurant.presentation.work_time.view.WorkTimeBottomSheet
import kotlinx.coroutines.launch

val headerHeight = 175.dp
val toolbarHeight = 85.dp
val collapseRange = headerHeight - toolbarHeight
val avatarSize = 90.dp
val avatarPadding = 3.dp
val paddingMedium = 16.dp
val paddingSmall = 4.dp

@Composable
fun RestaurantDetailsScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    viewModel: RestaurantDetailsViewModel = hiltViewModel(),
    paddingValues: PaddingValues,
    restaurantId: String
) {
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false, 1))
    Content(navController = navController, viewModel = viewModel)
    ComposableLifecycle { source, event ->
        when (event) {
            Lifecycle.Event.ON_CREATE -> {
                viewModel.onEvent(RestaurantDetailsEvent.GetRestaurantDetails(restaurantId))
                viewModel.onEvent(RestaurantDetailsEvent.GetRestaurantCategories(restaurantId))
                viewModel.onEvent(RestaurantDetailsEvent.GetRestaurantProducts(restaurantId))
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
        WorkTimeBottomSheet(
            navController = navController,
            setShowBottomSheet = {
                viewModel.onEvent(RestaurantDetailsEvent.OpenWorkTimeBottomSheetChange(it))
            },
            returnValue = {},
            restaurantId = restaurantId
        )
    }
    if (viewModel.formState.isOpenReviewsBottomSheet) {
        RestaurantReviewsBottomSheet(
            navController = navController,
            setShowBottomSheet = {
                viewModel.onEvent(RestaurantDetailsEvent.OpenReviewsBottomSheetChange(it))
            },
            returnValue = {},
            restaurantId = restaurantId
        )
    }
    if (viewModel.formState.isOpenDrinkBottomSheet) {
        DrinkBottomSheet(
            navController = navController,
            setShowBottomSheet = {
                viewModel.onEvent(RestaurantDetailsEvent.OpenDrinkBottomSheetChange(it))
            },
            returnValue = {},
            productId = viewModel.formState.productId
        )
    }
}

@Composable
private fun Content(
    navController: NavController,
    viewModel: RestaurantDetailsViewModel,
) {
    val restaurantDetailsState = viewModel.restaurantDetailsState.value

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colors.background
    ) {
        when (restaurantDetailsState) {
            is DataState.Loading -> {
                AnimatedShimmer {
                    ShimmerRestaurantInfo(brush = it)
                }
            }

            is DataState.Success -> {
                LargeAppBar(
                    viewModel = viewModel,
                    navController = navController,
                    restaurant = restaurantDetailsState.data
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
    viewModel: RestaurantDetailsViewModel,
    navController: NavController,
    restaurant: Restaurant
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
        Body(
            scrollState,
            titleHeight,
            Modifier.zIndex(0f),
            viewModel,
            navController,
            restaurant = restaurant
        )
        ImageHeader(scrollState, collapseRangePx, Modifier.zIndex(1f), restaurant)
        Avatar(
            scrollState,
            collapseRangePx,
            paddingMediumPx,
            collapseRangeReached,
            avatarZIndex,
            restaurant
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
    restaurant: Restaurant
) {
    val context = LocalContext.current
    val url = Constants.IMAGE_PATH_RESTAURANT + restaurant.backgroundImageUrl + ".jpg"
    val image = rememberAsyncImagePainter(
        model = ImageRequest.Builder(context)
            .diskCacheKey(url)
            .memoryCacheKey(url)
            .data(url)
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
    restaurant: Restaurant
) {
    val context = LocalContext.current
    val url = Constants.IMAGE_PATH_RESTAURANT + restaurant.imageUrl + ".jpg"
    val image = rememberAsyncImagePainter(
        model = ImageRequest.Builder(context)
            .diskCacheKey(url)
            .memoryCacheKey(url)
            .data(url)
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
//                    navController.navigate(AppScreen.SearchScreen.route)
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
    modifier: Modifier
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
fun Body(
    scrollState: ScrollState,
    titleHeight: MutableState<Float>,
    modifier: Modifier,
    viewModel: RestaurantDetailsViewModel,
    navController: NavController,
    restaurant: Restaurant
) {
    Column(
        modifier = modifier
            .fillMaxSize()
//            .verticalScroll(scrollState)
    ) {
        val lazyScrollState = rememberLazyListState()
        Spacer(Modifier.height(headerHeight))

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
                        viewModel.onEvent(RestaurantDetailsEvent.OpenWorkTimeBottomSheetChange(true))
                    }
                ) {
                    Icon(
                        painter = if (restaurant.isOpen)
                            painterResource(id = R.drawable.ic_open)
                        else
                            painterResource(id = R.drawable.ic_close),
                        contentDescription = null,
                        tint = if (restaurant.isOpen)
                            MaterialTheme.colors.primary
                        else
                            MaterialTheme.colors.error,
                        modifier = Modifier.width(AppSize.size25)
                    )
                }
            }

            Text(
                text = restaurant.name,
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
                    Spacer(modifier = Modifier.padding(AppMargin.dim4))
                    Text(
                        text = restaurant.rating.toString(),
                        color = MaterialTheme.colors.onSurface,
                        style = MaterialTheme.typography.subtitle2,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim4))
                    Text(
                        text = restaurant.reviewsCount.toString() + " " + stringResource(id = R.string.strReviews),
                        color = MaterialTheme.colors.onSurface,
                        style = MaterialTheme.typography.subtitle2,
                        maxLines = 1,
                        textDecoration = TextDecoration.Underline,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.clickable {
                            viewModel.onEvent(
                                RestaurantDetailsEvent.OpenReviewsBottomSheetChange(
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
                        text = restaurant.minimumOrderPrice.toString(),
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
                        text = "New York City",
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
                        text = restaurant.priceToDeliver.toString() + "$",
                        color = MaterialTheme.colors.onSurface,
                        style = MaterialTheme.typography.subtitle2,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim4))
                    Text(
                        text = "Delivery",
                        color = MaterialTheme.colors.onSurface,
                        style = MaterialTheme.typography.subtitle2,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }

        //endregion

        //region Categories && Products

        CustomToggleButton(
            state = viewModel.formState.mode,
            onClickCard = { viewModel.onEvent(RestaurantDetailsEvent.ModeChanged(0)) },
            onClickList = { viewModel.onEvent(RestaurantDetailsEvent.ModeChanged(1)) },
            modifier = Modifier.padding(
                start = AppMargin.dim16,
                end = AppMargin.dim16,
                top = AppMargin.dim16
            )
        )

        val restaurantCategoriesState = viewModel.restaurantCategoriesState.value
        val restaurantProductsState = viewModel.restaurantProductsState.value

        when (restaurantProductsState) {
            is DataState.Loading -> {
                repeat(3) {
                    AnimatedShimmer {
                        ShimmerRestaurantProducts(brush = it)
                        Spacer(modifier = Modifier.padding(AppMargin.dim4))
                    }
                }
            }

            is DataState.Success -> {
                when (restaurantCategoriesState) {
                    is DataState.Loading -> {
                        AnimatedShimmer {
                            ShimmerRestaurantCategories(brush = it)
                        }
                    }

                    is DataState.Success -> {
                        if (restaurantCategoriesState.data.isNotEmpty()) {
                            Categories(
                                lazyScrollState,
                                categories = restaurantCategoriesState.data,
                                viewModel = viewModel,
                                restaurantMeals = restaurantProductsState.data
                            )
                        }
                    }

                    is DataState.Failure -> {

                    }
                }
                Spacer(modifier = Modifier.padding(AppMargin.dim4))

                LazyColumn(
                    state = lazyScrollState
                ) {
                    val result = restaurantProductsState.data
                    items(restaurantProductsState.data.size) {
                        viewModel.observeScrollerLazyColumn.value = it
                        if (viewModel.formState.mode == 0) {
                            ItemRestaurantMealCard(
                                item = result[it],
                                onClick = {
                                    when (it.displayType) {
                                        0 -> { // meal
                                            navController.navigate(AppScreen.MealScreen.route + "/${restaurant.id}/${it.id}/${restaurant.isOpen}")
                                        }

                                        1 -> { // combo

                                        }

                                        else -> { // drink
                                            viewModel.onEvent(
                                                RestaurantDetailsEvent.OpenDrinkBottomSheetChange(
                                                    true
                                                )
                                            )
//                                        navController.navigate(AppScreen.ComboMealScreen.route)
                                        }
                                    }
                                },
                            )
                        } else {
                            ItemRestaurantMealList(
                                item = result[it],
                                onClick = {
                                    when (it.displayType) {
                                        0 -> { // meal
                                            navController.navigate(AppScreen.MealScreen.route + "/${restaurant.id}/${it.id}/${restaurant.isOpen}")
                                        }

                                        1 -> { // combo

                                        }

                                        else -> { // drink
                                            viewModel.onEvent(
                                                RestaurantDetailsEvent.OpenDrinkBottomSheetChange(
                                                    true
                                                )
                                            )
//                                        navController.navigate(AppScreen.ComboMealScreen.route)
                                        }
                                    }
                                },
                            )
                        }

                    }
                }
            }

            is DataState.Failure -> {}
        }


        //endregion
    }
}

//region Categories

@Composable
private fun Categories(
    lazyScrollState: LazyListState,
    categories: List<RestaurantCategory>,
    viewModel: RestaurantDetailsViewModel,
    restaurantMeals: List<RestaurantMeal>
) {
    val coroutineScope = rememberCoroutineScope()
    val density = LocalDensity.current
    val tabWidths = remember {
        val tabWidthStateList = mutableStateListOf<Dp>()
        repeat(categories.size) {
            tabWidthStateList.add(0.dp)
        }
        tabWidthStateList
    }
    var selectedTabIndex by remember {
        mutableStateOf(0)
    }

    viewModel.observeScrollerLazyColumn.observeForever {
        val index = lazyScrollState.firstVisibleItemIndex
        val position =
            categories.indices.find { it1 -> categories[it1].id == restaurantMeals[index].categoryId }
        if (position != null) {
            selectedTabIndex = position
        }
    }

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
        },
    ) {
        categories.forEachIndexed { tabIndex, tab ->
            Tab(
                selected = selectedTabIndex == tabIndex,
                onClick = {
                    selectedTabIndex = tabIndex
                    coroutineScope.launch {
                        val index = restaurantMeals.indices.find {
                            restaurantMeals[it].categoryId == categories[tabIndex].id
                        }
                        if (index != null) {
                            lazyScrollState.animateScrollToItem(index = index)
                        }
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
                },
                modifier = Modifier
                    .padding(0.dp)
                    .wrapContentWidth()
            )
        }
    }

}

fun Modifier.customTabIndicatorOffset(
    currentTabPosition: TabPosition,
    tabWidth: Dp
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


//endregion

//region Product


//endregion