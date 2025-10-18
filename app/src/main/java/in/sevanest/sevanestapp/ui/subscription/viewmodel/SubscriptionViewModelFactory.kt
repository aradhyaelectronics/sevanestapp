package `in`.sevanest.sevanestapp.ui.subscription.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import `in`.sevanest.sevanestapp.data.repository.SubscriptionRepository

class SubscriptionViewModelFactory(private val subscriptionRepository: SubscriptionRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(SubscriptionViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return SubscriptionViewModel(subscriptionRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}