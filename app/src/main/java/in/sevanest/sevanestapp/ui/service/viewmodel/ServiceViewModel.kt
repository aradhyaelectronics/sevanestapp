package `in`.sevanest.sevanestapp.ui.service.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import `in`.sevanest.sevanestapp.data.remote.model.Service
import `in`.sevanest.sevanestapp.data.repository.ServiceRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class ServiceUIState {
    object Loading : ServiceUIState()
    data class Success(val services: List<Service>) : ServiceUIState()
    data class Error(val message: String) : ServiceUIState()
}

class ServiceViewModel(private val serviceRepository: ServiceRepository) : ViewModel() {

    private val _serviceState = MutableStateFlow<ServiceUIState>(ServiceUIState.Loading)
    val serviceState: StateFlow<ServiceUIState> = _serviceState

    init {
        fetchServices()
    }

    private fun fetchServices() {
        viewModelScope.launch {
            try {
                val services = serviceRepository.getServices()
                _serviceState.value = ServiceUIState.Success(services)
            } catch (e: Exception) {
                _serviceState.value = ServiceUIState.Error(e.message ?: "An error occurred")
            }
        }
    }
}