package com.example.movie.screen.home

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
class HomeViewModel @Inject constructor(
    private val appRepository: AppRepository
) : BaseViewModel<HomeUiState, HomeEvent, HomeEffect>(HomeUiState()) {
    override fun onEvent(event: HomeEvent) {
        when (event) {
            is HomeEvent.GetMovie -> {
                getPopularMovies(event.page)
            }

            is HomeEvent.GetNowPlaying -> {
                getNowPlayingMovies(event.page)
            }

            is HomeEvent.GetTopRated -> {
                getTopRatedMovies(event.page)
            }
        }
    }

    private fun getTopRatedMovies(page: Int) {
        viewModelScope.launch {
            appRepository.getTopRatedMovies(page).collect { resource ->
                when (resource) {
                    is Resource.Succes -> updateState {
                        it.copy(
                            isLoading = false,
                            errorMessage = null,
                            topRatedMovies = resource.data.toMovieList()
                        )
                    }

                    is Resource.Error -> updateState {
                        it.copy(
                            isLoading = false,
                            errorMessage = resource.message,
                            topRatedMovies = emptyList()
                        )
                    }

                    is Resource.Loading -> updateState {
                        it.copy(
                            isLoading = true
                        )
                    }
                }
            }
        }
    }

    private fun getNowPlayingMovies(page: Int) {
        viewModelScope.launch {
            appRepository.getNowPlayingMovies(page).collect { resource ->
                when (resource) {
                    is Resource.Succes -> updateState {
                        it.copy(
                            isLoading = false,
                            errorMessage = null,
                            nowPlayingMovies = resource.data.toMovieList()
                        )
                    }

                    is Resource.Error -> updateState {
                        it.copy(
                            isLoading = false,
                            errorMessage = resource.message,
                            nowPlayingMovies = emptyList()
                        )
                    }

                    is Resource.Loading -> updateState {
                        it.copy(
                            isLoading = true
                        )
                    }
                }
            }
        }
    }

    private fun getPopularMovies(page: Int) {
        viewModelScope.launch {
            appRepository.getPopularMovies(page).collect { resource ->
                when (resource) {
                    is Resource.Succes -> updateState {
                        it.copy(
                            isLoading = false,
                            errorMessage = null,
                            popularMovies = resource.data.toMovieList()
                        )
                    }

                    is Resource.Error -> updateState {
                        it.copy(
                            isLoading = false,
                            errorMessage = resource.message,
                            popularMovies = emptyList()
                        )
                    }

                    is Resource.Loading -> updateState {
                        it.copy(
                            isLoading = true
                        )
                    }
                }
            }
        }
    }
}


data class HomeUiState(
    val isLoading: Boolean = false,
    val popularMovies: List<MoviesDTO> = emptyList(),
    val nowPlayingMovies: List<MoviesDTO> = emptyList(),
    val topRatedMovies: List<MoviesDTO> = emptyList(),
    val errorMessage: String? = null
)

sealed interface HomeEvent {
    data class GetMovie(val page: Int) : HomeEvent
    data class GetNowPlaying(val page: Int) : HomeEvent
    data class GetTopRated(val page: Int) : HomeEvent
}

sealed interface HomeEffect {}

private fun MoviesResponseDTO?.toMovieList(): List<MoviesDTO> =
    this?.results?.filterNotNull().orEmpty()