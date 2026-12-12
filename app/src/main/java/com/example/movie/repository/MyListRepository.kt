package com.example.movie.repository

import com.example.movie.data.local.MovieDAO
import com.example.movie.data.local.toDTO
import com.example.movie.data.local.toEntity
import com.example.movie.data.model.MoviesDTO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class MyListRepository @Inject constructor(
    private val movieDAO: MovieDAO
) {
    fun getMovie(): Flow<List<MoviesDTO>> {
        return movieDAO.readMovies().map { entities ->
            entities.map { entity -> entity.toDTO() }
        }
    }

    suspend fun addMovie(movie: MoviesDTO) {
        movie.toEntity()?.let { movieDAO.insertMovie(it) }
    }

    suspend fun removeMovie(movieId: Int) {
        movieDAO.deleteMovie(movieId)
    }

    fun isMovieInList(movieId: Int): Flow<Boolean> {
        return movieDAO.isMovieInList(movieId)
    }
}