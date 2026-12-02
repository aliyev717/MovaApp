package com.example.movie.screen.detail

import androidx.lifecycle.SavedStateHandle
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
class DetailViewModel @Inject constructor(
    private val appRepository: AppRepository,
    savedStateHandle: SavedStateHandle
) : BaseViewModel<DetailUiState, DetailEvent, DetailEffect>(DetailUiState()) {

    private val section = savedStateHandle.get<String>("section")

    init {
        onEvent(DetailEvent.LoadMovies)
    }

    override fun onEvent(event: DetailEvent) {
        when (event) {
            DetailEvent.LoadMovies -> getMovie()
        }
    }


    private fun getMovie() {
        viewModelScope.launch {
            val flow = if (section == "popular") {
                appRepository.getPopularMovies(1)
            } else {
                appRepository.getNowPlayingMovies(1)
            }

            flow.collect { resource ->
                when (resource) {
                    is Resource.Succes -> updateState {
                        it.copy(
                            //movies = resource.data.toMovieList(),
                            isLoading = false,
                            errorMessage = null,
                            movies = resource.data.toMovieList()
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

data class DetailUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val movies: List<MoviesDTO> = emptyList()
)

sealed interface DetailEvent {
    object LoadMovies : DetailEvent
}

sealed interface DetailEffect

private fun MoviesResponseDTO?.toMovieList(): List<MoviesDTO> =
    this?.results?.filterNotNull().orEmpty()