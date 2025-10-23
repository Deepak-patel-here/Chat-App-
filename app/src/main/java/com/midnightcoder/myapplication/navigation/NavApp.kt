package com.midnightcoder.myapplication.navigation

import android.app.Activity
import androidx.activity.compose.LocalActivity
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.midnightcoder.myapplication.presentation.screens.otpscreen.OtpVerificationScreen
import com.midnightcoder.myapplication.presentation.screens.onboarding.OnBoardingScreen
import com.midnightcoder.myapplication.presentation.screens.phone.PhoneNumberScreen
import com.midnightcoder.myapplication.presentation.screens.splash.SplashScreen
import com.midnightcoder.myapplication.presentation.viewmodels.AuthViewModel

@Composable
fun NavApp(modifier: Modifier = Modifier,authViewModel: AuthViewModel= hiltViewModel<AuthViewModel>()) {

    val navController = rememberNavController()
    val context = LocalContext.current
    val activity = context as? Activity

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
                activity?.let {
                    authViewModel.sendOtp(){
                        if(it){
                            navController.navigate(Routes.OtpVerificationScreen(number))
                        }
                    }
                }
            })
        }

        composable <Routes.OtpVerificationScreen>{
            val data=it.toRoute<Routes.OtpVerificationScreen>()
            OtpVerificationScreen(navController = navController, onBackClick = {navController.popBackStack()}, onVerifyClick = {otp->
                authViewModel.verifyOtp(){
                    if(it){
                        navController.navigate(Routes.HomeScreen){
                            popUpTo(Routes.OtpVerificationScreen){inclusive=true}
                        }
                    }
                }
            }, phoneNumber = data.number)
        }
    }



}