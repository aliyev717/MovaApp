package com.example.movie.api

import com.example.movie.data.model.CastingDTO
import com.example.movie.data.model.CommentsResponseModel
import com.example.movie.data.model.MovieDetailDTO
import com.example.movie.data.model.MoviesResponseDTO
import com.example.movie.data.model.PersonCreditDTO
import com.example.movie.data.model.VideosResponseDTO
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface RemoteService {

    @GET("movie/popular")
    suspend fun getPopularMovies(
        @Query("page") page: Int
    ): Response<MoviesResponseDTO>

    @GET("movie/now_playing")
    suspend fun getNowPlayingMovies(
        @Query("page") page: Int
    ): Response<MoviesResponseDTO>

    @GET("movie/top_rated")
    suspend fun getTopRatedMovies(
        @Query("page") page: Int
    ): Response<MoviesResponseDTO>

    @GET("movie/{id}")
    suspend fun getMovieById(@Path("id") id: Int): Response<MovieDetailDTO>

    @GET("movie/{movie_id}/videos")
    suspend fun getMovieTrailer(@Path("movie_id") id: Int): Response<VideosResponseDTO>

    @GET("movie/{movie_id}/credits")
    suspend fun getMovieCredits(@Path("movie_id") id: Int): Response<CastingDTO>

    @GET("person/{person_id}/movie_credits")
    suspend fun getActors(@Path("person_id") id: Int): Response<PersonCreditDTO>

    @GET("movie/{movie_id}/reviews")
    suspend fun getMovieComments(@Path("movie_id") id: Int): Response<CommentsResponseModel>

}
