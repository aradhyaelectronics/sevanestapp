package `in`.sevanest.sevanestapp.ui.auth.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import `in`.sevanest.sevanestapp.AppContainer
import `in`.sevanest.sevanestapp.data.local.SessionManager
import `in`.sevanest.sevanestapp.data.remote.model.LoginResponse
import `in`.sevanest.sevanestapp.data.remote.model.SignUpResponse
import `in`.sevanest.sevanestapp.util.analytics.AnalyticsHelper
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

// ... (UI State sealed classes remain the same)

class AuthViewModel(
    private val appContainer: AppContainer,
    private val sessionManager: SessionManager, 
    private val context: Context
) : ViewModel() {

    // ... (StateFlow declarations remain the same)

    init {
        // ...
    }

    fun login(email: String, pass: String, role: String) {
        viewModelScope.launch {
            _loginState.value = LoginUIState.Loading
            try {
                val response = appContainer.authRepository.login(email, pass, role)
                sessionManager.saveSession(response.token, role)
                if (role == "User") AnalyticsHelper.logUserLogin(context) else AnalyticsHelper.logPartnerLogin(context)
                _loginState.value = LoginUIState.Success(response)
            } catch (e: Exception) {
                _loginState.value = LoginUIState.Error(e.message ?: "An error occurred")
            }
        }
    }

    fun signUp(name: String, email: String, phone: String, pass: String, role: String, referralCode: String?) {
        viewModelScope.launch {
            _signUpState.value = SignUpUIState.Loading
            try {
                val response = appContainer.authRepository.signUp(name, email, phone, pass, role, referralCode)
                if (role == "User") AnalyticsHelper.logUserSignUp(context) else AnalyticsHelper.logPartnerSignUp(context)
                _signUpState.value = SignUpUIState.Success(response)
            } catch (e: Exception) {
                _signUpState.value = SignUpUIState.Error(e.message ?: "An error occurred")
            }
        }
    }

    fun logout() { /* ... */ }
}