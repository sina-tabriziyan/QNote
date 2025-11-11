package com.sina.qnote.feature.auth.signup

import  androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sina.qnote.data.remote.ApiService
import com.sina.qnote.data.remote.HttpClientFactory
import com.sina.qnote.model.AuthRequest
import com.sina.qnote.model.AuthResponse
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SignUpViewModel : ViewModel() {
    private val apiService = ApiService(HttpClientFactory.getHttpClient())
    private val _uiState = MutableStateFlow<AuthState>(AuthState.Normal)
    val uiState = _uiState.asStateFlow()


    private val _navigationFlow = MutableSharedFlow<AuthNavigation>()
    val navigationFlow = _navigationFlow.asSharedFlow()


    fun onErrorClick() {
        viewModelScope.launch {
            _uiState.update { AuthState.Normal }
        }
    }

    fun onSuccessClick(email: String) {
        viewModelScope.launch {
            _navigationFlow.emit(AuthNavigation.NavigateToHome(email))
        }
    }

    private val _email = MutableStateFlow("")
    val email = _email.asStateFlow()

    private val _password = MutableStateFlow("")
    val password = _password.asStateFlow()

    private val _confirmPassword = MutableStateFlow("")
    val confirmPassword = _confirmPassword.asStateFlow()


    fun signup() {
        viewModelScope.launch {
            _uiState.update { AuthState.Loading }
            apiService.signup(AuthRequest(email = email.value, password = password.value)).apply {
                if (isSuccess) getOrNull()?.let { AuthState.Success(it) }
                else AuthState.Error(exceptionOrNull()?.message.toString())
            }
        }
    }

    fun updateEmail(email: String) {
        _email.value = email
    }

    fun updatePassword(password: String) {
        _password.value = password
    }

    fun updateConfirmPassword(confirmPassword: String) {
        _confirmPassword.value = confirmPassword
    }
}


sealed interface AuthState {
    object Normal : AuthState
    object Loading : AuthState
    data class Success(val response: AuthResponse) : AuthState
    data class Error(val message: String) : AuthState
}

sealed interface AuthNavigation {
    data class NavigateToHome(val email: String) : AuthNavigation
}