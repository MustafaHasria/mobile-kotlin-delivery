package com.ea.eaapp.features.meal.presentation.meal.view

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.app.AppPreferences
import com.ea.eaapp.core.app.UiText
import com.ea.eaapp.core.component.ComposableLifecycle
import com.ea.eaapp.core.component.animation.AnimatedCounter
import com.ea.eaapp.core.component.button.rectangle.CustomRectangleButton
import com.ea.eaapp.core.component.divider.CustomDivider
import com.ea.eaapp.core.component.expanded.CustomExpandableCard1
import com.ea.eaapp.core.component.textfield.CustomTextFieldApp
import com.ea.eaapp.core.theme.AppCornerShape
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize
import com.ea.eaapp.features.common.state_render.CustomErrorState
import com.ea.eaapp.features.common.state_render.CustomLoadingState
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.meal.domain.model.Cart
import com.ea.eaapp.features.meal.presentation.component.CartButton
import com.ea.eaapp.features.meal.presentation.component.item.ItemAddition
import com.ea.eaapp.features.meal.presentation.component.item.ItemSize
import com.ea.eaapp.features.meal.presentation.meal.viewmodel.MealEvent
import com.ea.eaapp.features.meal.presentation.meal.viewmodel.MealViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@Composable
fun MealScreen(
    navController: NavController,
    viewModel: MealViewModel = hiltViewModel(),
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
    coroutineScope: CoroutineScope,
    scaffoldState: ScaffoldState,
    restaurantId: String,
    productId: String = "",
    isOpen: Boolean = true
) {
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false, 1))
    ComposableLifecycle { source, event ->
        when (event) {
            Lifecycle.Event.ON_CREATE -> {
                // viewModel.onEvent(MealEvent.GetMealInfo(productId))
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
    Content(
        navController = navController,
        viewModel = viewModel,
        restaurantId = restaurantId,
        coroutineScope = coroutineScope,
        scaffoldState = scaffoldState,
        isOpen = isOpen
    )
}

@Composable
private fun Content(
    navController: NavController,
    viewModel: MealViewModel,
    restaurantId: String,
    coroutineScope: CoroutineScope,
    scaffoldState: ScaffoldState,
    isOpen: Boolean
) {
    val context = LocalContext.current
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colors.background
    ) {
        val state = viewModel.mealState.value
        when (state) {
            is DataState.Loading -> {
                Box(modifier = Modifier.fillMaxSize()) {
                    CustomLoadingState()
                }
            }
            is DataState.Success -> {
                val product = state.data
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState()),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Top
                ) {
                    //region AppBar

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(AppSize.size200)
                            .clip(
                                RoundedCornerShape(
                                    bottomStart = AppCornerShape.corner8,
                                    bottomEnd = AppCornerShape.corner8
                                )
                            )
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_restaurant_place_holder),
                            contentDescription = null,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    }

                    //endregion

                    //region Meal Info

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = AppMargin.dim16)
                    ) {
                        Column(modifier = Modifier.weight(1.0f)) {

                            Spacer(modifier = Modifier.padding(AppMargin.dim8))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = product.name,
                                    color = MaterialTheme.colors.onBackground,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    style = MaterialTheme.typography.subtitle1
                                )

                                Spacer(modifier = Modifier.padding(AppMargin.dim4))

                                Icon(
                                    painter = painterResource(id = R.drawable.ic_star),
                                    contentDescription = "",
                                    tint = MaterialTheme.colors.primary,
                                    modifier = Modifier.size(AppSize.size15)
                                )
                                Spacer(modifier = Modifier.padding(AppMargin.dim2))
                                Text(
                                    text = product.rate.toString(),
                                    color = MaterialTheme.colors.onBackground.copy(alpha = 0.7f),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    style = MaterialTheme.typography.subtitle1
                                )
                            }

                            Spacer(modifier = Modifier.padding(AppMargin.dim6))

                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    painter = painterResource(id = R.drawable.ic_order),
                                    contentDescription = "Order",
                                    tint = MaterialTheme.colors.primary,
                                    modifier = Modifier.size(AppSize.size15)
                                )
                                Spacer(modifier = Modifier.padding(AppMargin.dim2))
                                Text(
                                    text = product.numberOrdered.toString() + " " + stringResource(
                                        id = R.string.strOrders
                                    ),
                                    color = MaterialTheme.colors.onBackground.copy(alpha = 0.7f),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    style = MaterialTheme.typography.body1
                                )
                                Spacer(modifier = Modifier.padding(AppMargin.dim4))
                                Icon(
                                    painter = painterResource(id = R.drawable.ic_fire),
                                    contentDescription = "Fire",
                                    tint = MaterialTheme.colors.primary,
                                    modifier = Modifier.size(AppSize.size15)
                                )
                                Spacer(modifier = Modifier.padding(AppMargin.dim2))
                                Text(
                                    text = product.cal.toString() + " " + stringResource(id = R.string.strKCAL),
                                    color = MaterialTheme.colors.onBackground.copy(0.7f),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    style = MaterialTheme.typography.body1
                                )
                            }
                        }

                        Column {
                            Spacer(modifier = Modifier.padding(AppMargin.dim6))
                            CartButton(navController)
                        }
                    }

                    Spacer(modifier = Modifier.padding(AppMargin.dim8))

                    Text(
                        text = product.descreption,
                        color = MaterialTheme.colors.onBackground.copy(alpha = 0.7f),
                        overflow = TextOverflow.Ellipsis,
                        style = MaterialTheme.typography.subtitle2,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = AppMargin.dim16)
                    )

                    Spacer(modifier = Modifier.padding(AppMargin.dim8))


                    //endregion

                    CustomDivider()

                    //region Sizes

                    var sizes by remember {
                        mutableStateOf(state.data.sizes)
                    }

                    sizes[0].isSelected = true

                    Spacer(modifier = Modifier.padding(AppMargin.dim8))

                    Text(
                        text = stringResource(id = R.string.strChooseMealSize),
                        style = MaterialTheme.typography.subtitle2,
                        color = MaterialTheme.colors.onBackground,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = AppMargin.dim16)
                    )

                    Spacer(modifier = Modifier.padding(AppMargin.dim8))

                    sizes.forEachIndexed { index, productSize ->
                        ItemSize(
                            item = productSize,
                            onClick = {
                                sizes = sizes.mapIndexed { index1, item ->
                                    if (index == index1) {
                                        item.copy(isSelected = true)
                                    } else {
                                        item.copy(isSelected = false)
                                    }
                                }
                            }
                        )
                    }

                    Spacer(modifier = Modifier.padding(AppMargin.dim4))

                    //endregion

                    CustomDivider()

                    //region Meal Ingredients

                    var additions by remember {
                        mutableStateOf(state.data.additions)
                    }

                    CustomExpandableCard1(
                        title = {
                            Text(
                                text = stringResource(id = R.string.strMealIngredients),
                                style = MaterialTheme.typography.subtitle2,
                                color = MaterialTheme.colors.onBackground,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1.0f)
                            )
                        },
                        isExpand = viewModel.formState.isIngredientExpanded,
                        withTopDivider = false,
                        withBottomDivider = false
                    ) {
                        state.data.additions.forEachIndexed { index, productAddition ->
                            ItemAddition(
                                item = productAddition,
                                onClick = {
                                    additions = additions.mapIndexed { index1, item ->
                                        if (index == index1) {
                                            item.copy(isSelected = !item.isSelected)
                                        } else {
                                            item
                                        }
                                    }
                                }
                            )
                        }
                    }

                    //endregion

                    CustomDivider()

                    //region Add Note

                    CustomExpandableCard1(
                        title = {
                            Text(
                                text = stringResource(id = R.string.strAddSpecialNote),
                                style = MaterialTheme.typography.subtitle2,
                                color = MaterialTheme.colors.onBackground,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1.0f)
                            )
                        },
                        isExpand = viewModel.formState.isNoteExpanded,
                        withTopDivider = false,
                        withBottomDivider = false
                    ) {
                        CustomTextFieldApp(
                            placeholder = stringResource(id = R.string.strAddYourNoteHere),
                            onValueChange = { text ->
                                viewModel.onEvent(MealEvent.NoteChanged(text))
                            },
                            text = viewModel.formState.note,
                            isText = true
                        )
                    }

                    //endregion

                    CustomDivider()

                    //region Buttons

                    Spacer(modifier = Modifier.padding(AppMargin.dim8))

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        OutlinedButton(
                            modifier = Modifier.size(AppSize.size48),
                            onClick = {
                                viewModel.onEvent(MealEvent.MinusCount)
                            },
                            shape = CircleShape,
                            border = BorderStroke(
                                width = 1.dp,
                                color = MaterialTheme.colors.primary
                            )
                        ) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_minus),
                                contentDescription = null,
                                tint = MaterialTheme.colors.primary,
                                modifier = Modifier.size(AppSize.size15)
                            )
                        }

                        Spacer(modifier = Modifier.padding(AppMargin.dim4))

                        AnimatedCounter(
                            count = viewModel.formState.count,
                            style = MaterialTheme.typography.subtitle2,
                            modifier = Modifier.padding(AppMargin.dim16),
                            color = MaterialTheme.colors.onBackground
                        )

                        Spacer(modifier = Modifier.padding(AppMargin.dim4))

                        OutlinedButton(
                            modifier = Modifier.size(AppSize.size48),
                            onClick = {
                                viewModel.onEvent(MealEvent.AddCount)
                            },
                            shape = CircleShape,
                            border = BorderStroke(
                                width = 1.dp,
                                color = MaterialTheme.colors.primary
                            )
                        ) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_add),
                                contentDescription = null,
                                tint = MaterialTheme.colors.primary,
                                modifier = Modifier.size(AppSize.size15)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.padding(AppMargin.dim8))


                    val textButton = stringResource(id = R.string.strAddToCart) + " "
                    CustomRectangleButton(
                        onClick = {
                            val cart = Cart(
                                productId = state.data.sizes.find { it.isSelected }!!.id,
                                quantity = viewModel.formState.count,
                                note = viewModel.formState.note,
                                restaurantId = restaurantId,
                                restaurantOrderId = null,
                            )
                            AppPreferences.storeCartItem(cart)
                            coroutineScope.launch {
                                scaffoldState.snackbarHostState.showSnackbar(
                                    message = UiText.StringResource(resId = R.string.strAddItemToCart)
                                        .asString(context)
                                )
                            }
//                            if (isOpen) {
//
//                            } else {
//                                Toast.makeText(context, "المطعم مغلق", Toast.LENGTH_SHORT).show()
//                            }

                        },
                        text = textButton
                    )

                    Spacer(modifier = Modifier.padding(AppMargin.dim8))

                    //endregion
                }
            }
            is DataState.Failure -> {
                CustomErrorState(uiText = state.uiText, message = state.message)
            }
            else -> {}
        }
    }
}