package com.midnightcoder.myapplication.presentation.screens.splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.midnightcoder.myapplication.R
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onNavigate:()->Unit,modifier: Modifier = Modifier) {

    LaunchedEffect(Unit) {
        delay(2000)
        onNavigate()
    }

    Box(modifier = Modifier.fillMaxSize().background(
        color = Color(0xFFFFCCCB)
    ),
        contentAlignment = Alignment.Center){
        Image(
            painter = painterResource(R.drawable.share),
            contentDescription = null,
            modifier = Modifier.size(100.dp)
        )
    }

}