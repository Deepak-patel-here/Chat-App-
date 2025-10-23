package com.midnightcoder.myapplication.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.midnightcoder.myapplication.presentation.screens.otpscreen.OtpVerificationScreen
import com.midnightcoder.myapplication.presentation.screens.onboarding.OnBoardingScreen
import com.midnightcoder.myapplication.presentation.screens.phone.PhoneNumberScreen
import com.midnightcoder.myapplication.presentation.screens.splash.SplashScreen

@Composable
fun NavApp(modifier: Modifier = Modifier) {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.SplashScreen
    ) {
        composable<Routes.SplashScreen> {
            SplashScreen(onNavigate = { navController.navigate(Routes.OnBoarding) })
        }

        composable<Routes.OnBoarding> {
            OnBoardingScreen(onFinish = { navController.navigate(Routes.PhoneNumber) })
        }

        composable <Routes.PhoneNumber>{
            PhoneNumberScreen(onContinueClick = {number->
                navController.navigate(Routes.OtpVerificationScreen(number))
            })
        }

        composable <Routes.OtpVerificationScreen>{
            val data=it.toRoute<Routes.OtpVerificationScreen>()
            OtpVerificationScreen(onBackClick = {navController.popBackStack()}, onVerifyClick = {}, phoneNumber = data.number)
        }
    }



}