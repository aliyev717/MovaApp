package com.example.movie.repository

import com.example.movie.common.Resource

interface AuthRepository {

    suspend fun signUp(email: String, password: String): Resource<Unit>
    suspend fun signIn(email: String, password: String): Resource<Unit>

}