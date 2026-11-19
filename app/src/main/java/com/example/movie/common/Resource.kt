package com.example.movie.common

sealed class Resource<out T> {
    data class Succes<T>(val data: T) : Resource<T>()
    data class Error(val message: String) : Resource<Nothing>()
    object Loading : Resource<Nothing>()
}