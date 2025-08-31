package com.ea.eaapp.features.home.presentation.home.view

import android.app.Activity
import android.content.Context
import android.content.IntentSender
import androidx.activity.compose.BackHandler
import androidx.activity.result.IntentSenderRequest
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.ea.eaapp.R
import com.ea.eaapp.core.app.AppPreferences
import com.ea.eaapp.core.app.Constants
import com.ea.eaapp.core.component.ComposableLifecycle
import com.ea.eaapp.core.component.appbar.CustomHomeAppBar
import com.ea.eaapp.core.component.item.restaurant.ItemRestaurantCard
import com.ea.eaapp.core.component.shimmer.AnimatedShimmer
import com.ea.eaapp.core.component.shimmer.ShimmerHomePage
import com.ea.eaapp.core.component.shimmer.ShimmerItemRestaurant
import com.ea.eaapp.core.component.shimmer.ShimmerItemVideo
import com.ea.eaapp.core.functions.routate
import com.ea.eaapp.features.common.PermissionHandler
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.*
import com.ea.eaapp.features.common.LocationUtil
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.home.domain.model.Ads
import com.ea.eaapp.features.home.domain.model.LiveVideo
import com.ea.eaapp.features.home.presentation.choose_your_location.view.ChooseYourLocationBottomSheet
import com.ea.eaapp.features.home.presentation.component.*
import com.ea.eaapp.features.home.presentation.component.item.*
import com.ea.eaapp.features.home.presentation.home.viewmodel.HomeEvent
import com.ea.eaapp.features.home.presentation.home.viewmodel.HomeViewModel
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import com.google.accompanist.pager.*
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.SwipeRefreshIndicator
import com.google.accompanist.swiperefresh.SwipeRefreshState
import com.google.android.gms.common.api.ResolvableApiException
import com.google.android.gms.location.*
import com.google.android.gms.tasks.Task
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@ExperimentalMaterialApi
@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: HomeViewModel = hiltViewModel(),
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues
) {
    val context = LocalContext.current
    val scrollState = rememberScrollState()
    val coroutineScope = rememberCoroutineScope()
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(true))
    mainViewModel.onEvent(MainEvent.IndexBottomNavigationChange(0))

    BackHandler(true) {
        (context as Activity).finish()
    }

    ComposableLifecycle { source, event ->
        when (event) {
            Lifecycle.Event.ON_CREATE -> {
                val isLocationGranted =
                    PermissionHandler.updateOrRequestPermissionLocation(context).isEmpty()
                val isGpsOpen = LocationUtil.isGpsOpen(context)
                if (isLocationGranted && isGpsOpen) {
                    viewModel.onEvent(HomeEvent.GetAds1)
                    viewModel.onEvent(HomeEvent.GetAds2)
                    viewModel.onEvent(HomeEvent.GetNearRestaurants)
                    viewModel.onEvent(HomeEvent.GetTopRateRestaurants)
                    viewModel.onEvent(HomeEvent.GetLiveVideos)
                }
                viewModel.onEvent(HomeEvent.PermissionChanged(isLocationGranted && isGpsOpen))
                viewModel.onEvent(HomeEvent.OpenBottomSheetChange(!(isLocationGranted && isGpsOpen)))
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
            else -> {}
        }
    }

    if (viewModel.formState.isOpenBottomSheet) {
        ChooseYourLocationBottomSheet(
            navController = navController,
            setShowBottomSheet = {
                viewModel.onEvent(HomeEvent.OpenBottomSheetChange(it))
            },
            returnValue = {
                coroutineScope.launch {
                    scrollState.scrollTo(0)
                }
                val isLocationGranted =
                    PermissionHandler.updateOrRequestPermissionLocation(context).isEmpty()
                val isGpsOpen = LocationUtil.isGpsOpen(context)
                viewModel.onEvent(HomeEvent.PermissionChanged(isLocationGranted && isGpsOpen))
                viewModel.onEvent(HomeEvent.GetAds1)
                viewModel.onEvent(HomeEvent.GetAds2)
                viewModel.onEvent(HomeEvent.GetNearRestaurants)
                viewModel.onEvent(HomeEvent.GetTopRateRestaurants)
                viewModel.onEvent(HomeEvent.GetLiveVideos)
                LocationUtil.getMyLocation(
                    context = context,
                    onMyLocation = {
//                        viewModel.onEvent(HomeEvent.GetAds1)
//                        viewModel.onEvent(HomeEvent.GetAds2)
//                        viewModel.onEvent(HomeEvent.GetNearRestaurants)
//                        viewModel.onEvent(HomeEvent.GetTopRateRestaurants)
//                        viewModel.onEvent(HomeEvent.GetLiveVideos)
                    }
                )
            }
        )
    }

    if (viewModel.formState.isGranted) {
        Content(
            viewModel,
            paddingValues,
            navController,
            context,
            scrollState
        )
    } else {
        AnimatedShimmer {
            ShimmerHomePage(brush = it)
        }
    }
}

@Composable
private fun Content(
    viewModel: HomeViewModel,
    paddingValues: PaddingValues,
    navController: NavController,
    context: Context,
    scrollState: ScrollState
) {
    val isRefresh = remember {
        mutableStateOf(false)
    }
    val coroutineScope = rememberCoroutineScope()
    val adsState1 = viewModel.adsState1.value
    val adsState2 = viewModel.adsState2.value
    val nearRestaurantsState = viewModel.nearRestaurantsState.value
    val topRateRestaurantsState = viewModel.topRateRestaurantsState.value
    val liveVideoState = viewModel.liveVideosState.value
    Surface(
        color = MaterialTheme.colors.background,
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize(),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            CustomHomeAppBar(
                notificationOnClick = {
                    navController.navigate(AppScreen.NotificationsScreen.route)
                },
                changeOnClick = {
                    viewModel.onEvent(HomeEvent.OpenBottomSheetChange(true))
                },
                profileOnClick = {
                    navController.navigate(AppScreen.ProfileScreen.route)
                },
                userName = AppPreferences.getCurrentUser()?.firstName,
                userImage = Constants.IMAGE_PATH_USER + AppPreferences.getCurrentUser()?.profilePictureUrl,
                message = viewModel.formState.stateTime!!.asString(context),
                searchText = viewModel.formState.searchValue,
                onValueChange = {
                    viewModel.onEvent(HomeEvent.SearchValueChange(it))
                },
                onSearch = {}
            )
            SwipeRefresh(
                state = SwipeRefreshState(isRefresh.value),
                onRefresh = {
                    coroutineScope.launch {
                        isRefresh.value = true
                        delay(1500)
                        isRefresh.value = false
                    }
                    viewModel.onEvent(HomeEvent.GetAds1)
                    viewModel.onEvent(HomeEvent.GetAds2)
                    viewModel.onEvent(HomeEvent.GetNearRestaurants)
                    viewModel.onEvent(HomeEvent.GetTopRateRestaurants)
                    viewModel.onEvent(HomeEvent.GetLiveVideos)
                },
                indicator = { state, trigger ->
                    SwipeRefreshIndicator(
                        state = state,
                        refreshTriggerDistance = trigger,
                        scale = true,
                        backgroundColor = MaterialTheme.colors.surface,
                        contentColor = MaterialTheme.colors.primary,
                    )
                }
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(scrollState)
                ) {
                    //region Order On Progress

//                    OrderOnProgress()

                    //endregion

                    //region Ads

                    when (adsState1) {
                        is DataState.Loading -> {
                            Spacer(modifier = Modifier.padding(AppMargin.dim8))
                            AnimatedShimmer {
                                ShimmerItemRestaurant(brush = it)
                            }
                        }
                        is DataState.Success -> {
                            Spacer(modifier = Modifier.padding(AppMargin.dim8))
                            AdvertisementCard(adsState1.data)
                        }
                        else -> {}
                    }

                    //endregion

                    //region Services

                    Spacer(modifier = Modifier.padding(AppMargin.dim8))
                    Services(navController)

                    //endregion

                    when (liveVideoState) {
                        is DataState.Loading -> {
                            Spacer(modifier = Modifier.padding(AppMargin.dim8))
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(AppMargin.dim8)
                            ) {
                                repeat(5) {
                                    AnimatedShimmer {
                                        ShimmerItemVideo(brush = it)
                                    }
                                }
                            }
                        }
                        is DataState.Success -> {
                            Spacer(modifier = Modifier.padding(AppMargin.dim8))
                            CustomRowTitleRestaurant(
                                stringResource(id = R.string.strLiveVideos)
                            ) {}
                            Row(
                                modifier = Modifier
                                    .padding(horizontal = AppMargin.dim8)
                                    .horizontalScroll(rememberScrollState())
                            ) {
                                liveVideoState.data.forEach {
                                    ItemVideo(video = it)
                                }
                            }
                        }
                        else -> {}
                    }

                    //region Ads

                    when (adsState2) {
                        is DataState.Loading -> {
                            Spacer(modifier = Modifier.padding(AppMargin.dim8))
                            AnimatedShimmer {
                                ShimmerItemRestaurant(brush = it)
                            }
                        }
                        is DataState.Success -> {
                            Spacer(modifier = Modifier.padding(AppMargin.dim8))
                            AdvertisementCard(adsState2.data)
                        }
                        else -> {}
                    }

                    //endregion

                    when (nearRestaurantsState) {
                        is DataState.Loading -> {
                            AnimatedShimmer { brush ->
                                repeat(3) {
                                    ShimmerItemRestaurant(brush = brush)
                                }
                            }
                        }
                        is DataState.Success -> {
                            Spacer(modifier = Modifier.padding(AppMargin.dim8))
                            CustomRowTitleRestaurant(
                                stringResource(id = R.string.strRestaurantsNearYou)
                            ) {
                                navController.navigate(AppScreen.RestaurantsScreen.route)
                            }
                            nearRestaurantsState.data.forEach {
                                ItemRestaurantCard(
                                    restaurant = it,
                                    onClick = {
                                        navController.navigate(AppScreen.RestaurantDetailsScreen.route + "/${it}")
                                    },
                                    favoriteOnClick = {}
                                )
                            }
                        }
                        else -> {}
                    }

                    when (topRateRestaurantsState) {
                        is DataState.Loading -> {
                            AnimatedShimmer { brush ->
                                repeat(3) {
                                    ShimmerItemRestaurant(brush = brush)
                                }
                            }
                        }
                        is DataState.Success -> {
                            CustomRowTitleRestaurant(
                                stringResource(id = R.string.strTopRateRestaurant)
                            ) {
                                navController.navigate(AppScreen.RestaurantsScreen.route)
                            }
                            topRateRestaurantsState.data.forEach {
                                ItemRestaurantCard(
                                    restaurant = it,
                                    onClick = {
                                        navController.navigate(AppScreen.RestaurantDetailsScreen.route + "/${it}")
                                    },
                                    favoriteOnClick = {}
                                )
                            }
                        }
                        else -> {}
                    }

                    //region Recent Order

//                CustomRowTitleRestaurant(
//                    stringResource(id = R.string.strRecentOrder)
//                ) {
//                    navController.navigate(AppScreen.OrderHistoryScreen.route)
//                }
//                Orders()

                    //endregion

                    // Combo Offer
//                CustomRowTitleRestaurant(
//                    stringResource(id = R.string.strComboOffers)
//                ) { navController.navigate(AppScreen.RestaurantsScreen.route) }
//                if (viewModel.displayWay.value == 0) {
//                    restaurants.forEach {
//                        ItemComboOfferCard(it)
//                    }
//                } else {
//                    restaurants.forEach {
//                        ItemComboOfferList(it)
//                    }
//                }
                    Spacer(modifier = Modifier.padding(paddingValues))
                }
            }
        }
    }
}

@Composable
private fun OrderOnProgress() {
    Card(
        modifier = Modifier.padding(AppMargin.dim16),
        elevation = AppElevation.elevation8,
        backgroundColor = MaterialTheme.colors.surface,
        shape = RoundedCornerShape(AppCornerShape.corner16)
    ) {
        Row(
            Modifier
                .padding(AppMargin.dim12)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.Start
        ) {
            Image(
                modifier = Modifier
                    .size(AppSize.size75),
                contentScale = ContentScale.FillBounds,
                painter = painterResource(id = R.drawable.img_pizza),
                contentDescription = "image"
            )
            Spacer(modifier = Modifier.padding(AppMargin.dim6))
            Column(
                verticalArrangement = Arrangement.Top,
                horizontalAlignment = Alignment.Start
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Pizza Hut", //todo this text will be change.
                        style = MaterialTheme.typography.h1,
                        color = MaterialTheme.colors.onBackground,
                        modifier = Modifier.weight(1.0f),
                        overflow = TextOverflow.Ellipsis,
                        textAlign = TextAlign.Start,
                        maxLines = 1
                    )
                    Image(
                        painter = painterResource(id = R.drawable.ic_qr_code),
                        contentDescription = ""
                    )
                }
                Spacer(modifier = Modifier.padding(AppMargin.dim2))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Start
                ) {
                    Text(
                        text = "3", //todo this text will be change.
                        style = MaterialTheme.typography.h2,
                        color = MaterialTheme.colors.onBackground
                    )
                    Spacer(modifier = Modifier.padding(2.dp))
                    Text(
                        text = stringResource(id = R.string.strItems),
                        style = MaterialTheme.typography.h2,
                        color = MaterialTheme.colors.onBackground
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim4))
                    CustomCircularPoint(
                        backgroundColor = MaterialTheme.colors.primary,
                        size = AppSize.size8
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim2))
                    Text(
                        text = "$15.00",
                        style = MaterialTheme.typography.h2,
                        color = MaterialTheme.colors.onBackground
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim4))
                    CustomCircularPoint(
                        backgroundColor = MaterialTheme.colors.primary,
                        size = AppSize.size8
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim2))
                    Text(
                        text = "20 jun 2023",
                        style = MaterialTheme.typography.h2,
                        color = MaterialTheme.colors.onBackground
                    )
                }
                Spacer(modifier = Modifier.padding(AppMargin.dim2))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Start
                ) {
                    CustomCircularPoint(
                        backgroundColor = Color(0xFF4E6FE4),
                        size = AppSize.size8
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim2))
                    Text(
                        text = "Order in progress",
                        style = MaterialTheme.typography.h2,
                        color = colorBlue,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalPagerApi::class)
@Composable
private fun AdvertisementCard(ads: List<Ads>) {
    val pagerState = rememberPagerState()
    val configuration = LocalConfiguration.current
//    LaunchedEffect(pagerState.currentPage) {
//        delay(3000) // wait for 3 seconds.
//        var newPosition = pagerState.currentPage + 1
//        if (newPosition > pages.lastIndex) newPosition = 0
//        // scrolling to the new position.
//        pagerState.animateScrollToPage(newPosition)
//
//    }
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(getWidth(configuration).dp / 2)
            .padding(horizontal = AppMargin.dim16),
        elevation = AppElevation.elevation8,
        shape = RoundedCornerShape(AppCornerShape.corner16),
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            HorizontalPager(
                count = ads.size,
                state = pagerState,
                modifier = Modifier
                    .background(Color.LightGray)
            ) { index ->
                AsyncImage(
                    model = ads[index].image,
                    contentScale = ContentScale.FillBounds,
                    contentDescription = ""
                )
            }

            Box(
                modifier = Modifier.align(Alignment.BottomCenter)
            ) {
                CustomIndicator(ads.size - 1, pagerState.currentPage)
            }
//            HorizontalPagerIndicator(
//                pagerState = pagerState,
//                activeColor = Color.White,
//                modifier = Modifier
//                    .padding(16.dp)
//                    .align(Alignment.BottomCenter)
//            )
        }
    }
}

@Composable
private fun Services(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .padding(horizontal = AppMargin.dim12),
    ) {
        Row {
            ItemCardService(
                modifier = Modifier
                    .padding(horizontal = AppMargin.dim4)
                    .weight(0.5f)
                    .clip(RoundedCornerShape(AppCornerShape.corner8))
                    .height(AppSize.size125)
                    .clickable {
                        navController.navigate(AppScreen.RestaurantsScreen.route)
                    },
                image = Constants.SERVICE_RESTAURANT,
                name = stringResource(id = R.string.strRestaurants)
            )
            ItemCardService(
                modifier = Modifier
                    .padding(horizontal = AppMargin.dim4)
                    .clip(RoundedCornerShape(AppCornerShape.corner8))
                    .weight(0.5f)
                    .clickable {
                        navController.navigate(AppScreen.MarketsScreen.route)
                    }
                    .height(AppSize.size125),
                image = Constants.SERVICE_MARKET,
                name = stringResource(id = R.string.strMarkets)
            )
        }
        Spacer(modifier = Modifier.padding(AppMargin.dim6))
        ItemCardService(
            modifier = Modifier
                .padding(horizontal = AppMargin.dim4)
                .clip(RoundedCornerShape(AppCornerShape.corner8))
                .height(AppSize.size125)
                .clickable {
//                    navController.navigate(AppScreen.AddSpecialOrderScreen.route)
                },
            image = Constants.SERVICE_WHAT_YOU_NEED,
            name = stringResource(id = R.string.strAskWhatYouNeed)
        )
    }
}

@Composable
private fun Orders() {
    LazyRow(modifier = Modifier.padding(horizontal = AppMargin.dim8)) {
//        items(restaurants.size) { index ->
//            ItemOrder()
//        }
    }
}

@Composable
private fun ItemVideo(video: LiveVideo) {
    val configuration = LocalConfiguration.current
    Card(
        modifier = Modifier
            .padding(horizontal = AppMargin.dim8)
            .width((getWidth(configuration) * 0.33f).dp)
            .height(getWidth(configuration).dp / 2),
        backgroundColor = MaterialTheme.colors.surface,
        shape = RoundedCornerShape(AppCornerShape.corner16)
    ) {
        AsyncImage(
            model = video.image,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            colorBlack.copy(alpha = 0.1f),
                            colorBlack.copy(alpha = 0.2f),
                            colorBlack.copy(alpha = 0.3f),
                            colorBlack.copy(alpha = 0.4f),
                            colorBlack.copy(alpha = 0.5f),
                            colorBlack.copy(alpha = 0.6f),
                        )
                    )
                )
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(AppMargin.dim8)
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_play_video),
                contentDescription = null,
                tint = colorWhite,
                modifier = Modifier
                    .size(AppSize.size25)
                    .align(Alignment.Center)
            )

            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = video.name,
                        style = MaterialTheme.typography.h2,
                        fontWeight = FontWeight.W400,
                        color = colorWhite,
                        overflow = TextOverflow.Ellipsis,
                        maxLines = 1,
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim2))
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(AppCornerShape.corner8))
                            .background(
                                shape = RoundedCornerShape(AppCornerShape.corner8),
                                color = if (video.gender == 0) Color(0XFF00BFFF) else Color(
                                    0XFFFF69B4
                                )
                            )
                            .width(AppSize.size25)
                            .height(AppSize.size15)
                    ) {
                        Icon(
                            painter = if (video.gender == 0) painterResource(id = R.drawable.ic_male)
                            else painterResource(id = R.drawable.ic_female),
                            contentDescription = null,
                            modifier = Modifier
                                .size(AppSize.size10)
                                .align(Alignment.Center),
                            tint = colorWhite
                        )
                    }

                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(modifier = Modifier.weight(1.0f)) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_outline_location),
                            contentDescription = null,
                            modifier = Modifier.size(AppSize.size15),
                            tint = colorWhite
                        )
                        Spacer(modifier = Modifier.padding(AppMargin.dim2))
                        Text(
                            text = video.location,
                            modifier = Modifier.weight(1.0f),
                            style = MaterialTheme.typography.h2,
                            color = colorWhite,
                            fontWeight = FontWeight.W400,
                            overflow = TextOverflow.Ellipsis,
                            maxLines = 1
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(color = Color(0XFFADFF2F), shape = CircleShape)
                                .size(AppSize.size8)
                        )
                        Spacer(modifier = Modifier.padding(AppMargin.dim2))
                        Text(
                            text = "Live",
                            style = MaterialTheme.typography.h2,
                            fontWeight = FontWeight.W400,
                            color = colorWhite,
                            overflow = TextOverflow.Ellipsis,
                            maxLines = 1
                        )
                    }

                }
            }

            Box(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .clip(RoundedCornerShape(AppCornerShape.corner4))
                    .background(
                        color = Color(0x54000000),
                        shape = RoundedCornerShape(AppCornerShape.corner4)
                    )
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_visible),
                        contentDescription = null,
                        tint = colorSilver,
                        modifier = Modifier.size(AppSize.size15)
                    )
                    Text(
                        text = video.watches,
                        modifier = Modifier.padding(horizontal = AppMargin.dim2),
                        style = MaterialTheme.typography.h2,
                        fontWeight = FontWeight.W400,
                        color = colorWhite
                    )
                }

            }
        }


    }
}

@Composable
private fun CustomRowTitleRestaurant(
    title: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier.padding(
            bottom = AppMargin.dim16,
            start = AppMargin.dim16,
            end = AppMargin.dim16
        ),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.subtitle2,
            color = MaterialTheme.colors.onBackground,
            modifier = Modifier
                .weight(1f)
        )
        Spacer(modifier = Modifier.padding(AppMargin.dim4))
        Row(
            modifier = Modifier
                .clip(shape = RoundedCornerShape(AppCornerShape.corner8))
                .clickable {
                    onClick()
                },
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(id = R.string.strViewMore),
                style = MaterialTheme.typography.body1,
                color = colorGolden
            )
            Spacer(modifier = Modifier.padding(AppMargin.dim2))
            Icon(
                painter = painterResource(id = R.drawable.ic_left_arrow),
                contentDescription = "icon view more",
                tint = MaterialTheme.colors.primary,
                modifier = Modifier
                    .routate(isBackButton = true)
                    .size(AppSize.size15)
            )
        }
    }
}

fun checkLocationSetting(
    context: Context,
    onDisabled: (IntentSenderRequest) -> Unit,
    onEnabled: () -> Unit
) {
    val locationRequest = LocationRequest.Builder(Priority.PRIORITY_HIGH_ACCURACY, 1000)
        .setWaitForAccurateLocation(false)
        .setMinUpdateIntervalMillis(500)
        .setMaxUpdateDelayMillis(1000)
        .build()

    val client: SettingsClient = LocationServices.getSettingsClient(context)
    val builder: LocationSettingsRequest.Builder = LocationSettingsRequest
        .Builder()
        .addLocationRequest(locationRequest)

    val gpsSettingTask: Task<LocationSettingsResponse> =
        client.checkLocationSettings(builder.build())

    gpsSettingTask.addOnSuccessListener { onEnabled() }
    gpsSettingTask.addOnFailureListener { exception ->
        if (exception is ResolvableApiException) {
            try {
                val intentSenderRequest = IntentSenderRequest
                    .Builder(exception.resolution)
                    .build()
                onDisabled(intentSenderRequest)
            } catch (sendEx: IntentSender.SendIntentException) {
                // ignore here
            }
        }
    }
}

