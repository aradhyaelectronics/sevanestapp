package `in`.sevanest.sevanestapp.data.repository

import android.content.Context
import `in`.sevanest.sevanestapp.data.remote.RetrofitClient
import `in`.sevanest.sevanestapp.data.remote.model.RechargeRequest
import `in`.sevanest.sevanestapp.data.remote.model.WalletBalanceResponse

class WalletRepository(context: Context) {
    private val apiService = RetrofitClient(context).instance

    suspend fun getWalletBalance(): WalletBalanceResponse {
        return apiService.getWalletBalance()
    }

    suspend fun rechargeWallet(amount: Double) {
        apiService.rechargeWallet(RechargeRequest(amount))
    }
}