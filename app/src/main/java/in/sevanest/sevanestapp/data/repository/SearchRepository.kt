package `in`.sevanest.sevanestapp.data.repository

import android.content.Context
import `in`.sevanest.sevanestapp.data.remote.RetrofitClient
import `in`.sevanest.sevanestapp.data.remote.model.Product
import `in`.sevanest.sevanestapp.data.remote.model.Service
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope

class SearchRepository(context: Context) {
    private val apiService = RetrofitClient(context).instance

    suspend fun search(query: String, city: String?): Pair<List<Product>, List<Service>> = coroutineScope {
        val products = async { apiService.getProducts(city = city, search = query) }
        val services = async { apiService.getServices(search = query) }
        Pair(products.await(), services.await())
    }
}