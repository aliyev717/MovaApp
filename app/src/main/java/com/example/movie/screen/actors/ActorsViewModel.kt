package com.example.movie.screen.actors

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.example.movie.common.BaseViewModel
import com.example.movie.common.Resource
import com.example.movie.data.model.CastX
import com.example.movie.data.model.MoviesDTO
import com.example.movie.data.model.MoviesResponseDTO
import com.example.movie.repository.AppRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ActorsViewModel @Inject constructor(
    private val appRepository: AppRepository,
    savedStateHandle: SavedStateHandle
) : BaseViewModel<ActorUiState, ActorEvent, ActorEffect>(ActorUiState()) {

    val actorId = savedStateHandle.get<Int>("actorId")


    private fun getActor() {
        viewModelScope.launch {
            if (actorId == null || actorId == -1) {
                updateState {
                    it.copy(
                        isLoading = false,
                        errorMessage = "Actor ID tapılmadı (null)"
                    )
                }
                return@launch
            }

            actorId.let { id ->
                appRepository.getActor(id).collect { resource ->
                    when (resource) {
                        is Resource.Succes -> updateState {
                            it.copy(
                                isLoading = false,
                                errorMessage = null,
                                movies = resource.data.cast.orEmpty()
                            )
                        }

                        is Resource.Error -> updateState {
                            it.copy(
                                isLoading = false,
                                errorMessage = resource.message,
                                movies = emptyList()
                            )
                        }

                        is Resource.Loading -> {
                            updateState { it.copy(isLoading = true) }
                        }
                    }
                }
            }
        }
    }

    override fun onEvent(event: ActorEvent) {
        when (event) {
            ActorEvent.GetActor -> getActor()
        }
    }

}

data class ActorUiState(
    val isLoading: Boolean = true,
    val errorMessage: String? = null,
    //val actor: PersonCreditDTO? = null
    val movies: List<CastX> = emptyList()
)

sealed interface ActorEvent {
    object GetActor : ActorEvent
}

sealed interface ActorEffect

private fun MoviesResponseDTO?.toMovieList(): List<MoviesDTO> =
    this?.results?.filterNotNull().orEmpty()
