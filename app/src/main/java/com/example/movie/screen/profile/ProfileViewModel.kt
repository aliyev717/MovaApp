package com.example.movie.screen.profile

import androidx.lifecycle.viewModelScope
import com.example.movie.common.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor() :
    BaseViewModel<ProfileUiState, ProfileEvent, ProfileEffect>(ProfileUiState()) {

    override fun onEvent(event: ProfileEvent) {
        when (event) {
            ProfileEvent.OnSkipClick -> {
                skipClick()
            }
        }
    }

    private fun skipClick() {
        viewModelScope.launch {
            sendEffect(ProfileEffect.NavigateToLogin)
        }
    }
}

data class ProfileUiState(
    val isLoading: Boolean = false,
)

sealed interface ProfileEvent {
    object OnSkipClick : ProfileEvent
}

sealed interface ProfileEffect {
    object NavigateToLogin : ProfileEffect
}