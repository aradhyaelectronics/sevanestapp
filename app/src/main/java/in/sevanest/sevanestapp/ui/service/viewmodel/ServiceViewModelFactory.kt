package `in`.sevanest.sevanestapp.ui.service.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import `in`.sevanest.sevanestapp.data.repository.ServiceRepository

class ServiceViewModelFactory(private val context: Context) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ServiceViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ServiceViewModel(ServiceRepository(context)) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}