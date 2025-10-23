package com.midnightcoder.myapplication.presentation.screens.onboarding

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedIconButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.google.accompanist.pager.HorizontalPager
import com.google.accompanist.pager.HorizontalPagerIndicator
import com.google.accompanist.pager.rememberPagerState
import com.midnightcoder.myapplication.R
import kotlinx.coroutines.launch
import kotlin.collections.get

@Composable
fun OnBoardingScreen(onFinish: () -> Unit, modifier: Modifier = Modifier) {
    val listOfItem = rememberSaveable { getOnBoardingData() }
    val pagerState = rememberPagerState(0)
    val scope = rememberCoroutineScope()
    val colorScheme = MaterialTheme.colorScheme

    Column(
        modifier = modifier
            .fillMaxSize(),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        //----------------Horizontal pager----------------//
        HorizontalPager(
            state = pagerState,
            count = listOfItem.size,
            modifier = Modifier.weight(1f)
        ) { page ->
            val item = listOfItem[page]
            OnBoardingComponent(item)
        }

        //-----------------Indicator + button---------------//
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                HorizontalPagerIndicator(
                    pagerState = pagerState,
                    activeColor = colorScheme.primary,
                    inactiveColor = colorScheme.onSurface.copy(alpha = 0.3f),
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                if (pagerState.currentPage > 0) {
                    OutlinedIconButton(
                        onClick = {
                            scope.launch {
                                pagerState.animateScrollToPage(pagerState.currentPage - 1)
                            }
                        },
                        shape = CircleShape,
                        modifier = Modifier.size(60.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = colorScheme.onSurface
                        )
                    }
                }

                Spacer(Modifier.weight(1f))

                OutlinedIconButton(
                    onClick = {
                        if (pagerState.currentPage == listOfItem.size - 1) {
                            onFinish()
                        } else {
                            scope.launch {
                                pagerState.animateScrollToPage(pagerState.currentPage + 1)
                            }
                        }
                    },
                    shape = CircleShape,
                    modifier = Modifier.size(60.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowForward,
                        contentDescription = "Next",
                        tint = colorScheme.onSurface
                    )
                }
            }
        }
    }
}

fun getOnBoardingData(): List<OnBoardingModel>{
    return listOf<OnBoardingModel>(
        OnBoardingModel(
            R.drawable.chat1,
            "Connect Instantly, Chat Freely",
            "Stay close to your friends and community with fast, secure, and seamless messaging — anytime, anywhere."
        ),
        OnBoardingModel(
            R.drawable.chat2,
            "Conversations That Flow",
            "Experience real-time messaging built for speed, privacy, and effortless connection."
        )
    )
}


@Preview(showBackground = true)
@Composable
private fun ObBoardingPreview() {
    OnBoardingScreen(onFinish = {})

}