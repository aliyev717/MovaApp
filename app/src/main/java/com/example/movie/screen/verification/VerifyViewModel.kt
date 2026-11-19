package com.example.movie.screen.verification

import androidx.lifecycle.viewModelScope
import com.example.movie.common.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class VerifyViewModel @Inject constructor() :
    BaseViewModel<VerifyUiState, VerifyEvent, VerifyEffect>(VerifyUiState()) {

    override fun onEvent(event: VerifyEvent) {
        when (event) {
            VerifyEvent.OnVerifyClick -> {
                viewModelScope.launch {
                    verifyClick()
                }
            }
        }
    }

    private fun verifyClick() {
        viewModelScope.launch {
            sendEffect(VerifyEffect.NavigateToResetPassword)
        }
    }
}

data class VerifyUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)

sealed interface VerifyEvent {
    object OnVerifyClick : VerifyEvent
}

sealed interface VerifyEffect {
    object NavigateToResetPassword : VerifyEffect
}