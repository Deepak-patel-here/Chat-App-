package com.midnightcoder.myapplication.presentation.screens.otpscreen

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.midnightcoder.myapplication.navigation.Routes
import com.midnightcoder.myapplication.presentation.viewmodels.AuthViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OtpVerificationScreen(
    navController: NavController,
    phoneNumber: String = "+91 XXXXXXXX90",
    onVerifyClick: (String) -> Unit = {},
    onBackClick: () -> Unit = {},
    authViewModel: AuthViewModel= hiltViewModel<AuthViewModel>()
) {
    var otpValues by remember { mutableStateOf(List(6) { "" }) }
    val state = authViewModel.state.value
    val focusRequesters = List(6) { FocusRequester() }
    val coroutineScope = rememberCoroutineScope()
    val keyboard= LocalSoftwareKeyboardController.current

    LaunchedEffect(state.isVerified) {
        if (state.isVerified) {
            navController.navigate(Routes.HomeScreen){
                popUpTo(Routes.OtpVerificationScreen){inclusive=true}
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Verify OTP", color = MaterialTheme.colorScheme.onBackground) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = MaterialTheme.colorScheme.onBackground
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 24.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "Code sent to $phoneNumber",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.bodyLarge
                )

                Spacer(Modifier.height(24.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    otpValues.forEachIndexed { index, value ->
                        OutlinedTextField(
                            value = value,
                            onValueChange = { newValue ->
                                if (newValue.length <= 1 && newValue.all { it.isDigit() }) {
                                    otpValues = otpValues.toMutableList().also { it[index] = newValue }

                                    // Move to next field automatically
                                    if (newValue.isNotEmpty() && index < 5) {
                                        coroutineScope.launch {
                                            delay(50)
                                            focusRequesters[index + 1].requestFocus()
                                        }
                                    }
                                }
                                // If deleted, move focus back
                                else if (newValue.isEmpty() && index > 0) {
                                    coroutineScope.launch {
                                        delay(50)
                                        focusRequesters[index - 1].requestFocus()
                                    }
                                }
                            },
                            modifier = Modifier
                                .width(50.dp)
                                .height(60.dp)
                                .focusRequester(focusRequesters[index])
                                .border(
                                    1.5.dp,
                                    MaterialTheme.colorScheme.primary,
                                    MaterialTheme.shapes.small
                                ),
                            textStyle = LocalTextStyle.current.copy(
                                fontSize = 22.sp,
                                textAlign = TextAlign.Center
                            ),
                            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next, keyboardType = KeyboardType.Number),
                            keyboardActions = KeyboardActions(onNext = {
                                if(index+1<5) {
                                    focusRequesters[index + 1].requestFocus()
                                }else{
                                    keyboard?.hide()
                                    onVerifyClick(otpValues.joinToString(""))
                                }
                            }),
                            singleLine = true,
                        )
                    }
                }

                Spacer(Modifier.height(32.dp))

                Button(
                    onClick = {
                        state.copy(otp = otpValues.joinToString(""))
                        onVerifyClick(state.otp)
                              },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(55.dp),
                    shape = MaterialTheme.shapes.medium
                ) {
                    Text("Verify", fontSize = 18.sp)
                }
            }
        }

        // Auto-focus first field when entering screen
        LaunchedEffect(Unit) {
            delay(200)
            focusRequesters.first().requestFocus()
        }
    }
}


