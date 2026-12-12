package com.example.movie.screen.mylist

import androidx.lifecycle.viewModelScope
import com.example.movie.common.BaseViewModel
import com.example.movie.data.model.MoviesDTO
import com.example.movie.repository.MyListRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MyListViewModel @Inject constructor(
    private val myListRepository: MyListRepository
) : BaseViewModel<MyListUiState, MyListEvent, MyListEffect>(MyListUiState()) {

    private var loadJob: Job? = null

    override fun onEvent(event: MyListEvent) {
        when (event) {
            MyListEvent.LoadMovies -> loadMovies()
            is MyListEvent.DeleteMovie -> deleteMovie(event.movieId)
        }
    }

    private fun loadMovies() {
        if (loadJob?.isActive == true) return

        loadJob = viewModelScope.launch {
            myListRepository.getMovie()
                .catch { e ->
                    updateState { it.copy(isLoading = false, errorMessage = e.message) }
                }
                .collect { list ->
                    updateState { it.copy(isLoading = false, errorMessage = null, movies = list) }
                }
        }
    }

    private fun deleteMovie(movieId: Int) {
        viewModelScope.launch {
            myListRepository.removeMovie(movieId)
        }
    }
}

data class MyListUiState(
    val isLoading: Boolean = true,
    val errorMessage: String? = null,
    val movies: List<MoviesDTO> = emptyList()
)

sealed interface MyListEvent {
    data object LoadMovies : MyListEvent
    data class DeleteMovie(val movieId: Int) : MyListEvent
}

sealed interface MyListEffect {
    data object NavigateToExplore : MyListEffect
}

