package com.example.movie.screen.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.example.movie.common.BaseViewModel
import com.example.movie.common.Resource
import com.example.movie.data.model.Cast
import com.example.movie.data.model.MovieDetailDTO
import com.example.movie.data.model.VideosDto
import com.example.movie.repository.AppRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val appRepository: AppRepository,
    savedStateHandle: SavedStateHandle
) : BaseViewModel<DetailUiState, DetailEvent, DetailEffect>(DetailUiState()) {

    override fun onEvent(event: DetailEvent) {
        when (event) {
            DetailEvent.GetMovie -> getMovie()
            DetailEvent.OpenSheet -> updateState { it.copy(isSheetOpen = true) }
            DetailEvent.CloseSheet -> updateState { it.copy(isSheetOpen = false) }
            DetailEvent.GetMovieTrailer -> getMovieTrailer()
            DetailEvent.GetMovieCredits -> getMovieCredit()
        }
    }

    val movieId = savedStateHandle.get<Int>("movieId")

    private fun getMovieTrailer() {
        viewModelScope.launch {
            movieId?.let { id ->
                appRepository.getMovieTrailer(id).collect { resource ->
                    when (resource) {
                        is Resource.Succes -> updateState {
                            it.copy(
                                isLoading = false,
                                errorMessage = null,
                                movieTrailer = resource.data.results
                                    ?.filterNotNull()
                                    ?.filter { video ->
                                        video.site.equals("YouTube", ignoreCase = true) &&
                                                video.type.equals("Trailer", ignoreCase = true)
                                    }.orEmpty()
                            )
                        }

                        is Resource.Error -> updateState {
                            it.copy(
                                isLoading = false,
                                errorMessage = resource.message,
                                movieTrailer = emptyList()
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


    private fun getMovieCredit() {
        viewModelScope.launch {
            movieId?.let { id ->
                appRepository.getMovieCredits(id).collect { resource ->
                    when (resource) {
                        is Resource.Succes -> updateState {
                            it.copy(
                                actors = resource.data.cast?.filterNotNull().orEmpty(),
                                isLoading = false,
                                errorMessage = null
                            )
                        }

                        is Resource.Error -> updateState {
                            it.copy(
                                actors = emptyList(),
                                isLoading = false,
                                errorMessage = resource.message
                            )
                        }

                        is Resource.Loading -> updateState { it.copy(isLoading = true) }
                    }
                }
            }
        }
    }

    private fun getMovie() {
        viewModelScope.launch {
            movieId?.let { id ->
                appRepository.getMovieById(id).collect { resource ->
                    when (resource) {
                        is Resource.Succes -> updateState {
                            it.copy(
                                movie = resource.data,
                                isLoading = false,
                                errorMessage = null
                            )
                        }

                        is Resource.Error -> updateState {
                            it.copy(
                                movie = null,
                                isLoading = false,
                                errorMessage = resource.message
                            )
                        }

                        is Resource.Loading -> updateState { it.copy(isLoading = true) }
                    }
                }
            }
        }
    }

}

data class DetailUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val movie: MovieDetailDTO? = null,
    val isSheetOpen: Boolean = false,
    val movieTrailer: List<VideosDto> = emptyList(),
    val actors: List<Cast> = emptyList()
)

sealed interface DetailEvent {
    object GetMovie : DetailEvent
    object GetMovieCredits : DetailEvent
    object OpenSheet : DetailEvent
    object CloseSheet : DetailEvent
    object GetMovieTrailer : DetailEvent
}

sealed interface DetailEffect

