package com.example.movie.repository

import com.example.movie.api.RemoteService
import com.example.movie.common.Resource
import com.example.movie.data.model.CastingDTO
import com.example.movie.data.model.CommentsResponseModel
import com.example.movie.data.model.MovieDetailDTO
import com.example.movie.data.model.MoviesResponseDTO
import com.example.movie.data.model.PersonCreditDTO
import com.example.movie.data.model.VideosResponseDTO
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

    fun getMovieCredits(id: Int): Flow<Resource<CastingDTO>> = flow {
        emit(Resource.Loading)

        try {
            val response = remoteService.getMovieCredits(id)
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

    fun getActor(id: Int): Flow<Resource<PersonCreditDTO>> = flow {
        emit(Resource.Loading)

        try {
            val response = remoteService.getActors(id)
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

    fun getMovieComments(id: Int): Flow<Resource<CommentsResponseModel>> = flow {
        emit(Resource.Loading)

        try {
            val response = remoteService.getMovieComments(id)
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

    fun getMovieTrailer(id: Int): Flow<Resource<VideosResponseDTO>> = flow {
        emit(Resource.Loading)

        try {
            val response = remoteService.getMovieTrailer(id)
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
