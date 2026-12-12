package com.example.movie.screen.see_all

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
class SeeAllViewModel @Inject constructor(
    private val appRepository: AppRepository,
    savedStateHandle: SavedStateHandle
) : BaseViewModel<SeeAllUiState, SeeAllEvent, SeeAllEffect>(SeeAllUiState()) {

    private val section = savedStateHandle.get<String>("section")

    init {
        onEvent(SeeAllEvent.LoadMovies)
    }

    override fun onEvent(event: SeeAllEvent) {
        when (event) {
            SeeAllEvent.LoadMovies -> getMovie()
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

data class SeeAllUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val movies: List<MoviesDTO> = emptyList()
)

sealed interface SeeAllEvent {
    object LoadMovies : SeeAllEvent
}

sealed interface SeeAllEffect

private fun MoviesResponseDTO?.toMovieList(): List<MoviesDTO> =
    this?.results?.filterNotNull().orEmpty()