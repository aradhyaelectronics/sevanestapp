package `in`.sevanest.sevanestapp.ui.search.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import `in`.sevanest.sevanestapp.data.remote.model.Product
import `in`.sevanest.sevanestapp.data.remote.model.Service
import `in`.sevanest.sevanestapp.data.repository.SearchRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class SearchUIState {
    object Idle : SearchUIState()
    object Loading : SearchUIState()
    data class Success(val products: List<Product>, val services: List<Service>) : SearchUIState()
    data class Error(val message: String) : SearchUIState()
}

class SearchViewModel(private val searchRepository: SearchRepository) : ViewModel() {

    private val _searchState = MutableStateFlow<SearchUIState>(SearchUIState.Idle)
    val searchState: StateFlow<SearchUIState> = _searchState

    fun search(query: String, city: String?) {
        viewModelScope.launch {
            _searchState.value = SearchUIState.Loading
            try {
                val (products, services) = searchRepository.search(query, city)
                _searchState.value = SearchUIState.Success(products, services)
            } catch (e: Exception) {
                _searchState.value = SearchUIState.Error(e.message ?: "An error occurred")
            }
        }
    }
}