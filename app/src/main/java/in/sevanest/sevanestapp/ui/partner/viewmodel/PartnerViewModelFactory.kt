package `in`.sevanest.sevanestapp.ui.partner.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import `in`.sevanest.sevanestapp.data.repository.PartnerRepository

class PartnerViewModelFactory(private val context: Context) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(PartnerViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return PartnerViewModel(PartnerRepository(context)) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}