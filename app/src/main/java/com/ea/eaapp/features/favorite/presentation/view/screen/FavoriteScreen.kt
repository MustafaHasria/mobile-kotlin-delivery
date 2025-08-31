package com.ea.eaapp.features.favorite.presentation.view.screen

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import coil.annotation.ExperimentalCoilApi
import com.ea.eaapp.R
import com.ea.eaapp.core.app.AppPreferences
import com.ea.eaapp.core.component.appbar.CustomAppBarSecondFigure
import com.ea.eaapp.core.component.button.toggle.CustomToggleButton
import com.ea.eaapp.core.component.shimmer.AnimatedShimmer
import com.ea.eaapp.core.component.shimmer.ShimmerItemRestaurant
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize
import com.ea.eaapp.features.favorite.domain.model.FavoriteMarket
import com.ea.eaapp.features.favorite.domain.model.Restaurant
import com.ea.eaapp.features.favorite.presentation.component.*
import com.ea.eaapp.features.favorite.presentation.viewmodel.FavoriteEvent
import com.ea.eaapp.features.favorite.presentation.viewmodel.FavoriteViewModel
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.markets.presentation.market.viewmodel.MarketsEvent
import com.ea.eaapp.features.restaurant.presentation.restaurants.viewmodel.RestaurantsEvent
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.SwipeRefreshState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch



@OptIn(ExperimentalMaterialApi::class)
@Composable
fun FavoritesScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    viewModel: FavoriteViewModel = hiltViewModel(),
    paddingValues: PaddingValues,
    sheetState: ModalBottomSheetState,
    scope: CoroutineScope
) {
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(true))
    mainViewModel.onEvent(MainEvent.IndexBottomNavigationChange(1))
    BackHandler(true) {
        navController.navigate(AppScreen.HomeScreen.route)
    }
    Content(navController, viewModel, mainViewModel, paddingValues , sheetState , scope)
}

@OptIn(ExperimentalMaterialApi::class)
@Composable
private fun Content(
    navController: NavController,
    viewModel: FavoriteViewModel,
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
    sheetState: ModalBottomSheetState,
    scope: CoroutineScope
) {
    BackHandler(sheetState.isVisible) {
        scope.launch { sheetState.hide() }
    }

    Surface(
        color = MaterialTheme.colors.background,
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize(),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start
        ) {

            //region App Bar

            CustomAppBarSecondFigure(
                title = stringResource(id = R.string.strFavorites),
                leadingOnClick = {
                    navController.navigate(AppScreen.HomeScreen.route)
                },
                trailingOnClick = {
                    navController.navigate(AppScreen.NotificationsScreen.route)
                },
            )

            //endregion



            Spacer(modifier = Modifier.fillMaxWidth().padding(AppMargin.dim4))

            CustomToggleButtonRowFavorite(
                state = viewModel.toggleButton.value,
                onClickOne = {
                    viewModel.toggleButton.value = 0
                    viewModel.onEvent(FavoriteEvent.GetRestaurant)
                             },
                onClickTwo = { viewModel.toggleButton.value = 1
                    viewModel.onEvent(FavoriteEvent.GetMarket)
                },
                textOne = stringResource(id = R.string.strRestaurants),
                textTwo = stringResource(id = R.string.strMarkets),
        )

            Spacer(modifier = Modifier.padding(AppMargin.dim4))

            when (viewModel.toggleButton.value) {
                0 -> {

                    val favoriteRestaurants = viewModel.favoriteRestaurantsState.collectAsLazyPagingItems()
                    SwipeRefresh(
                        state = SwipeRefreshState(viewModel.formState.isRefresh),
                        onRefresh = { viewModel.onEvent(FavoriteEvent.RefreshData) },
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize()
                        ) {
                            CustomToggleButton(
                                state = viewModel.formState.mode,
                                onClickCard = { viewModel.onEvent(FavoriteEvent.ModeChanged(0)) },
                                onClickList = { viewModel.onEvent(FavoriteEvent.ModeChanged(1)) },
                                modifier = Modifier.padding(
                                    start = AppMargin.dim16,
                                    end = AppMargin.dim16,
                                    bottom = AppMargin.dim16,
                                    top = AppMargin.dim16
                                )
                            )
                            if (AppPreferences.getCurrentUser() != null) {
                                ListRestaurantContent(
                                    favoriteRestaurants,
                                    navController,
                                    viewModel,
                                    paddingValues
                                )
                            }
                            else{
                                EmptyData(
                                    modifier = Modifier.fillMaxSize(),
                                    painter = painterResource(id = R.drawable.ic_no_results),
                                    text = stringResource(id = R.string.strSignInBefore)
                                )
                            }
                        }
                    }
                }
                1 -> {

                    SwipeRefresh(
                        state = SwipeRefreshState(viewModel.formState.isRefresh),
                        onRefresh = { viewModel.onEvent(FavoriteEvent.GetMarket) },
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize()
                        ) {
                            CustomToggleButton(
                                state = viewModel.formState.mode,
                                onClickCard = { viewModel.onEvent(FavoriteEvent.ModeChanged(0)) },
                                onClickList = { viewModel.onEvent(FavoriteEvent.ModeChanged(1)) },
                                modifier = Modifier.padding(
                                    start = AppMargin.dim16,
                                    end = AppMargin.dim16,
                                    bottom = AppMargin.dim16,
                                    top = AppMargin.dim16
                                )
                            )
                            val favoriteMarkets = viewModel.favoriteMarketsState.collectAsLazyPagingItems()
                            if (AppPreferences.getCurrentUser() != null) {
                                ListMarketContent(
                                    favoriteMarkets,
                                    navController,
                                    viewModel,
                                    paddingValues
                                )
                            }
                            else{
                                EmptyData(
                                    modifier = Modifier.fillMaxSize(),
                                    painter = painterResource(id = R.drawable.ic_no_results),
                                    text = stringResource(id = R.string.strSignInBefore)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}


@ExperimentalCoilApi
@Composable
fun ListRestaurantContent(
    favoriteRestaurants: LazyPagingItems<Restaurant>,
    navController: NavController,
    viewModel: FavoriteViewModel,
    paddingValues: PaddingValues
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
    ) {
        when (favoriteRestaurants.loadState.refresh) { //FIRST LOAD
            is LoadState.Error -> {
                viewModel.onEvent(FavoriteEvent.StopRefresh)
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
                    Column {
                        repeat(5) {
                            AnimatedShimmer(
                                shimmerItem = {
                                    ShimmerItemRestaurant(brush = it)
                                }
                            )
                        }
                    }
                }
            }
            else -> {
                viewModel.onEvent(FavoriteEvent.StopRefresh)
                if (favoriteRestaurants.itemCount == 0) {
                    item {
                        EmptyData(
                            modifier = Modifier.fillParentMaxSize(),
                            painter = painterResource(id = R.drawable.ic_no_results),
                            text = stringResource(id = R.string.strNoFavoriteRestaurants)
                        )
                    }
                }
                items(
                    count = favoriteRestaurants.itemCount,
                    key = { favoriteRestaurants[it]!!.id }
                ) {x->
                    if (viewModel.formState.mode == 0) {
                        ItemFavoriteRestaurant(favoriteRestaurants[x]!!.copy(),
                            navController,
                            onClick = {
                                navController.navigate(AppScreen.RestaurantDetailsScreen.route + "/${it}")
                            },
                            favoriteOnClick = {
                                if (it){
                                    viewModel.onEvent(FavoriteEvent.DeleteFavoriteRestaurant(favoriteRestaurants[x]!!.id))
                                }else{
                                    viewModel.onEvent(FavoriteEvent.AddFavoriteRestaurant(favoriteRestaurants[x]!!.resturantId))
                                }
                            }
                            )
                    } else {
                        ItemFavoriteList(favoriteRestaurants[x]!!.copy(), navController)
                    }
                }
            }
        }

        when (favoriteRestaurants.loadState.append) { // Pagination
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

        if (favoriteRestaurants.itemCount != 0) {
            item {
                Spacer(modifier = Modifier.padding(paddingValues))
            }
        }
    }
}


@ExperimentalCoilApi
@Composable
fun ListMarketContent(
    favoriteMarkets: LazyPagingItems<FavoriteMarket>,
    navController: NavController,
    viewModel: FavoriteViewModel,
    paddingValues: PaddingValues
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
    ) {
        when (favoriteMarkets.loadState.refresh) { //FIRST LOAD
            is LoadState.Error -> {
                viewModel.onEvent(FavoriteEvent.StopRefresh)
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
                    Column {
                        repeat(5) {
                            AnimatedShimmer(
                                shimmerItem = {
                                    ShimmerItemRestaurant(brush = it)
                                }
                            )
                        }
                    }
                }
            }
            else -> {
                viewModel.onEvent(FavoriteEvent.StopRefresh)
                if (favoriteMarkets.itemCount == 0) {
                    item {
                        EmptyData(
                            modifier = Modifier.fillParentMaxSize(),
                            painter = painterResource(id = R.drawable.ic_no_results),
                            text = stringResource(id = R.string.strNoFavoriteMarkets)
                        )
                    }
                }
                items(
                    count = favoriteMarkets.itemCount,
                    key = { favoriteMarkets[it]!!.id }
                ) {
                    if (viewModel.formState.mode == 0) {
                        ItemFavoriteMarket(
                            favoriteMarkets[it]!!.copy(),
                            navController,
                            onClick = {
                                navController.navigate(AppScreen.MarketDetailsScreen.route + "/${it}")
                            },
                            addFavoriteOnClick = {
                                viewModel.onEvent(FavoriteEvent.AddFavoriteMarket(favoriteMarkets[it]!!.marketId))
                            },
                            deleteFavoriteOnClick = {
                                viewModel.onEvent(FavoriteEvent.DeleteFavoriteMarket(favoriteMarkets[it]!!.marketId))
                            }
                            )
                    } else {
                        ItemMarketFavoriteList(favoriteMarkets[it]!!.copy(), navController)
                    }
                }
            }
        }

        when (favoriteMarkets.loadState.append) { // Pagination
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

        if (favoriteMarkets.itemCount != 0) {
            item {
                Spacer(modifier = Modifier.padding(paddingValues))
            }
        }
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

