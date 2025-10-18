package `in`.sevanest.sevanestapp.data.repository

import android.content.Context
import `in`.sevanest.sevanestapp.data.remote.RetrofitClient
import `in`.sevanest.sevanestapp.data.remote.model.User

class UserRepository(context: Context) {
    private val apiService = RetrofitClient(context).instance

    suspend fun getMe(): User {
        return apiService.getMe()
    }
}