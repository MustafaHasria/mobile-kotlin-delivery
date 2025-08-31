package com.ea.eaapp.features.markets.presentation.market_category.view

import android.content.Context
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyGridState
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import coil.request.ImageRequest
import com.ea.eaapp.R
import com.ea.eaapp.core.app.Constants
import com.ea.eaapp.core.component.divider.CustomDivider
import com.ea.eaapp.core.component.divider.CustomHandDivider
import com.ea.eaapp.core.theme.AppCornerShape
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize
import com.ea.eaapp.features.markets.domain.model.MarketCategory
import com.ea.eaapp.features.markets.presentation.market_details.viewmodel.MarketDetailsEvent
import com.ea.eaapp.features.markets.presentation.market_details.viewmodel.MarketDetailsViewModel
import com.holix.android.bottomsheetdialog.compose.BottomSheetDialog
import com.holix.android.bottomsheetdialog.compose.BottomSheetDialogProperties

@Composable
fun MarketCategoryBottomSheet(
    viewModel: MarketDetailsViewModel = hiltViewModel(),
    navController: NavController,
    setShowBottomSheet: (Boolean) -> Unit,
    returnValue: () -> Unit,
    categories: List<MarketCategory>
) {
    val context = LocalContext.current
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
            context = context,
            categories =categories
        )
    }
}

@OptIn(ExperimentalMaterialApi::class)
@Composable
private fun Content(
    navController: NavController,
    viewModel: MarketDetailsViewModel,
    setShowBottomSheet: (Boolean) -> Unit,
    returnValue: () -> Unit,
    context: Context,
    categories: List<MarketCategory>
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
                    text = stringResource(id = R.string.strCategories),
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

            val lazyGridScrollState = rememberLazyGridState()

            Categories(
                lazyGridScrollState,
                categories = categories,
                viewModel = viewModel,
                setShowBottomSheet = setShowBottomSheet
            )
        }
    }
}


//region Categories

@Composable
private fun Categories(
    lazyGridScrollState: LazyGridState,
    categories: List<MarketCategory>,
    viewModel: MarketDetailsViewModel,
    setShowBottomSheet: (Boolean) -> Unit
) {
    LazyVerticalGrid(
        state= lazyGridScrollState,
        modifier = Modifier.padding(horizontal = AppMargin.dim4),
        columns = GridCells.Fixed(3),
        content ={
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
                Column(modifier = Modifier
                    .padding(vertical = AppMargin.dim2)
                    .clickable {
                        viewModel.onEvent(MarketDetailsEvent.ChangeName(categories[it].name))
                        viewModel.onEvent(MarketDetailsEvent.ModeChanged(1))
                        viewModel.onEvent(MarketDetailsEvent.GetMarketSubCategory(categories[it].id))
                        viewModel.onEvent(MarketDetailsEvent.GetMarketProductPart(categories[it].id))
                        setShowBottomSheet(false)
                    },
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center) {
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
                    Text(text = categories[it].name,
                        color = MaterialTheme.colors.primary,
                        style = MaterialTheme.typography.subtitle2,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis)

                }
            }
        }
    )

}
//endregion