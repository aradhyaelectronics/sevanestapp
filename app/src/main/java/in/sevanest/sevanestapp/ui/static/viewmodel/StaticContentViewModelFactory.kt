package `in`.sevanest.sevanestapp.ui.static.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import `in`.sevanest.sevanestapp.data.repository.StaticContentRepository

class StaticContentViewModelFactory(private val context: Context) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(StaticContentViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return StaticContentViewModel(StaticContentRepository(context)) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}