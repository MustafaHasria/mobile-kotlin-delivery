package com.ea.eaapp.features.search.presentation.search.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.app.AppPreferences
import com.ea.eaapp.core.app.Constants
import com.ea.eaapp.core.component.appbar.CustomSearchAppBar
import com.ea.eaapp.core.component.image.CustomCircleImage
import com.ea.eaapp.core.theme.AppCornerShape
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize
import com.ea.eaapp.features.common.state_render.ContentScreen
import com.ea.eaapp.features.common.state_render.CustomEmptyState
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.search.domain.model.Search
import com.ea.eaapp.features.search.presentation.search.viewmodel.SearchEvent
import com.ea.eaapp.features.search.presentation.search.viewmodel.SearchViewModel

@Composable
fun SearchScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    viewModel: SearchViewModel = hiltViewModel(),
    paddingValues: PaddingValues,
    source: Int
) {
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))
    viewModel.onEvent(SearchEvent.SearchTypeChange(source))
    Content(navController, viewModel, paddingValues, source)
}

@Composable
private fun Content(
    navController: NavController,
    viewModel: SearchViewModel,
    paddingValues: PaddingValues,
    source: Int
) {
    Surface(
        color = MaterialTheme.colors.background,
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize(),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            CustomSearchAppBar(
                backOnClick = {
                    navController.popBackStack()
                },
                onValueChange = {
                    viewModel.onEvent(SearchEvent.SearchValueChange(it))
                },
                text = viewModel.formState.searchValue,
                onSearch = {
                    viewModel.onEvent(SearchEvent.Search)
                },
                clear = {
                    if (viewModel.formState.searchValue.isNotEmpty()) {
                        IconButton(
                            onClick = {
                                viewModel.onEvent(SearchEvent.SearchValueChange(""))
                            }
                        ) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_clear_text),
                                contentDescription = null,
                                tint = MaterialTheme.colors.onBackground,
                                modifier = Modifier.size(AppSize.size20)
                            )
                        }
                    }
                }
            )
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                viewModel.searchResultState.value.ContentScreen {
                    val result = if (it == null) listOf() else it as List<Search>
                    if (result.isEmpty()) {
                        CustomEmptyState(text = stringResource(id = R.string.strEmptyData))
                    } else {
                        ListSearchResultContent(
                            navController = navController,
                            result,
                            viewModel
                        )
                    }

                }
//                if (viewModel.formState.searchValue.isEmpty()) {
//                    Spacer(modifier = Modifier.padding(AppMargin.dim8))
//                    RowTitle()
//                    ListRecentSearchContent(navController, viewModel)
//                } else {
//
//                }
            }
        }
    }
}

@Composable
private fun ListSearchResultContent(
    navController: NavController,
    result: List<Search>,
    viewModel: SearchViewModel
) {
    var items by remember {
        mutableStateOf(result)
    }

    LazyColumn {
        item {
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
        }
        items(items.size) {
            ItemSearch(
                navController,
                items[it],
                onClick = {
                    if (viewModel.formState.searchType == 0) {
                        AppPreferences.storeRecentSearchRestaurant(items[it].name)
                    } else {
                        AppPreferences.storeRecentSearchMarket(items[it].name)
                    }
//                    navController.navigate()
                },
            )
        }
        item {
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
        }
    }
}

@Composable
private fun ListRecentSearchContent(
    navController: NavController,
    viewModel: SearchViewModel
) {
    val recent = AppPreferences.getRecentSearchRestaurants()
    var items by remember {
        mutableStateOf(recent)
    }

    LazyColumn {
        item {
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
        }
        items(items.size) {
            ItemRecentSearch(
                items[it],
                onClick = {
                    viewModel.onEvent(SearchEvent.SearchValueChange(items[it]))
                }
            )
        }
        item {
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
        }
    }
}

@Composable
private fun ItemRecentSearch(
    item: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onClick()
            },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Spacer(modifier = Modifier.padding(AppMargin.dim8))
        Icon(
            painter = painterResource(id = R.drawable.ic_search),
            contentDescription = "Search",
            modifier = Modifier.size(AppSize.size15)
        )
        Spacer(modifier = Modifier.padding(AppMargin.dim4))
        Text(
            text = item,
            style = MaterialTheme.typography.h1,
            color = MaterialTheme.colors.onBackground.copy(alpha = 0.75f),
            modifier = Modifier
                .weight(1.0f)
                .padding(vertical = AppMargin.dim8),
            overflow = TextOverflow.Ellipsis,
            maxLines = 1
        )
    }
}

@Composable
private fun ItemSearch(
    navController: NavController,
    item: Search,
    onClick: () -> Unit
) {
    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable {
                    onClick()
                },
            verticalAlignment = Alignment.CenterVertically
        ) {
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
            CustomCircleImage(
                url = Constants.IMAGE_PATH_RESTAURANT + item.imageUrl + ".jpg",
                onClick = { },
                placeHolder = R.drawable.img_restaurant_place_holder
            )
            Spacer(modifier = Modifier.padding(AppMargin.dim4))
            Text(
                text = item.name.ifEmpty { item.secondName },
                style = MaterialTheme.typography.h1,
                color = MaterialTheme.colors.onBackground.copy(alpha = 0.75f),
                modifier = Modifier
                    .weight(1.0f)
                    .padding(vertical = AppMargin.dim8),
                overflow = TextOverflow.Ellipsis,
                maxLines = 1
            )
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
        }
        Spacer(modifier = Modifier.padding(AppMargin.dim4))
    }
}

@Composable
private fun RowTitle() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                start = AppMargin.dim16,
                end = AppMargin.dim16,
                bottom = AppMargin.dim16,
            ),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = stringResource(id = R.string.strRecentSearches),
            style = MaterialTheme.typography.subtitle1,
            color = MaterialTheme.colors.onBackground.copy(alpha = 0.75f),
            modifier = Modifier.weight(1.0f),
            overflow = TextOverflow.Ellipsis,
            maxLines = 1
        )
        Spacer(modifier = Modifier.weight(1.0f))
        Text(
            text = stringResource(id = R.string.strClearAll),
            style = MaterialTheme.typography.body1,
            color = MaterialTheme.colors.primary,
            modifier = Modifier
                .clip(RoundedCornerShape(AppCornerShape.corner4))
                .clickable { },
            overflow = TextOverflow.Ellipsis,
            maxLines = 1
        )
    }
}