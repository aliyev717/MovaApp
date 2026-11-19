package com.example.movie.screen.onboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movie.local.SessionManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OnBoardViewModel @Inject constructor(
    private val sessionManager: SessionManager
) : ViewModel() {

    private val _effect = Channel<OnBoardEffect>()
    val effect get() = _effect.receiveAsFlow()

    fun onEvent(event: OnBoardEvent) {
        when (event) {
            OnBoardEvent.StartClick -> {
                onStartClick()
            }
        }
    }

    private fun onStartClick() {
        sessionManager.saveWelcomeShown(true)
        viewModelScope.launch {
            _effect.send(OnBoardEffect.NavigateToLogin)
        }
    }
}

sealed interface OnBoardEvent {
    data object StartClick : OnBoardEvent
}

sealed interface OnBoardEffect {
    data object NavigateToLogin : OnBoardEffect
}