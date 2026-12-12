package com.example.movie.screen.explore

import androidx.lifecycle.viewModelScope
import com.example.movie.common.BaseViewModel
import com.example.movie.common.Resource
import com.example.movie.data.model.MoviesDTO
import com.example.movie.data.model.MoviesResponseDTO
import com.example.movie.repository.AppRepository
import com.example.movie.repository.MyListRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ExploreViewModel @Inject constructor(
    private val appRepository: AppRepository,
    private val myListRepository: MyListRepository
) : BaseViewModel<ExploreUiState, ExploreEvent, ExploreEffect>(ExploreUiState()) {

    init {
        viewModelScope.launch {
            myListRepository.getMovie().collect { list ->
                updateState { it.copy(savedIds = list.mapNotNull { movie -> movie.id }.toSet()) }
            }
        }
    }

    override fun onEvent(event: ExploreEvent) {
        when (event) {
            is ExploreEvent.LoadMovies -> getMovie(event.page)
            is ExploreEvent.OnChangeSearchBox -> updateState { it.copy(searchBox = event.search) }
            is ExploreEvent.ToggleBookmark -> toggleBookmark(event.movie)
        }
    }

    private fun toggleBookmark(movie: MoviesDTO) {
        val movieId = movie.id ?: return
        viewModelScope.launch {
            if (movieId in getCurrentState().savedIds) {
                myListRepository.removeMovie(movieId)
            } else {
                myListRepository.addMovie(movie)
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
    val searchBox: String = "",
    val savedIds: Set<Int> = emptySet()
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
    data class ToggleBookmark(val movie: MoviesDTO) : ExploreEvent
}

sealed interface ExploreEffect

private fun MoviesResponseDTO?.toMovieList(): List<MoviesDTO> =
    this?.results?.filterNotNull().orEmpty()