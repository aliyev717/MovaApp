package com.example.movie.screen.login

import android.util.Patterns
import androidx.lifecycle.viewModelScope
import com.example.movie.common.BaseViewModel
import com.example.movie.common.Resource
import com.example.movie.local.SessionManager
import com.example.movie.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val sessionManager: SessionManager
) : BaseViewModel<LoginUiState, LoginEvent, LoginEffect>(LoginUiState()) {

    override fun onEvent(event: LoginEvent) {
        when (event) {
            is LoginEvent.OnChangePassword -> {
                updateState {
                    it.copy(
                        password = event.password
                    )
                }
            }

            is LoginEvent.OnChangeEmail -> {
                updateState {
                    it.copy(
                        email = event.email
                    )
                }
            }

            LoginEvent.OnSignIn -> {
                onSignIn()
            }

            LoginEvent.OnChangeCheckBox -> {
                updateState {
                    it.copy(
                        checkBox = !it.checkBox
                    )
                }
            }

            LoginEvent.OnTogglePasswordVisibility -> {
                updateState {
                    it.copy(
                        isPasswordVisible = !it.isPasswordVisible
                    )
                }
            }

        }
    }

    private fun onSignIn() {
        if (getCurrentState().isLoading) return

        val s = getCurrentState()

        val email = s.email.trim()

        val error = when {
            !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> {
                "Dogru formati girin"
            }

            s.password.length < 6 -> {
                "Password uzunlugu qisadir"
            }

            else -> null
        }

        if (error != null) {
            updateState {
                it.copy(
                    errorMessage = error
                )
            }
            return
        }

        viewModelScope.launch {
            updateState { it.copy(isLoading = true, errorMessage = null) }

            when (val result = authRepository.signIn(email, s.password)) {
                is Resource.Succes -> {
                    updateState { it.copy(isLoading = false) }
                    sessionManager.saveRememberMe(getCurrentState().checkBox)
                    sendEffect(LoginEffect.NavigateToHome)
                }

                is Resource.Error -> {
                    updateState { it.copy(isLoading = false, errorMessage = result.message) }
                }

                Resource.Loading -> Unit
            }
        }
    }
}

data class LoginUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val email: String = "",
    val password: String = "",
    val checkBox: Boolean = false,
    val isPasswordVisible: Boolean = false
)

sealed interface LoginEvent {
    data class OnChangeEmail(val email: String) : LoginEvent
    data class OnChangePassword(val password: String) : LoginEvent
    object OnSignIn : LoginEvent
    object OnChangeCheckBox : LoginEvent
    data object OnTogglePasswordVisibility : LoginEvent
}

sealed interface LoginEffect {
    object NavigateToHome : LoginEffect

}