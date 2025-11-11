package com.sina.qnote.feature.auth.signin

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
import com.sina.qnote.feature.auth.signup.AuthNavigation
import com.sina.qnote.feature.auth.signup.AuthState
import com.sina.qnote.feature.auth.signup.SignUpViewModel
import kotlinx.coroutines.flow.collectLatest

@Composable
fun SignInScreen(navController: NavController) {


    val viewMode = viewModel { SignInViewModel() }

    val email = viewMode.email.collectAsStateWithLifecycle()
    val password = viewMode.password.collectAsStateWithLifecycle()


    val uiState = viewMode.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(true) {
        viewMode.navigationFlow.collectLatest {
            when (it) {
                is AuthNavigation.NavigateToHome -> navController.apply {
                    getBackStackEntry("home").savedStateHandle["email"] = email.value
                    popBackStack("home", false)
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


                TextButton(onClick = {
                    navController.popBackStack()
                }, modifier = Modifier.fillMaxWidth()) {
                    Text("Forgot Password")
                }

                Button(onClick = {}, modifier = Modifier.fillMaxWidth()) {
                    Text("Sign In")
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