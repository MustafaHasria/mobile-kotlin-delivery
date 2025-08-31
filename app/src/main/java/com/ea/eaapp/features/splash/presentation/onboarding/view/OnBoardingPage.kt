package com.ea.eaapp.features.splash.presentation.onboarding.view

import androidx.annotation.DrawableRes
import com.ea.eaapp.R

sealed class OnBoardingPage(
    @DrawableRes
    val image: Int,
    val description: Int
) {
    object First : OnBoardingPage(
        image = R.drawable.img_onboarding1,
        description = R.string.strOnBoarding1
    )

    object Second : OnBoardingPage(
        image = R.drawable.img_onboarding2,
        description = R.string.strOnBoarding2
    )

    object Third : OnBoardingPage(
        image = R.drawable.img_onboarding3,
        description = R.string.strOnBoarding3
    )
}