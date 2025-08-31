package com.ea.eaapp.features.meal.presentation.combo_meal.view

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.component.animation.AnimatedCounter
import com.ea.eaapp.core.component.button.circle.CustomFloatActionButton
import com.ea.eaapp.core.component.button.rectangle.CustomRectangleButton
import com.ea.eaapp.core.component.divider.CustomDivider
import com.ea.eaapp.core.component.expanded.CustomExpandableCard1
import com.ea.eaapp.core.component.textfield.CustomTextFieldApp
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.AppCornerShape
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize
import com.ea.eaapp.features.common.state_render.CustomErrorState
import com.ea.eaapp.features.common.state_render.CustomLoadingState
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.meal.presentation.combo_meal.viewmodel.ComboMealEvent
import com.ea.eaapp.features.meal.presentation.combo_meal.viewmodel.ComboMealViewModel
import com.ea.eaapp.features.meal.presentation.component.item.ItemComboCategory

@Composable
fun ComboMealScreen(
    navController: NavController,
    viewModel: ComboMealViewModel = hiltViewModel(),
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues
) {
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false, 1))
    Content(navController = navController, viewModel = viewModel)
}

@Composable
private fun Content(
    navController: NavController,
    viewModel: ComboMealViewModel,
) {
    Surface(
        color = MaterialTheme.colors.background,
        modifier = Modifier.fillMaxSize()
    ) {
        val state = viewModel.comboMealState.value
        when (state) {
            is DataState.Loading -> {
                CustomLoadingState()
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
                                    text = product.noOfOrders.toString() + " " + stringResource(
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
                            CustomFloatActionButton(
                                painter = painterResource(id = R.drawable.ic_cart_empty),
                                iconColor = MaterialTheme.colors.onBackground,
                                onClick = {
                                    navController.navigate(AppScreen.CheckOutScreen.route)
                                }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.padding(AppMargin.dim8))

                    Text(
                        text = "Egp " +  product.price.toString(),
                        color = MaterialTheme.colors.primary,
                        overflow = TextOverflow.Ellipsis,
                        style = MaterialTheme.typography.subtitle1,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = AppMargin.dim16)
                    )

                    Spacer(modifier = Modifier.padding(AppMargin.dim8))


                    //endregion

                    CustomDivider()

                    //region Combo
                    Spacer(modifier = Modifier.padding(AppMargin.dim8))

                    state.data.categories.forEach {
                        ItemComboCategory(
                            item = it,
                            onClick = {}
                        )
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
                        isExpand = false,
                        withTopDivider = false,
                        withBottomDivider = false
                    ) {
                        CustomTextFieldApp(
                            placeholder = stringResource(id = R.string.strAddYourNoteHere),
                            onValueChange = { text ->
                                viewModel.onEvent(ComboMealEvent.NoteChanged(text))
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
                                viewModel.onEvent(ComboMealEvent.MinusCount)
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
                                viewModel.onEvent(ComboMealEvent.AddCount)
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
                        onClick = { },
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

/*
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            //region Image And AppBar

            Card(
                modifier = Modifier
                    .height(AppSize.size250),
                shape = RoundedCornerShape(
                    bottomEnd = AppCornerShape.corner8,
                    bottomStart = AppCornerShape.corner8
                )
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    AsyncImage(
                        modifier = Modifier
                            .fillMaxSize(),
                        model = "",
                        contentScale = ContentScale.FillBounds,
                        contentDescription = ""
                    )
                    CustomMealAppBar(
                        backOnClick = { navController.popBackStack() },
                        shareOnClick = { shareWith(context, "Test Message") }
                    )
                }
            }

            //endregion

            //region Combo Meal Info

            ComboMealInfo(navController)
            Spacer(modifier = Modifier.padding(AppMargin.dim8))

            //endregion

            Box(
                modifier = Modifier
                    .background(color = Color(0XFF1A676767))
                    .height(1.dp)
                    .fillMaxWidth()
            )
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
            ChooseMeal(text = stringResource(id = R.string.strChooseFirstMeal))
            ChooseMeal(text = stringResource(id = R.string.strChooseSecondMeal))

            //region Add Note

            Box(
                modifier = Modifier
                    .background(color = Color(0XFF1A676767))
                    .height(1.dp)
                    .fillMaxWidth()
            )

            CustomExpandableCard(
                stringResource(id = R.string.strAddSpecialNote)
            ) {
                Column {
                    CustomTextFieldAddNotes(
                        placeholder = stringResource(id = R.string.strAddYourNoteHere),
                        lines = 3
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim4))
                }

            }

            //endregion

            //region Card Drinks
            Box(
                modifier = Modifier
                    .background(color = Color(0XFF1A676767))
                    .height(1.dp)
                    .fillMaxWidth()
            )

            CustomExpandableCard(
                stringResource(id = R.string.strChooseYourDrink)
            ) {
//                Drinks()
            }
            Box(
                modifier = Modifier
                    .background(color = Color(0XFF1A676767))
                    .height(1.dp)
                    .fillMaxWidth()
            )
            //endregion

            //region Counter
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
            CustomCounter()
            Spacer(modifier = Modifier.padding(AppMargin.dim8))
            //endregion

            //region Button

            CustomRectangleButton(
                {
                    navController.popBackStack()
                },
                stringResource(id = R.string.strAddToCart), AppMargin.dim20
            )

            Spacer(modifier = Modifier.padding(AppMargin.dim8))

            //endregion
        }
 */