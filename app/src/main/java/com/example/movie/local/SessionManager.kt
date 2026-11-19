package com.example.movie.local

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SessionManager @Inject constructor(@ApplicationContext context: Context) {

    val sp = context.getSharedPreferences("session_prefs", Context.MODE_PRIVATE)

    companion object {
        const val welcome = "WELCOME"
        const val remember = "rememberMe"
    }


    fun saveRememberMe(value: Boolean) {
        sp.edit().putBoolean(remember, value).apply()
    }

    fun isRememberMe(): Boolean {
        return sp.getBoolean(remember, false)
    }

    fun saveWelcomeShown(value: Boolean) {
        sp.edit().putBoolean(welcome, value).apply()
    }

    fun isWelcomeShown(): Boolean {
        return sp.getBoolean(welcome, false)
    }
}