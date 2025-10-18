package `in`.sevanest.sevanestapp.ui.profile.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import `in`.sevanest.sevanestapp.data.remote.model.User
import `in`.sevanest.sevanestapp.data.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class UserProfileUIState {
    object Loading : UserProfileUIState()
    data class Success(val user: User) : UserProfileUIState()
    data class Error(val message: String) : UserProfileUIState()
}

class UserViewModel(private val userRepository: UserRepository) : ViewModel() {

    private val _userProfileState = MutableStateFlow<UserProfileUIState>(UserProfileUIState.Loading)
    val userProfileState: StateFlow<UserProfileUIState> = _userProfileState

    init {
        fetchUserProfile()
    }

    private fun fetchUserProfile() {
        viewModelScope.launch {
            try {
                val user = userRepository.getMe()
                _userProfileState.value = UserProfileUIState.Success(user)
            } catch (e: Exception) {
                _userProfileState.value = UserProfileUIState.Error(e.message ?: "An error occurred")
            }
        }
    }
}