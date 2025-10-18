package `in`.sevanest.sevanestapp.ui.subscription.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import `in`.sevanest.sevanestapp.data.remote.model.SubscriptionPlan
import `in`.sevanest.sevanestapp.data.repository.SubscriptionRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class SubscriptionUIState {
    object Loading : SubscriptionUIState()
    data class Success(val plans: List<SubscriptionPlan>) : SubscriptionUIState()
    data class Error(val message: String) : SubscriptionUIState()
}

class SubscriptionViewModel(private val subscriptionRepository: SubscriptionRepository) : ViewModel() {

    private val _subscriptionState = MutableStateFlow<SubscriptionUIState>(SubscriptionUIState.Loading)
    val subscriptionState: StateFlow<SubscriptionUIState> = _subscriptionState

    init {
        fetchSubscriptionPlans()
    }

    private fun fetchSubscriptionPlans() {
        viewModelScope.launch {
            try {
                val plans = subscriptionRepository.getSubscriptionPlans()
                _subscriptionState.value = SubscriptionUIState.Success(plans)
            } catch (e: Exception) {
                _subscriptionState.value = SubscriptionUIState.Error(e.message ?: "An error occurred")
            }
        }
    }

    fun purchaseSubscription(plan: SubscriptionPlan) {
        viewModelScope.launch {
            try {
                subscriptionRepository.createSubscription(plan)
                // TODO: Handle successful subscription
            } catch (e: Exception) {
                // TODO: Handle error
            }
        }
    }
}