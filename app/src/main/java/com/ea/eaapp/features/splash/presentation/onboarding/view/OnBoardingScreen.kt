import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.ea.eaapp.R
import com.ea.eaapp.core.app.AppPreferences
import com.ea.eaapp.core.component.appbar.CustomAuthAppBar
import com.ea.eaapp.core.rout.AppScreen
import com.ea.eaapp.core.theme.*
import com.ea.eaapp.features.main.MainEvent
import com.ea.eaapp.features.main.MainViewModel
import com.ea.eaapp.features.splash.presentation.onboarding.view.OnBoardingPage
import com.google.accompanist.pager.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun OnBoardingScreen(
    navController: NavController,
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
    sheetState: ModalBottomSheetState,
    coroutineScope: CoroutineScope
) {
    mainViewModel.onEvent(MainEvent.VisibleBottomNavigationChange(false))
    Content(navController, mainViewModel, paddingValues, sheetState, coroutineScope)
}

@OptIn(ExperimentalPagerApi::class, ExperimentalMaterialApi::class)
@Composable
private fun Content(
    navController: NavController,
    mainViewModel: MainViewModel,
    paddingValues: PaddingValues,
    sheetState: ModalBottomSheetState,
    coroutineScope: CoroutineScope
) {
    val pages = listOf(
        OnBoardingPage.First,
        OnBoardingPage.Second,
        OnBoardingPage.Third
    )
    val pagerState = rememberPagerState()
    val context = LocalContext.current
    Surface(
        color = MaterialTheme.colors.background,
        modifier = Modifier
            .fillMaxSize()
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start
        ) {
            //region AppBar

            CustomAuthAppBar(
                backOnClick = {
                    coroutineScope.launch {
                        val position = pagerState.currentPage - 1
                        pagerState.animateScrollToPage(position)
                    }
                },
                skipOnClick = {
                    AppPreferences.setFirstUse(false)
                    navController.navigate(AppScreen.SignInScreen.route) {
                        popUpTo(AppScreen.OnBoardingScreen.route) {
                            inclusive = true
                        }
                    }
                },
                isSkip = true,
                isBack = pagerState.currentPage != 0
            )

            //endregion

            Column(
                modifier = Modifier.weight(1.0f),
                verticalArrangement = Arrangement.Top,
                horizontalAlignment = Alignment.Start
            ) {
                Spacer(modifier = Modifier.padding(AppMargin.dim50))
                HorizontalPager(
                    count = 3,
                    state = pagerState,
                ) {
                    PagerScreen(pages[it])
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(AppMargin.dim16),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                CustomIndicator(2, pagerState.currentPage)

                Button(
                    onClick = {
                        if (pagerState.currentPage == 2) {
                            AppPreferences.setFirstUse(false)
                            navController.navigate(AppScreen.SignInScreen.route) {
                                popUpTo(AppScreen.OnBoardingScreen.route) {
                                    inclusive = true
                                }
                            }
                        } else {
                            coroutineScope.launch {
                                val position = pagerState.currentPage + 1
                                pagerState.animateScrollToPage(position)
                            }
                        }
                    },
                    shape = RoundedCornerShape(AppCornerShape.corner8),
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = MaterialTheme.colors.primary
                    ),
                    modifier = if (pagerState.currentPage == 2) {
                        Modifier.height(AppSize.size48)
                    } else {
                        Modifier.size(AppSize.size48)
                    }
                ) {
                    if (pagerState.currentPage == 2) {
                        Text(
                            text = stringResource(id = R.string.strStart),
                            style = MaterialTheme.typography.button,
                            color = colorWhite,
                            modifier = Modifier.padding(horizontal = AppMargin.dim16)
                        )
                    } else {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_back),
                            contentDescription = null,
                            tint = colorWhite,
                            modifier = Modifier
                                .size(AppSize.size20)
                                .graphicsLayer { rotationZ = 180f }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun PagerScreen(onBoardingPage: OnBoardingPage) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Image(
            modifier = Modifier.fillMaxWidth(),
            painter = painterResource(id = onBoardingPage.image),
            contentDescription = null,
        )

        Text(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1.0f)
                .padding(top = AppMargin.dim16)
                .padding(horizontal = 40.dp),
            text = stringResource(id = onBoardingPage.description),
            style = MaterialTheme.typography.subtitle2,
            fontWeight = FontWeight.W600,
            color = MaterialTheme.colors.onBackground,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun CustomIndicator(count: Int, index: Int) {
    Row(
        modifier = Modifier.wrapContentWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        for (i in 0..count) {
            Indicator(
                backgroundColor = if (i == index) MaterialTheme.colors.primary else colorSilver,
                width = if (i == index) AppSize.size20 else AppSize.size10,
            )
            Spacer(modifier = Modifier.padding(AppMargin.dim2))
        }
    }
}

@Composable
private fun Indicator(
    backgroundColor: Color,
    width: Dp,
    height: Dp = AppSize.size10,
) {
    Box(
        modifier = Modifier
            .clip(CircleShape)
            .width(width)
            .height(height)
            .background(backgroundColor)
    )
}
