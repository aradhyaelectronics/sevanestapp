package `in`.sevanest.sevanestapp.ui.static.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import `in`.sevanest.sevanestapp.data.remote.model.StaticContentResponse
import `in`.sevanest.sevanestapp.data.repository.StaticContentRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class StaticContentUIState {
    object Loading : StaticContentUIState()
    data class Success(val content: StaticContentResponse) : StaticContentUIState()
    data class Error(val message: String) : StaticContentUIState()
}

class StaticContentViewModel(private val staticContentRepository: StaticContentRepository) : ViewModel() {

    private val _staticContentState = MutableStateFlow<StaticContentUIState>(StaticContentUIState.Loading)
    val staticContentState: StateFlow<StaticContentUIState> = _staticContentState

    fun fetchStaticContent(page: String) {
        viewModelScope.launch {
            try {
                val response = staticContentRepository.getStaticContent(page)
                _staticContentState.value = StaticContentUIState.Success(response)
            } catch (e: Exception) {
                _staticContentState.value = StaticContentUIState.Error(e.message ?: "An error occurred")
            }
        }
    }
}