package com.example.movie.screen.explore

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
class ExploreViewModel @Inject constructor(
    private val appRepository: AppRepository
) : BaseViewModel<ExploreUiState, ExploreEvent, ExploreEffect>(ExploreUiState()) {

    override fun onEvent(event: ExploreEvent) {
        when (event) {
            is ExploreEvent.LoadMovies -> {
                getMovie(event.page)
            }

            is ExploreEvent.OnChangeSearchBox -> {
                updateState { it.copy(searchBox = event.search) }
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


data class ExploreUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val movies: List<MoviesDTO> = emptyList(),
    val searchBox: String = ""
) {
    val filteredMovies: List<MoviesDTO>
        get() {

            val allMovies = movies

            return if (searchBox.isBlank()) {
                allMovies
            } else {
                allMovies.filter { movie ->
                    movie.title?.contains(searchBox, ignoreCase = true) == true
                }
            }

        }
}

sealed interface ExploreEvent {
    data class LoadMovies(val page: Int) : ExploreEvent
    data class OnChangeSearchBox(val search: String) : ExploreEvent
}

sealed interface ExploreEffect

private fun MoviesResponseDTO?.toMovieList(): List<MoviesDTO> =
    this?.results?.filterNotNull().orEmpty()