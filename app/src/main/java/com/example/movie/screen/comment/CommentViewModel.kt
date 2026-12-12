package com.example.movie.screen.comment

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.example.movie.common.BaseViewModel
import com.example.movie.common.Resource
import com.example.movie.data.model.CommentsResponseModel
import com.example.movie.data.model.CommentsResponseModelItem
import com.example.movie.repository.AppRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CommentViewModel @Inject constructor(
    private val appRepository: AppRepository,
    savedStateHandle: SavedStateHandle
) : BaseViewModel<CommentUiState, CommentEvent, CommentEffect>(CommentUiState()) {

    val movieId = savedStateHandle.get<Int>("movieId")

    override fun onEvent(event: CommentEvent) {
        when (event) {
            CommentEvent.GetMovieComment -> getMovieComments()
        }
    }

    private fun getMovieComments() {
        viewModelScope.launch {
            movieId?.let { id ->
                appRepository.getMovieComments(id).collect { resource ->
                    when (resource) {
                        is Resource.Succes -> updateState {
                            it.copy(
                                isLoading = false,
                                errorMessage = null,
                                comments = resource.data.toMovieComments()
                            )
                        }

                        is Resource.Error -> updateState {
                            it.copy(
                                isLoading = false,
                                errorMessage = resource.message,
                                comments = emptyList()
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
}

data class CommentUiState(
    val isLoading: Boolean = true,
    val errorMessage: String? = null,
    val comments: List<CommentsResponseModelItem> = emptyList()
)

sealed interface CommentEvent {
    object GetMovieComment : CommentEvent
}

sealed interface CommentEffect

private fun CommentsResponseModel?.toMovieComments(): List<CommentsResponseModelItem> =
    this?.results?.filterNotNull().orEmpty()
