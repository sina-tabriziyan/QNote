package com.sina.qnote.feature.auth.signin

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sina.qnote.data.remote.ApiService
import com.sina.qnote.data.remote.HttpClientFactory
import com.sina.qnote.feature.auth.signup.AuthNavigation
import com.sina.qnote.feature.auth.signup.AuthState
import com.sina.qnote.model.AuthRequest
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SignInViewModel : ViewModel() {

    private val _email = MutableStateFlow("")
    val email = _email.asStateFlow()

    private val _password = MutableStateFlow("")
    val password = _password.asStateFlow()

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

    fun signIn() {
        viewModelScope.launch {
            _uiState.update { AuthState.Loading }
            apiService.login(AuthRequest(email = email.value, password = password.value))
                .apply {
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
}