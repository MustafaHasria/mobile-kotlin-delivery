package com.ea.eaapp.features.markets.presentation.market.view.screen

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
import com.ea.eaapp.core.component.appbar.CustomAppBarFirstFigure
import com.ea.eaapp.core.component.button.toggle.CustomToggleButton
import com.ea.eaapp.core.component.item.market.ItemMarketCard
import com.ea.eaapp.core.component.item.market.ItemMarketList
import com.ea.eaapp.core.component.shimmer.AnimatedShimmer
import com.ea.eaapp.core.component.shimmer.ShimmerItemRestaurant
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.markets.domain.model.Market
import com.ea.eaapp.features.markets.presentation.market.viewmodel.MarketViewModel
import com.ea.eaapp.features.markets.presentation.market.viewmodel.MarketsEvent
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.SwipeRefreshIndicator
import com.google.accompanist.swiperefresh.SwipeRefreshState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch


@OptIn(ExperimentalMaterialApi::class)
@Composable
fun MarketsScreen(
    navController: NavController,
    viewModel: MarketViewModel = hiltViewModel(),
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
    sheetState: ModalBottomSheetState,
    scope: CoroutineScope
) {
    val markets = viewModel.marketsState.collectAsLazyPagingItems()
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(true))
    BackHandler(sheetState.isVisible) {
        scope.launch { sheetState.hide() }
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
                title = stringResource(id = R.string.strMarkets),
                firstOnClick = {
//                    mainViewModel.currentBottomSheet.value = AppBottomSheet.FilterBottomSheet.route
//                    scope.launch {
//                        sheetState.show()
//                    }
                },
                secondOnClick = {
                    navController.navigate(AppScreen.SearchScreen.route + "/${1}")
                },
                thirdOnClick = {
                    navController.navigate(AppScreen.NotificationsScreen.route)
                }
            )

            //endregion

            SwipeRefresh(
                state = SwipeRefreshState(viewModel.formState.isRefresh),
                onRefresh = { viewModel.onEvent(MarketsEvent.RefreshData) },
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
            ) {
                CustomToggleButton(
                    state = viewModel.formState.mode,
                    onClickCard = { viewModel.onEvent(MarketsEvent.ModeChanged(0)) },
                    onClickList = { viewModel.onEvent(MarketsEvent.ModeChanged(1)) },
                    modifier = Modifier.padding(
                        start = AppMargin.dim16,
                        end = AppMargin.dim16,
                        bottom = AppMargin.dim16,
                        top = AppMargin.dim16
                    )
                )

                ListContent(markets , navController, viewModel, paddingValues)


            }
            }
        }
    }
}


@ExperimentalCoilApi
@Composable
fun ListContent(
    markets: LazyPagingItems<Market>,
    navController: NavController,
    viewModel: MarketViewModel,
    paddingValues: PaddingValues
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
    ) {
        when (markets.loadState.refresh) { //FIRST LOAD
            is LoadState.Error -> {
                viewModel.onEvent(MarketsEvent.StopRefresh)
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
                viewModel.onEvent(MarketsEvent.StopRefresh)
                if (markets.itemCount == 0) {
                    item {
                        EmptyData(
                            modifier = Modifier.fillParentMaxSize(),
                            painter = painterResource(id = R.drawable.ic_no_results),
                            text = stringResource(id = R.string.strNoNearMarket)
                        )
                    }
                }
                items(
                    count = markets.itemCount,
                    key = { markets[it]!!.id }
                ) {
                    if (viewModel.formState.mode == 0) {
                        ItemMarketCard(
                            markets[it]!!,
                            onClick = {
                                navController.navigate(AppScreen.MarketDetailsScreen.route + "/${it}")
                            },
                            favoriteOnClick = {
                                viewModel.onEvent(MarketsEvent.AddFavoriteMarket(markets[it]!!.id))
                            }
                        )
                    } else {
                        ItemMarketList(
                            markets[it]!!,
                            onClick = {
                                navController.navigate(AppScreen.MarketDetailsScreen.route + "/${it}")
                            },
                            favoriteOnClick = {
                                viewModel.onEvent(MarketsEvent.AddFavoriteMarket(it))
                            }
                        )
                    }
                }
            }
        }

        when (markets.loadState.append) { // Pagination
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

        if (markets.itemCount != 0) {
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


