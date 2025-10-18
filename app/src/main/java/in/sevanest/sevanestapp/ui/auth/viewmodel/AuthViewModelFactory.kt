package `in`.sevanest.sevanestapp.ui.auth.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import `in`.sevanest.sevanestapp.AppContainer
import `in`.sevanest.sevanestapp.data.local.SessionManager

class AuthViewModelFactory(private val appContainer: AppContainer, private val context: Context) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AuthViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return AuthViewModel(appContainer.authRepository, SessionManager(context), context) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}