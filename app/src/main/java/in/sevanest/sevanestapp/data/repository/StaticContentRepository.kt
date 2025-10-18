package `in`.sevanest.sevanestapp.data.repository

import android.content.Context
import `in`.sevanest.sevanestapp.data.remote.RetrofitClient
import `in`.sevanest.sevanestapp.data.remote.model.StaticContentResponse

class StaticContentRepository(context: Context) {
    private val apiService = RetrofitClient(context).instance

    suspend fun getStaticContent(page: String): StaticContentResponse {
        return apiService.getStaticContent(page)
    }
}