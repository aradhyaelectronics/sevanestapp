package `in`.sevanest.sevanestapp.data.repository

import `in`.sevanest.sevanestapp.data.remote.RetrofitClient
import `in`.sevanest.sevanestapp.data.remote.model.SubscriptionPlan

class SubscriptionRepository {
    private val apiService = RetrofitClient.instance

    suspend fun getSubscriptionPlans(): List<SubscriptionPlan> {
        return apiService.getSubscriptionPlans()
    }

    suspend fun createSubscription(plan: SubscriptionPlan) {
        apiService.createSubscription(plan)
    }
}