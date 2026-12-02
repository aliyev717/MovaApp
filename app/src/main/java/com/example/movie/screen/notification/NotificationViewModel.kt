package com.example.movie.screen.notification

import androidx.lifecycle.viewModelScope
import com.example.movie.common.BaseViewModel
import com.example.movie.common.Resource
import com.example.movie.data.model.MoviesDTO
import com.example.movie.data.model.MoviesResponseDTO
import com.example.movie.repository.AppRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NotificationViewModel @Inject constructor(
    private val appRepository: AppRepository
) : BaseViewModel<NotificationUiState, NotificationEvent, NotificationEffect>(NotificationUiState()) {

    override fun onEvent(event: NotificationEvent) {
        when (event) {
            is NotificationEvent.LoadMovies -> {
                getMovie(event.page)
            }
        }
    }

    private fun getMovie(page: Int) {
        viewModelScope.launch {
            appRepository.getNowPlayingMovies(page).collect { resource ->
                when (resource) {
                    is Resource.Succes -> updateState {
                        it.copy(
                            movies = resource.data.toMovieList(),
                            isLoading = false,
                            errorMessage = null
                        )
                    }

                    is Resource.Error -> updateState {
                        it.copy(
                            errorMessage = resource.message,
                            isLoading = false,
                            movies = emptyList()
                        )
                    }

                    is Resource.Loading -> updateState {
                        it.copy(isLoading = true)
                    }
                }
            }
        }
    }
}

data class NotificationUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val movies: List<MoviesDTO> = emptyList()
)

sealed interface NotificationEvent {
    data class LoadMovies(val page: Int) : NotificationEvent

}

sealed interface NotificationEffect

private fun MoviesResponseDTO?.toMovieList(): List<MoviesDTO> =
    this?.results?.filterNotNull().orEmpty()