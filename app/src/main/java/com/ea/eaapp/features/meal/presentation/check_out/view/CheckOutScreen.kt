package com.ea.eaapp.features.meal.presentation.check_out.view

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.app.AppPreferences
import com.ea.eaapp.core.component.ComposableLifecycle
import com.ea.eaapp.core.component.appbar.CustomAppBarSecondFigure
import com.ea.eaapp.core.component.button.CustomTwoButtonLarge
import com.ea.eaapp.core.component.expanded.CustomExpandableCard
import com.ea.eaapp.core.component.textfield.CustomTextFieldAddNotes
import com.ea.eaapp.core.rout.AppBottomSheet
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.*
import com.ea.eaapp.features.common.state_render.CustomLoadingState
import com.ea.eaapp.features.common.state_render.DataState
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.meal.domain.model.ProductInfo
import com.ea.eaapp.features.meal.presentation.check_out.viewmodel.CheckOutEvent
import com.ea.eaapp.features.meal.presentation.check_out.viewmodel.CheckOutViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@Composable
fun CheckOutScreen(
    navController: NavController,
    viewModel: CheckOutViewModel = hiltViewModel(),
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
) {
    val items = AppPreferences.getCartItems()
    val ids = items.map {
        it.productId
    }
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false, 1))
    ComposableLifecycle { source, event ->
        when (event) {
            Lifecycle.Event.ON_CREATE -> {
                viewModel.onEvent(CheckOutEvent.GetProductInfo(ids))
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
    Content(navController = navController, viewModel = viewModel)
}

@Composable
private fun Content(
    navController: NavController,
    viewModel: CheckOutViewModel,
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

            //region AppBar

            CustomAppBarSecondFigure(
                title = stringResource(id = R.string.strCheckOut),
                leadingOnClick = {
                    navController.popBackStack()
                },
                trailingOnClick = {
                    navController.navigate(AppScreen.NotificationsScreen.route)
                },
                isBackButton = true
            )

            //endregion

            val state = viewModel.productsInfoState.value
            when (state) {
                is DataState.Loading -> {
                    Box(modifier = Modifier.fillMaxSize()) {
                        CustomLoadingState()
                    }
                }

                is DataState.Success -> {
                    Column(
                        modifier = Modifier
                            .verticalScroll(rememberScrollState())
                            .weight(1.0f),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        val items = AppPreferences.getCartItems()
                        val products = state.data.map {
                            val count = items.find { cart ->
                                cart.productId == it.id
                            }!!.quantity
                            it.count = count
                        } as List<ProductInfo>

                        Text(text = "${items.size}")
                        Text(text = "${products.size}")

                        Spacer(modifier = Modifier.padding(AppMargin.dim8))

                        //region SubTotal

                        Box(
                            modifier = Modifier
                                .background(color = Color(0XFF1A676767))
                                .height(1.dp)
                                .fillMaxWidth()
                        )

                        SubTotal()

                        //endregion

                        //region Card Add Notes

                        Box(
                            modifier = Modifier
                                .background(color = Color(0XFF1A676767))
                                .height(1.dp)
                                .fillMaxWidth()
                        )

                        CustomExpandableCard(
                            stringResource(id = R.string.strAddNotesForTheRestaurant),
                        ) {
                            AddNote()
                        }

                        //endregion

                        //region Location

                        Box(
                            modifier = Modifier
                                .background(color = Color(0XFF1A676767))
                                .height(1.dp)
                                .fillMaxWidth()
                        )

                        CustomExpandableCard(
                            stringResource(id = R.string.strDeliveryTo),
                            isExpand = true
                        ) {
//                    CheckLocation(sheetState, scope, mainViewModel)
                        }
                        Box(
                            modifier = Modifier
                                .background(color = Color(0XFF1A676767))
                                .height(1.dp)
                                .fillMaxWidth()
                        )

                        //endregion
                    }

                    Spacer(modifier = Modifier.padding(AppMargin.dim8))
                    CustomTwoButtonLarge(
                        onClick1 = {
                            navController.navigate(AppScreen.ChoosePaymentScreen.route)
                        },
                        onClick2 = {},
                        text1 = stringResource(id = R.string.strCheckOut),
                        text2 = stringResource(id = R.string.strAddMoreItems),
                    )
                    Spacer(modifier = Modifier.padding(AppMargin.dim16))
                }

                is DataState.Failure -> {}
            }

        }

    }
}

@Composable
fun SubTotal() {
    Card(
        backgroundColor = MaterialTheme.colors.background,
        modifier = Modifier.height(AppSize.size50)
    ) {
        Column {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier
                    .padding(horizontal = AppMargin.dim16)
                    .fillMaxSize()
            ) {
                Text(text = stringResource(id = R.string.strSubtotal))
                Spacer(modifier = Modifier.weight(1.0f))
                Text(text = "70.2$")
            }
        }
    }
}

@Composable
fun AddNote() {
    Column {
        Spacer(modifier = Modifier.padding(AppMargin.dim4))
        CustomTextFieldAddNotes(
            placeholder = stringResource(id = R.string.strAddNotes),
            lines = 3
        )
        Spacer(modifier = Modifier.padding(AppMargin.dim4))
    }
}

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun CheckLocation(
    sheetState: ModalBottomSheetState,
    scope: CoroutineScope,
    mainViewModel: MainViewModel
) {
    Card(
        shape = RoundedCornerShape(AppCornerShape.corner8),
        backgroundColor = MaterialTheme.colors.surface,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = AppMargin.dim16, vertical = AppMargin.dim8)
            .height(AppSize.size50)
            .clip(RoundedCornerShape(AppCornerShape.corner8))
            .clickable {
                mainViewModel.currentBottomSheet.value =
                    AppBottomSheet.RecentAddressBottomSheet.route
                scope.launch {
                    sheetState.show()
                }
            }
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Spacer(modifier = Modifier.padding(AppMargin.dim4))
            Text(
                text = "711-2880 Nulla St, Frederick Nebraska 20620",
                color = colorSilver,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1.0f),
            )
            Spacer(modifier = Modifier.padding(AppMargin.dim2))
            Icon(
                painter = painterResource(id = R.drawable.ic_edit),
                contentDescription = "Edit",
                tint = MaterialTheme.colors.primary,
                modifier = Modifier.size(AppSize.size25)
            )
            Spacer(modifier = Modifier.padding(AppMargin.dim4))
        }
    }
}
