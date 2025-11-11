@file:JvmName("SignInScreenKt")

package com.sina.qnote.feature.auth.signup

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import kotlinx.coroutines.flow.collectLatest
import kotlin.jvm.JvmName

@Composable
fun SignupScreen(navController: NavController) {


    val viewMode = viewModel { SignUpViewModel() }

    val email = viewMode.email.collectAsStateWithLifecycle()
    val password = viewMode.password.collectAsStateWithLifecycle()
    val confirmPassword = viewMode.confirmPassword.collectAsStateWithLifecycle()

    val uiState = viewMode.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(true) {
        viewMode.navigationFlow.collectLatest {
            when (it) {
                is AuthNavigation.NavigateToHome -> navController.apply {
                    previousBackStackEntry?.savedStateHandle?.set("email",email)
                    popBackStack()
                }

            }
        }
    }

    when (val state = uiState.value) {
        is AuthState.Error -> Column(
            modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Successful :${state.message}")
            Button(onClick = {
                viewMode.onErrorClick()
            }) {
                Text("Go to Login")
            }
        }

        is AuthState.Loading -> Column(
            modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            CircularProgressIndicator()
            Text("Loading...")

        }

        is AuthState.Normal -> {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Signup", fontSize = 30.sp)
                OutlinedTextField(
                    email.value,
                    onValueChange = { viewMode.updateEmail(it) },
                    label = { Text("Email") },
                    placeholder = { Text("Email") }
                )
                Spacer(modifier = Modifier.size(16.dp))
                OutlinedTextField(
                    password.value,
                    onValueChange = { viewMode.updatePassword(it) },
                    label = { Text("Password") },
                    placeholder = { Text("Password") }
                )
                Spacer(modifier = Modifier.size(16.dp))
                OutlinedTextField(
                    confirmPassword.value,
                    onValueChange = { viewMode.updateConfirmPassword(it) },
                    label = { Text("Confirm Password") },
                    placeholder = { Text("Confirm Password") }
                )
                Spacer(modifier = Modifier.size(16.dp))
                TextButton(
                    onClick = {
                        navController.navigate("signin")
                    },
                ) { Text("Already have an account? Login") }
                Button(onClick = { viewMode.signup() }, modifier = Modifier.fillMaxWidth()) {
                    Text("Sign Up")
                }
            }
        }

        is AuthState.Success ->
            Column(
                modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Successful :${state.response.email}")
                Button(onClick = {
                    viewMode.onSuccessClick(state.response.email)
                }) {
                    Text("Go to Login")
                }
            }
    }


}