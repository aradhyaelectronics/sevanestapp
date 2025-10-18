package `in`.sevanest.sevanestapp.data.repository

import android.content.Context
import `in`.sevanest.sevanestapp.data.remote.RetrofitClient
import `in`.sevanest.sevanestapp.data.remote.model.ReferralCodeResponse

class ReferralRepository(context: Context) {
    private val apiService = RetrofitClient(context).instance

    suspend fun getReferralCode(): ReferralCodeResponse {
        return apiService.getReferralCode()
    }
}