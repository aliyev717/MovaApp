package com.example.movie.data.local

import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy.Companion.REPLACE
import androidx.room3.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface MovieDAO {

    @Insert(onConflict = REPLACE)
    suspend fun insertMovie(movie: MovieEntity)

    @Query("DELETE FROM my_list WHERE id = :movieId")
    suspend fun deleteMovie(movieId: Int)

    @Query("SELECT * FROM my_list ORDER BY addedAt DESC")
    fun readMovies(): Flow<List<MovieEntity>>

    @Query("SELECT EXISTS(SELECT 1 FROM my_list WHERE id = :movieId)")
    fun isMovieInList(movieId: Int): Flow<Boolean>

}