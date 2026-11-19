package com.example.movie.common

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

abstract class BaseViewModel<State, Event, Effect>(
    protected val initialState: State
) : ViewModel() {

    private val _uiState = MutableStateFlow<State>(initialState)
    val uiState: StateFlow<State> get() = _uiState.asStateFlow()

    private val _effect = Channel<Effect>()
    val effect = _effect.receiveAsFlow()

    abstract fun onEvent(event: Event)

    protected fun updateState(stateUpdate: (State) -> State) {
        _uiState.update(stateUpdate)
    }

    protected fun getCurrentState(): State = _uiState.value

    protected suspend fun sendEffect(effect: Effect) {
        viewModelScope.launch {
            _effect.send(effect)
        }
    }

}