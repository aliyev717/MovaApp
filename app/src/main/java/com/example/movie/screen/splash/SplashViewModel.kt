package com.example.movie.screen.splash

import androidx.lifecycle.ViewModel
import com.example.movie.local.SessionManager
import com.google.firebase.auth.FirebaseAuth
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val sessionManager: SessionManager
) : ViewModel() {
    fun goDestination(): SplashDestination {
        val user = FirebaseAuth.getInstance().currentUser
        if (!sessionManager.isWelcomeShown()) {
            return SplashDestination.WELCOME
        }
        if (user == null) {
            return SplashDestination.LOGIN
        }

        if (sessionManager.isRememberMe()) {
            return SplashDestination.HOME
        }

        FirebaseAuth.getInstance().signOut()
        return SplashDestination.LOGIN

    }
}

enum class SplashDestination {
    WELCOME, HOME, LOGIN
}
