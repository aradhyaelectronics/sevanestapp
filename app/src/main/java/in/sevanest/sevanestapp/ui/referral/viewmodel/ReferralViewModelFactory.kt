package `in`.sevanest.sevanestapp.ui.referral.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import `in`.sevanest.sevanestapp.data.repository.ReferralRepository

class ReferralViewModelFactory(private val context: Context) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ReferralViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ReferralViewModel(ReferralRepository(context)) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}