package `in`.sevanest.sevanestapp.data.repository

import android.content.Context
import `in`.sevanest.sevanestapp.data.remote.RetrofitClient
import `in`.sevanest.sevanestapp.data.remote.model.Service

class ServiceRepository(context: Context) {
    private val apiService = RetrofitClient(context).instance

    suspend fun getServices(): List<Service> {
        return apiService.getServices()
    }
}