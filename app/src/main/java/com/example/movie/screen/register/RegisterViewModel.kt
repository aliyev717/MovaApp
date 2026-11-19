package com.example.movie.screen.register

import android.util.Patterns
import androidx.lifecycle.viewModelScope
import com.example.movie.common.BaseViewModel
import com.example.movie.common.Resource
import com.example.movie.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : BaseViewModel<RegisterUiState, RegisterEvent, RegisterUiEffect>(RegisterUiState()) {

    override fun onEvent(event: RegisterEvent) {
        when (event) {
            is RegisterEvent.OnChangePassword -> {
                updateState {
                    it.copy(
                        password = event.password
                    )
                }
            }

            is RegisterEvent.OnChangeEmail -> {
                updateState {
                    it.copy(
                        email = event.email
                    )
                }
            }

            RegisterEvent.OnSignUp -> {
                onSignUp()
            }

            RegisterEvent.OnTogglePasswordVisibility -> {
                updateState {
                    it.copy(
                        isPasswordVisible = !it.isPasswordVisible
                    )
                }
            }
        }
    }

    private fun onSignUp() {
        if (getCurrentState().isLoading) return

        val s = getCurrentState()

        val email = s.email.trim()

        val error = when {

            !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> {
                "Yanlish format"
            }

            s.password.length < 6 -> {
                "Password uzunlugu qisadi"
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

            when (val resut = authRepository.signUp(email, s.password)) {
                is Resource.Succes -> {
                    updateState { it.copy(isLoading = false) }
                    sendEffect(RegisterUiEffect.NavigateToLogin)
                }

                is Resource.Error -> {
                    updateState { it.copy(isLoading = false, errorMessage = resut.message) }
                }

                Resource.Loading -> Unit
            }
        }
    }
}

data class RegisterUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val email: String = "",
    val password: String = "",
    val isPasswordVisible: Boolean = false
)

sealed interface RegisterEvent {
    data class OnChangeEmail(val email: String) : RegisterEvent
    data class OnChangePassword(val password: String) : RegisterEvent
    object OnSignUp : RegisterEvent
    data object OnTogglePasswordVisibility : RegisterEvent
}

sealed interface RegisterUiEffect {
    object NavigateToLogin : RegisterUiEffect
}