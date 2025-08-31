package com.ea.eaapp.features.markets.presentation.market_product.view

import android.content.Context
import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import coil.request.ImageRequest
import com.ea.eaapp.R
import com.ea.eaapp.core.app.Constants
import com.ea.eaapp.core.component.ComposableLifecycle
import com.ea.eaapp.core.component.CustomCounter
import com.ea.eaapp.core.component.button.rectangle.CustomRectangleButton
import com.ea.eaapp.core.component.divider.CustomDivider
import com.ea.eaapp.core.component.divider.CustomHandDivider
import com.ea.eaapp.core.component.shimmer.AnimatedShimmer
import com.ea.eaapp.core.component.shimmer.ShimmerItemWorkTime
import com.ea.eaapp.core.theme.AppCornerShape
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize
import com.ea.eaapp.core.theme.colorSilver
import com.ea.eaapp.features.common.state_render.ContentScreen
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.markets.domain.model.MarketProduct
import com.ea.eaapp.features.markets.presentation.market_product.viewmodel.MarketProductDetailsEvent
import com.ea.eaapp.features.markets.presentation.market_product.viewmodel.MarketProductViewModel
import com.holix.android.bottomsheetdialog.compose.BottomSheetBehaviorProperties
import com.holix.android.bottomsheetdialog.compose.BottomSheetDialog
import com.holix.android.bottomsheetdialog.compose.BottomSheetDialogProperties

@Composable
fun MarketProductDetailsBottomSheet(
    viewModel: MarketProductViewModel = hiltViewModel(),
    navController: NavController,
    setShowBottomSheet: (Boolean) -> Unit,
    returnValue: () -> Unit,
    productId: String,
    marketName: String
) {
    val context = LocalContext.current
    ComposableLifecycle { source, event ->
        when (event) {
            Lifecycle.Event.ON_CREATE -> {
                viewModel.onEvent(MarketProductDetailsEvent.GetMarketProductDetails(productId = productId))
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
            context = context,
            marketName= marketName
        )
    }
}

@OptIn(ExperimentalMaterialApi::class)
@Composable
private fun Content(
    navController: NavController,
    viewModel: MarketProductViewModel,
    setShowBottomSheet: (Boolean) -> Unit,
    returnValue: () -> Unit,
    context: Context,
    marketName: String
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
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = AppMargin.dim16)
        ) {


            Spacer(modifier = Modifier.padding(AppMargin.dim4))
            CustomHandDivider()
            Spacer(modifier = Modifier.padding(AppMargin.dim8))

            //region Title

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = AppMargin.dim8),
                verticalAlignment = Alignment.CenterVertically,
            ) {

                Text(
                    text = marketName,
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

            Spacer(modifier = Modifier.padding(AppMargin.dim4))

            CustomDivider()

            Spacer(modifier = Modifier.padding(AppMargin.dim8))

            //endregion

            val productDetails = viewModel.marketProductDetailsState.value

            when (productDetails) {
                is DataState.Loading -> {
                    repeat(5) {
                        AnimatedShimmer {
                            ShimmerItemWorkTime(brush = it)
                        }
                    }
                }
                is DataState.Success -> {
                    val details = productDetails.data
                    if (details == null) {
                        EmptyData()
                    } else {
                        productContent(
                            navController = navController,
                            details = details,
                            viewModel = viewModel
                        )
                    }
                }
                is DataState.Failure -> {}
            }
        }


    }
}


@Composable
fun productContent(
    navController: NavController,
    details: MarketProduct,
    viewModel: MarketProductViewModel,
) {

    val context = LocalContext.current
    val configuration = LocalConfiguration.current
    val url = Constants.IMAGE_PATH_MARKET_PRODUCT + details.imageUrl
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
            .height(AppSize.size150)
            .fillMaxWidth()
            .clip(RoundedCornerShape(AppCornerShape.corner8))
    ) {
        Image(
            painter = image,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
            contentDescription = ""
        )
    }

    Spacer(
        modifier = Modifier
            .padding(AppMargin.dim4)
            .fillMaxWidth()
    )

    Text(
        text = details.name,
        style = MaterialTheme.typography.subtitle1,
        color = MaterialTheme.colors.primary,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
    )

    Spacer(
        modifier = Modifier
            .padding(AppMargin.dim2)
            .fillMaxWidth()
    )

    Text(
        text = details.description,
        style = MaterialTheme.typography.subtitle2,
        color = MaterialTheme.colors.onBackground,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
    )

    Spacer(
        modifier = Modifier
            .padding(AppMargin.dim2)
            .fillMaxWidth()
    )


    Text(
        text = details.price.toString(),
        style = MaterialTheme.typography.subtitle2,
        color = MaterialTheme.colors.onBackground,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
    )

    Spacer(modifier = Modifier.padding(AppMargin.dim4))
    if (details.offerPrice != 0.0 ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start
        ) {

            Text(
                text = details.offerPrice.toString() + " EGP",
                style = MaterialTheme.typography.body1,
                color = colorSilver,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                textDecoration = TextDecoration.LineThrough

            )

            Spacer(modifier = Modifier.padding(AppMargin.dim4))

            Text(
                text = details.price.toString() + " EGP",
                style = MaterialTheme.typography.subtitle2,
                color = MaterialTheme.colors.primary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )

        }
    } else {
        Text(
            text = details.price.toString() + " EGP",
            style = MaterialTheme.typography.subtitle2,
            color = MaterialTheme.colors.primary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }

    //region Counter
    Spacer(modifier = Modifier.padding(AppMargin.dim8))

    Column (modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
        ){
        CustomCounter()
    }

    Spacer(modifier = Modifier.padding(AppMargin.dim8))
    //endregion

    //region Button

    CustomRectangleButton(
        {
            navController.popBackStack()
        },
        stringResource(id = R.string.strAddToCart), AppMargin.dim20
    )

    Spacer(modifier = Modifier.padding(AppMargin.dim16))

    //endregion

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
            text = stringResource(id = R.string.strEmptyData),
            style = MaterialTheme.typography.subtitle2,
            color = MaterialTheme.colors.onSurface,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}
