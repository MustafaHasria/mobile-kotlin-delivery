package com.ea.eaapp.features.restaurant.presentation.restaurants.view

import android.annotation.SuppressLint
import android.util.Log
import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.*
import androidx.compose.runtime.*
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
import androidx.paging.map
import coil.annotation.ExperimentalCoilApi
import com.ea.eaapp.R
import com.ea.eaapp.core.component.appbar.CustomAppBarFirstFigure
import com.ea.eaapp.core.component.button.toggle.CustomToggleButton
import com.ea.eaapp.core.component.item.restaurant.ItemRestaurantCard
import com.ea.eaapp.core.component.item.restaurant.ItemRestaurantList
import com.ea.eaapp.core.component.shimmer.AnimatedShimmer
import com.ea.eaapp.core.component.shimmer.ShimmerItemRestaurant
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.*
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.restaurant.domain.model.Restaurant
import com.ea.eaapp.features.restaurant.presentation.restaurants.viewmodel.RestaurantsEvent
import com.ea.eaapp.features.restaurant.presentation.restaurants.viewmodel.RestaurantsViewModel
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.SwipeRefreshIndicator
import com.google.accompanist.swiperefresh.SwipeRefreshState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun RestaurantsScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    viewModel: RestaurantsViewModel = hiltViewModel(),
    paddingValues: PaddingValues,
    sheetState: ModalBottomSheetState,
    scope: CoroutineScope
) {
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(true))
    BackHandler(sheetState.isVisible) {
        scope.launch { sheetState.hide() }
    }
    val restaurants = viewModel.restaurantsState.collectAsLazyPagingItems()
    if (viewModel.formState.isOpenBottomSheet) {
//        WorkingDaysBottomSheet(
//            navController = navController,
//            setShowBottomSheet = {
//                viewModel.onEvent(RestaurantsEvent.OpenBottomSheetChange(it))
//            },
//            returnValue = {}
//        )
    }

    Surface(
        color = MaterialTheme.colors.background,
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            //region Appbar

            CustomAppBarFirstFigure(
                title = stringResource(id = R.string.strRestaurants),
                firstOnClick = {
                    viewModel.onEvent(RestaurantsEvent.OpenBottomSheetChange(true))
                },
                secondOnClick = {
                    navController.navigate(AppScreen.SearchScreen.route + "/${0}")
                },
                thirdOnClick = {
                    navController.navigate(AppScreen.NotificationsScreen.route)
                }
            )

            //endregion

            SwipeRefresh(
                state = SwipeRefreshState(viewModel.formState.isRefresh),
                onRefresh = { viewModel.onEvent(RestaurantsEvent.RefreshData) },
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
                    modifier = Modifier.fillMaxSize()
                ) {
                    CustomToggleButton(
                        state = viewModel.formState.mode,
                        onClickCard = { viewModel.onEvent(RestaurantsEvent.ModeChanged(0)) },
                        onClickList = { viewModel.onEvent(RestaurantsEvent.ModeChanged(1)) },
                        modifier = Modifier.padding(
                            start = AppMargin.dim16,
                            end = AppMargin.dim16,
                            bottom = AppMargin.dim16,
                            top = AppMargin.dim16
                        )
                    )
                    ListContent(restaurants, navController, viewModel, paddingValues)
                }
            }
        }
    }
}

@SuppressLint("StateFlowValueCalledInComposition")
@ExperimentalCoilApi
@Composable
fun ListContent(
    restaurants: LazyPagingItems<Restaurant>,
    navController: NavController,
    viewModel: RestaurantsViewModel,
    paddingValues: PaddingValues
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
    ) {
        when (restaurants.loadState.refresh) { //FIRST LOAD
            is LoadState.Error -> {
                viewModel.onEvent(RestaurantsEvent.StopRefresh)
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
                viewModel.onEvent(RestaurantsEvent.StopRefresh)
                if (restaurants.itemCount == 0) {
                    item {
                        EmptyData(
                            modifier = Modifier.fillParentMaxSize(),
                            painter = painterResource(id = R.drawable.ic_no_results),
                            text = stringResource(id = R.string.strNoNearRestaurant)
                        )
                    }
                }

                items(
                    count = restaurants.itemCount,
                    key = { restaurants[it]!!.id }
                ) { x ->
                    if (viewModel.formState.mode == 0) {
                        ItemRestaurantCard(
                           restaurant =  restaurants[x]!!,
                            onClick = {
                                navController.navigate(AppScreen.RestaurantDetailsScreen.route + "/${it}")
                            },
                            favoriteOnClick = {
                             if (it){
                                 viewModel.onEvent(RestaurantsEvent.DeleteFavoriteRestaurant(restaurants[x]!!.id))
                             }else{
                                 viewModel.onEvent(RestaurantsEvent.AddFavoriteRestaurant(restaurants[x]!!.id))
                             }
                            },
                        )
                    } else {
                        ItemRestaurantList(
                            restaurants[x]!!,
                            onClick = {
                                navController.navigate(AppScreen.RestaurantDetailsScreen.route + "/${it}")
                            },
                            favoriteOnClick = {
                                if (it){
                                    viewModel.onEvent(RestaurantsEvent.DeleteFavoriteRestaurant(restaurants[x]!!.id))
                                }else{
                                    viewModel.onEvent(RestaurantsEvent.AddFavoriteRestaurant(restaurants[x]!!.id))
                                }
                            }
                        )
                    }
                }
            }
        }

        when (restaurants.loadState.append) { // Pagination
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

        if (restaurants.itemCount != 0) {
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

