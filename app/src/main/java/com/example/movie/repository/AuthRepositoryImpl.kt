package com.example.movie.repository

import com.example.movie.common.Resource
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val firebaseAuth: FirebaseAuth
) : AuthRepository {
    override suspend fun signUp(
        email: String,
        password: String
    ): Resource<Unit> {

        return try {
            firebaseAuth.createUserWithEmailAndPassword(email, password).await()
            firebaseAuth.signOut()
            Resource.Succes(Unit)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Error occured")
        }

    }

    override suspend fun signIn(
        email: String,
        password: String
    ): Resource<Unit> {

        return try {
            firebaseAuth.signInWithEmailAndPassword(email, password).await()
            Resource.Succes(Unit)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Error occured")
        }

    }
}