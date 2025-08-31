package com.ea.eaapp.core.rout

import OnBoardingScreen
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.ModalBottomSheetState
import androidx.compose.material.ScaffoldState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.ea.eaapp.features.address.presentation.add_address.view.AddNewAddressScreen
import com.ea.eaapp.features.address.presentation.saved_addresses.view.SavedAddressScreen
import com.ea.eaapp.features.auth.presentation.forget_password.view.ForgetPasswordScreen
import com.ea.eaapp.features.auth.presentation.reset_password.view.ResetPasswordScreen
import com.ea.eaapp.features.auth.presentation.sigin.view.SignInScreen
import com.ea.eaapp.features.auth.presentation.signup.view.SignUpScreen
import com.ea.eaapp.features.auth.presentation.verify.view.VerifyScreen
import com.ea.eaapp.features.favorite.presentation.view.screen.FavoritesScreen
import com.ea.eaapp.features.home.presentation.home.view.HomeScreen
import com.ea.eaapp.features.home.presentation.map.view.MapScreen
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.markets.presentation.market_details.view.MarketDetailsScreen
import com.ea.eaapp.features.markets.presentation.market.view.screen.MarketsScreen
import com.ea.eaapp.features.meal.presentation.check_out.view.CheckOutScreen
import com.ea.eaapp.features.meal.presentation.combo_meal.view.ComboMealScreen
import com.ea.eaapp.features.meal.presentation.meal.view.MealScreen
import com.ea.eaapp.features.notification.presentation.notifications.view.NotificationsScreen
import com.ea.eaapp.features.order.presentation.view.CanceledOrderScreen
import com.ea.eaapp.features.order.presentation.view.DeliveredOrderScreen
import com.ea.eaapp.features.order.presentation.view.OnProgressOrderScreen
import com.ea.eaapp.features.order.presentation.view.OrderHistoryScreen
import com.ea.eaapp.features.payment.presentation.view.screen.AddPaymentMethodScreen
import com.ea.eaapp.features.payment.presentation.view.screen.ChoosePaymentScreen
import com.ea.eaapp.features.profile.presentation.about_us.about.view.AboutUsScreen
import com.ea.eaapp.features.profile.presentation.about_us.policy.view.PrivacyPolicyScreen
import com.ea.eaapp.features.profile.presentation.balance.view.BalanceScreen
import com.ea.eaapp.features.profile.presentation.balance.view.TransferPointsScreen
import com.ea.eaapp.features.profile.presentation.help_and_support.faqs.view.FAQSScreen
import com.ea.eaapp.features.profile.presentation.help_and_support.my_complaints.view.ComplaintDetailsScreen
import com.ea.eaapp.features.profile.presentation.help_and_support.my_complaints.view.MyComplaintsScreen
import com.ea.eaapp.features.profile.presentation.help_and_support.my_question.view.AddQuestionScreen
import com.ea.eaapp.features.profile.presentation.help_and_support.my_question.view.MyQuestionsScreen
import com.ea.eaapp.features.profile.presentation.help_and_support.support.view.HelpAndSupportScreen
import com.ea.eaapp.features.profile.presentation.personal_information.change_email.view.ChangeEmailScreen
import com.ea.eaapp.features.profile.presentation.personal_information.change_password.view.ChangePasswordScreen
import com.ea.eaapp.features.profile.presentation.personal_information.profile_info.view.PersonalInformationScreen
import com.ea.eaapp.features.profile.presentation.profile_info.view.ProfileScreen
import com.ea.eaapp.features.profile.presentation.setting.setting.view.SettingScreen
import com.ea.eaapp.features.profile.presentation.view.screen.*
import com.ea.eaapp.features.order.presentation.stor_rate.view.RateStoreScreen
import com.ea.eaapp.features.restaurant.presentation.restaurant_details.view.RestaurantDetailsScreen
import com.ea.eaapp.features.restaurant.presentation.restaurants.view.RestaurantsScreen
import com.ea.eaapp.features.search.presentation.search.view.SearchScreen
import com.ea.eaapp.features.special_order.presentation.add_order.view.AddSpecialOrderScreen
import com.ea.eaapp.features.splash.presentation.select_city.view.SelectCityScreen
import com.ea.eaapp.features.splash.presentation.select_country.view.SelectCountryScreen
import com.ea.eaapp.features.splash.presentation.splash.view.SplashScreen
import com.ea.eaapp.features.special_order.presentation.view.screen.OrderDetailsScreen
import com.ea.eaapp.features.special_order.presentation.view.screen.ReceivedOffersScreen
import kotlinx.coroutines.CoroutineScope

//@OptIn(ExperimentalAnimationApi::class)
@OptIn(ExperimentalMaterialApi::class)
@Composable
fun NavigationGraph(
    navHostController: NavHostController,
    paddingValues: PaddingValues,
    mainViewModel: MainViewModel,
    sheetState: ModalBottomSheetState,
    coroutineScope: CoroutineScope,
    scaffoldState: ScaffoldState
) {
    NavHost(
        navController = navHostController,
        startDestination = AppScreen.SplashScreen.route,
//        startDestination = AppScreen.HomeScreen.route,
//        enterTransition = {
//            slideIntoContainer(AnimatedContentScope.SlideDirection.Left, animationSpec = tween(100))
//            slideIntoContainer(AnimatedContentScope.SlideDirection.Left, animationSpec = tween(100))
//        },
//        exitTransition = {
//            slideOutOfContainer(
//                AnimatedContentScope.SlideDirection.Left,
//                animationSpec = tween(100)
//            )
//        },
//        popEnterTransition = {
//            slideIntoContainer(
//                AnimatedContentScope.SlideDirection.Right,
//                animationSpec = tween(100)
//            )
//        },
//        popExitTransition = {
//            slideOutOfContainer(
//                AnimatedContentScope.SlideDirection.Right,
//                animationSpec = tween(100)
//            )
//        }
    ) {

        composable(route = AppScreen.HomeScreen.route) {
            HomeScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
            )
        }

        composable(route = AppScreen.RestaurantsScreen.route) {
            RestaurantsScreen(
                navController = navHostController,
                mainViewModel = mainViewModel,
                paddingValues = paddingValues,
                sheetState = sheetState,
                scope = coroutineScope
            )
        }


        composable(route = AppScreen.RestaurantDetailsScreen.route  + "/{restaurantId}") {
            val restaurantId = remember {
                it.arguments?.getString("restaurantId")
            }
            RestaurantDetailsScreen(
                navController = navHostController,
                mainViewModel = mainViewModel,
                paddingValues = paddingValues,
                restaurantId = restaurantId!!
            )
        }

        composable(route = AppScreen.ProfileScreen.route) {
            ProfileScreen(
                navController = navHostController,
                mainViewModel = mainViewModel,
                paddingValues = paddingValues
            )
        }

        composable(route = AppScreen.BalanceScreen.route) {
            BalanceScreen(
                navController = navHostController,
                mainViewModel = mainViewModel,
                paddingValues = paddingValues
            )
        }

        composable(route = AppScreen.PaymentInformationScreen.route) {
            PaymentInformationScreen(
                navController = navHostController,
                mainViewModel = mainViewModel,
                paddingValues = paddingValues
            )
        }

        composable(route = AppScreen.SavedAddressScreen.route) {
            SavedAddressScreen(
                navController = navHostController,
                mainViewModel = mainViewModel,
                paddingValues = paddingValues
            )
        }

        composable(route = AppScreen.AboutUsScreen.route) {
            AboutUsScreen(
                navController = navHostController,
                mainViewModel = mainViewModel,
                paddingValues = paddingValues
            )
        }

        composable(route = AppScreen.RateAppScreen.route) {
            RateAppScreen(
                navController = navHostController,
                mainViewModel = mainViewModel,
                paddingValues = paddingValues
            )
        }

        composable(route = AppScreen.SettingScreen.route) {
            SettingScreen(
                navController = navHostController,
                mainViewModel = mainViewModel,
                paddingValues = paddingValues
            )
        }

        composable(route = AppScreen.TermsOfUserScreen.route) {
            TermsOfUserScreen(
                navController = navHostController,
                mainViewModel = mainViewModel,
                paddingValues = paddingValues
            )
        }

        composable(route = AppScreen.PrivacyPolicyScreen.route) {
            PrivacyPolicyScreen(
                navController = navHostController,
                mainViewModel = mainViewModel,
                paddingValues = paddingValues
            )
        }

        composable(route = AppScreen.HelpAndSupportScreen.route) {
            HelpAndSupportScreen(
                navController = navHostController,
                mainViewModel = mainViewModel,
                paddingValues = paddingValues
            )
        }

        composable(route = AppScreen.FAQSScreen.route) {
            FAQSScreen(
                navController = navHostController,
                mainViewModel = mainViewModel,
                paddingValues = paddingValues
            )
        }

        composable(route = AppScreen.MyComplaintsScreen.route) {
            MyComplaintsScreen(
                navController = navHostController,
                mainViewModel = mainViewModel,
                paddingValues = paddingValues
            )
        }

        composable(route = AppScreen.ComplaintDetailsScreen.route + "/{complaintId}",
            arguments = listOf(
                navArgument("complaintId") {
                    type = NavType.StringType
                }
            )
        ) {
            val complaintId = remember {
                it.arguments?.getString("complaintId")
            }
            ComplaintDetailsScreen(
                navController = navHostController,
                mainViewModel = mainViewModel,
                paddingValues = paddingValues,
                complaintId = complaintId!!
            )
        }

        composable(route = AppScreen.ComplaintsScreen.route) {
            //TODO ComplaintsScreen(navController = navHostController)
        }

        composable(route = AppScreen.NotificationToneScreen.route) {
            NotificationToneScreen(
                navController = navHostController,
                mainViewModel = mainViewModel,
                paddingValues = paddingValues
            )
        }

        composable(route = AppScreen.PaymentScreen.route) {
            //TODO PaymentScreen(navController = navHostController)
        }

        composable(route = AppScreen.EditProfileScreen.route) {
            //TODO EditProfileScreen(navController = navHostController)
        }

        composable(route = AppScreen.OrderHistoryScreen.route) {
            OrderHistoryScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel
            )
        }

        composable(route = AppScreen.OnProgressScreen.route + "/{orderId}",
            arguments = listOf(
                navArgument("orderId") {
                    type = NavType.StringType
                },
            )
        ){
            val orderId = remember {
                it.arguments?.getString("orderId")
            }
            OnProgressOrderScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                orderId = orderId!!
            )
        }

        composable(route = AppScreen.CanceledOrderScreen.route + "/{orderId}",
            arguments = listOf(
                navArgument("orderId") {
                    type = NavType.StringType
                },
            )
        ){
                val orderId = remember {
                    it.arguments?.getString("orderId")
                }
            CanceledOrderScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                orderId = orderId!!
            )
        }

        composable(route = AppScreen.RateRestaurantScreen.route + "/{orderId}",
            arguments = listOf(
                navArgument("orderId") {
                    type = NavType.StringType
                },
            )
        ){
            val orderId = remember {
                it.arguments?.getString("orderId")
            }
            RateStoreScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                orderId = orderId!!,
            )
        }

        composable(route = AppScreen.DeliveredOrderScreen.route + "/{orderId}",
            arguments = listOf(
                navArgument("orderId") {
                    type = NavType.StringType
                },
            )
        ){
            val orderId = remember {
                it.arguments?.getString("orderId")
            }
            DeliveredOrderScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                orderId = orderId!!

            )

        }

        composable(route = AppScreen.SignInScreen.route) {
            SignInScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                scaffoldState = scaffoldState,
                coroutineScope = coroutineScope
            )
        }

        composable(route = AppScreen.SignUpScreen.route) {
            SignUpScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                scaffoldState = scaffoldState,
                coroutineScope = coroutineScope
            )
        }

        composable(route = AppScreen.ResetPasswordScreen.route) {
            ResetPasswordScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                scaffoldState = scaffoldState,
                coroutineScope = coroutineScope
            )
        }

        composable(route = AppScreen.ForgetPasswordScreen.route) {
            ForgetPasswordScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                scaffoldState = scaffoldState,
                coroutineScope = coroutineScope
            )
        }

        /* source is flag for know navigate from where ?
         * if is 0 navigate from signup
         * if is 1 navigate from forget password
         */
        composable(
            route = AppScreen.VerifyScreen.route + "/{source}",
            arguments = listOf(
                navArgument("source") {
                    type = NavType.IntType
                },
            )
        ) {
            val source = remember {
                it.arguments?.getInt("source")
            }
            VerifyScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                scaffoldState = scaffoldState,
                coroutineScope = coroutineScope,
                source = source!!
            )
        }

        composable(
            route = AppScreen.MealScreen.route + "/{restaurantId}/{productId}/{isOpen}",
            arguments = listOf(
                navArgument("restaurantId") {
                    type = NavType.StringType
                },
                navArgument("productId") {
                    type = NavType.StringType
                },
                navArgument("isOpen") {
                    type = NavType.BoolType
                },
            )
        ) {
            val restaurantId = remember {
                it.arguments?.getString("restaurantId")
            }
            val productId = remember {
                it.arguments?.getString("productId")
            }
            val isOpen = remember {
                it.arguments?.getBoolean("isOpen")
            }
            MealScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                coroutineScope = coroutineScope,
                scaffoldState = scaffoldState,
                mainViewModel = mainViewModel,
                restaurantId = restaurantId!!,
                productId = productId!!,
                isOpen = isOpen!!
            )
        }

        composable(route = AppScreen.ComboMealScreen.route) {
            ComboMealScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel
            )
        }

        composable(route = AppScreen.CheckOutScreen.route) {
            CheckOutScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
            )
        }

        composable(
            route = AppScreen.AddNewAddressScreen.route + "/{addressId}",
            arguments = listOf(
                navArgument("addressId") {
                    type = NavType.StringType
                },
            )
        ) {
            val addressId = remember {
                it.arguments?.getString("addressId")
            }
            AddNewAddressScreen(
                navController = navHostController,
                mainViewModel = mainViewModel,
                paddingValues = paddingValues,
                coroutineScope = coroutineScope,
                scaffoldState = scaffoldState,
                addressId = addressId!!
            )
        }

        composable(route = AppScreen.ChoosePaymentScreen.route) {
            ChoosePaymentScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                sheetState = sheetState,
                scope = coroutineScope
            )
        }

        composable(route = AppScreen.AddPaymentMethodScreen.route) {
            AddPaymentMethodScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel
            )
        }

        composable(route = AppScreen.MarketsScreen.route) {
            MarketsScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                sheetState = sheetState,
                scope = coroutineScope
            )
        }

        composable(route = AppScreen.MarketDetailsScreen.route
                + "/{marketId}",
        arguments = listOf(
            navArgument("marketId") {
                type = NavType.StringType
            },
            )
        ) {
            val marketId = remember {
                it.arguments?.getString("marketId")
            }
            MarketDetailsScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                marketId = marketId!!
            )
        }

        composable(
            route = AppScreen.SearchScreen.route + "/{source}",
            arguments = listOf(
                navArgument("source") {
                    type = NavType.IntType
                },
            )
        ) {
            val source = remember {
                it.arguments?.getInt("source")
            }
            SearchScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                source = source!!
            )
        }

        composable(route = AppScreen.NotificationsScreen.route) {
            NotificationsScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel
            )
        }

        composable(route = AppScreen.FavoritesScreen.route) {
            FavoritesScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                sheetState = sheetState,
                scope = coroutineScope
            )
        }

        composable(route = AppScreen.AddSpecialOrderScreen.route) {
            AddSpecialOrderScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel
            )
        }

        composable(route = AppScreen.ReceivedOffersScreen.route) {
            ReceivedOffersScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel
            )
        }

        composable(route = AppScreen.OrderDetailsScreen.route) {
            OrderDetailsScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                sheetState = sheetState,
                scope = coroutineScope
            )
        }

        composable(route = AppScreen.SplashScreen.route) {
            SplashScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel
            )
        }

        composable(route = AppScreen.OnBoardingScreen.route) {
            OnBoardingScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                sheetState = sheetState,
                coroutineScope = coroutineScope
            )
        }

        composable(route = AppScreen.SelectCountryScreen.route) {
            SelectCountryScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel
            )
        }

        composable(route = AppScreen.SelectCityScreen.route) {
            SelectCityScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel
            )
        }

        composable(route = AppScreen.MyQuestionScreen.route) {
            MyQuestionsScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel
            )
        }

        composable(route = AppScreen.AddQuestionScreen.route) {
            AddQuestionScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                coroutineScope = coroutineScope,
                scaffoldState = scaffoldState
            )
        }

        composable(route = AppScreen.PersonalInformationScreen.route) {
            PersonalInformationScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                coroutineScope = coroutineScope,
                scaffoldState = scaffoldState
            )
        }

        composable(route = AppScreen.ChangeEmailScreen.route) {
            ChangeEmailScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                coroutineScope = coroutineScope,
                scaffoldState = scaffoldState
            )
        }

        composable(route = AppScreen.ChangePasswordScreen.route) {
            ChangePasswordScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel,
                coroutineScope = coroutineScope,
                scaffoldState = scaffoldState
            )
        }

        composable(route = AppScreen.MapScreen.route) {
            MapScreen(
                navController = navHostController,
                paddingValues = paddingValues,
                mainViewModel = mainViewModel
            )
        }

        composable(route = AppScreen.TransferPointsScreen.route) {
            TransferPointsScreen(
                navController = navHostController,
                mainViewModel = mainViewModel,
                paddingValues = paddingValues,
            )
        }

    }
}