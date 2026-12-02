package com.example.movie.repository

import com.example.movie.api.RemoteService
import com.example.movie.common.Resource
import com.example.movie.data.model.MovieDetailDTO
import com.example.movie.data.model.MoviesResponseDTO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class AppRepository @Inject constructor(
    private val remoteService: RemoteService
) {
    fun getPopularMovies(page: Int): Flow<Resource<MoviesResponseDTO>> = flow {
        emit(Resource.Loading)

        try {
            val response = remoteService.getPopularMovies(page)
            if (response.isSuccessful) {
                response.body()?.let {
                    emit(Resource.Succes(it))
                } ?: emit(Resource.Error(response.message()))
            } else {
                emit(Resource.Error(response.message()))
            }
        } catch (e: Exception) {
            emit(Resource.Error(e.message.toString()))
        }
    }

    fun getNowPlayingMovies(page: Int): Flow<Resource<MoviesResponseDTO>> = flow {
        emit(Resource.Loading)

        try {
            val response = remoteService.getNowPlayingMovies(page)
            if (response.isSuccessful) {
                response.body()?.let {
                    emit(Resource.Succes(it))
                } ?: emit(Resource.Error(response.message()))
            } else {
                emit(Resource.Error(response.message()))
            }
        } catch (e: Exception) {
            emit(Resource.Error(e.message.toString()))
        }
    }

    fun getTopRatedMovies(page: Int): Flow<Resource<MoviesResponseDTO>> = flow {
        emit(Resource.Loading)

        try {
            val response = remoteService.getTopRatedMovies(page)
            if (response.isSuccessful) {
                response.body()?.let {
                    emit(Resource.Succes(it))
                } ?: emit(Resource.Error(response.message()))
            } else {
                emit(Resource.Error(response.message()))
            }
        } catch (e: Exception) {
            emit(Resource.Error(e.message.toString()))
        }

    }

    fun getMovieById(id: Int): Flow<Resource<MovieDetailDTO>> = flow {
        emit(Resource.Loading)

        try {
            val response = remoteService.getMovieById(id)
            if (response.isSuccessful) {
                response.body()?.let {
                    emit(Resource.Succes(it))
                } ?: emit(Resource.Error(response.message()))
            } else {
                emit(Resource.Error(response.message()))
            }
        } catch (e: Exception) {
            emit(Resource.Error(e.message.toString()))
        }

    }
}
