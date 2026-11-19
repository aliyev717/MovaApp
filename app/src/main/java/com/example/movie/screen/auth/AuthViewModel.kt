package com.example.movie.screen.auth

import androidx.lifecycle.viewModelScope
import com.example.movie.common.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
) : BaseViewModel<AuthUiState, AuthUiEvent, AuthEffect>(AuthUiState()) {

    override fun onEvent(event: AuthUiEvent) {
        when (event) {
            AuthUiEvent.SignInClick -> {
                onSignIn()
            }

            AuthUiEvent.SignUpClick -> {
                onSignUp()
            }
        }
    }

    private fun onSignIn() {
        viewModelScope.launch {
            updateState { it.copy(isLoading = true) }
            sendEffect(AuthEffect.NavigateToLogin)
        }
    }

    private fun onSignUp() {
        viewModelScope.launch {
            updateState { it.copy(isLoading = true) }
            sendEffect(AuthEffect.NavigateToRegister)
        }
    }

}


data class AuthUiState(
    val isLoading: Boolean = false,
)

sealed interface AuthUiEvent {
    object SignInClick : AuthUiEvent
    object SignUpClick : AuthUiEvent
}

sealed interface AuthEffect {
    data object NavigateToLogin : AuthEffect
    data object NavigateToRegister : AuthEffect
}


