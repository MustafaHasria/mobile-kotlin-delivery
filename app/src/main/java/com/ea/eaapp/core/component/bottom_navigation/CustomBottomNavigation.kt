package com.ea.eaapp.core.component.bottom_navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.ea.eaapp.R
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.AppElevation
import com.ea.eaapp.core.theme.AppMargin
import com.ea.eaapp.core.theme.AppSize
import com.ea.eaapp.core.theme.colorBlack
import com.ea.eaapp.features.main.MainViewModel

/*
* background is secondary
* selected item is primary
* unselected item is onBackground
*/
@Composable
fun CustomBottomNavigation(navController: NavController, viewModel: MainViewModel) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination

    BottomNavigation(
        backgroundColor = MaterialTheme.colors.secondary,
        contentColor = colorBlack,
        modifier = Modifier
            .height(120.dp)
            .fillMaxWidth(),
        elevation = AppElevation.elevation8
    ) {

        //region Item Home

        BottomNavigationItem(
            icon = {
                Icon(
                    painter = painterResource(id = R.drawable.ic_home),
                    contentDescription = "",
                    modifier = Modifier.size(AppSize.size25),
                )
            },
            label = {
                ItemText(stringResource(id = R.string.strHome))
            },
            selected = viewModel.formState.currentIndexBottomNavigation == 0,
            selectedContentColor = MaterialTheme.colors.primary,
            unselectedContentColor = MaterialTheme.colors.onBackground,
            onClick = {
                if (viewModel.formState.currentIndexBottomNavigation != 0) {
                    navController.navigate(AppScreen.HomeScreen.route)
                }
            }
        )

        //endregionثقبغ

        //region Item Favorites

        BottomNavigationItem(
            icon = {
                Icon(
                    painter = painterResource(id = R.drawable.ic_love),
                    contentDescription = "",
                    modifier = Modifier.size(AppSize.size25),
                )
            },
            label = {
                ItemText(stringResource(id = R.string.strFavorites))
            },
            selected = viewModel.formState.currentIndexBottomNavigation == 1,
            selectedContentColor = MaterialTheme.colors.primary,
            unselectedContentColor = MaterialTheme.colors.onBackground,
            onClick = {
                if (viewModel.formState.currentIndexBottomNavigation != 1) {
                    navController.navigate(AppScreen.FavoritesScreen.route)
                }
            }
        )

        //endregion

        Spacer(modifier = Modifier.padding(AppMargin.dim28))

        //region Item Order

        BottomNavigationItem(
            icon = {
                Icon(
                    painter = painterResource(id = R.drawable.ic_outline_delevary),
                    contentDescription = "",
                    modifier = Modifier.size(AppSize.size25),
                )
            },
            label = {
                ItemText(stringResource(id = R.string.strOrder))
            },
            selected = viewModel.formState.currentIndexBottomNavigation == 3,
            selectedContentColor = MaterialTheme.colors.primary,
            unselectedContentColor = MaterialTheme.colors.onBackground,
            onClick = {
                if (viewModel.formState.currentIndexBottomNavigation != 3) {
                    navController.navigate(AppScreen.OrderHistoryScreen.route)
                }
            }
        )

        //endregion

        //region Item Profile

        BottomNavigationItem(
            icon = {
                Icon(
                    painter = painterResource(id = R.drawable.ic_profile),
                    contentDescription = "",
                    modifier = Modifier.size(AppSize.size25),
                )
            },
            label = {
                ItemText(stringResource(id = R.string.strProfile))
            },
            selected = viewModel.formState.currentIndexBottomNavigation == 4,
            selectedContentColor = MaterialTheme.colors.primary,
            unselectedContentColor = MaterialTheme.colors.onBackground,
            onClick = {
                if (viewModel.formState.currentIndexBottomNavigation != 4) {
                    navController.navigate(AppScreen.ProfileScreen.route)
                }
            }
        )

        //endregion
    }
}

@Composable
private fun ItemText(title: String) {
    Text(
        text = title.uppercase(),
        style = MaterialTheme.typography.overline,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
    )
}

