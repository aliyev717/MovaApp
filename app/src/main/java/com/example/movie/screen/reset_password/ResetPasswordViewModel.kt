package com.example.movie.screen.reset_password

import androidx.lifecycle.viewModelScope
import com.example.movie.common.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ResetPasswordViewModel @Inject constructor() :
    BaseViewModel<ResetUiState, ResetEvent, ResetPasswordEffect>(ResetUiState()) {

    override fun onEvent(event: ResetEvent) {
        when (event) {
            is ResetEvent.OnUpdatePassword -> {
                updateState { it.copy(newPassword = event.newPassword) }
            }

            is ResetEvent.OnUpdatePasswordAgain -> {
                updateState { it.copy(newPasswordAgain = event.newPasswordAgain) }
            }

            is ResetEvent.OnTogglePassword ->
                updateState { it.copy(isPasswordVisible = !it.isPasswordVisible) }

            is ResetEvent.OnTogglePasswordAgain ->
                updateState { it.copy(isPasswordAgainVisible = !it.isPasswordAgainVisible) }

            ResetEvent.OnContinueClick -> {
                continueClick()
            }
        }
    }

    private fun continueClick() {
        viewModelScope.launch {
            sendEffect(ResetPasswordEffect.NavigateToLogin)
        }
    }
}

data class ResetUiState(
    val newPassword: String = "",
    val newPasswordAgain: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val isPasswordAgainVisible: Boolean = false,
    val isPasswordVisible: Boolean = false
)

sealed interface ResetEvent {
    data class OnUpdatePassword(val newPassword: String) : ResetEvent
    data class OnUpdatePasswordAgain(val newPasswordAgain: String) : ResetEvent
    object OnTogglePassword : ResetEvent
    object OnTogglePasswordAgain : ResetEvent
    object OnContinueClick : ResetEvent
}

sealed interface ResetPasswordEffect {
    object NavigateToLogin : ResetPasswordEffect
}