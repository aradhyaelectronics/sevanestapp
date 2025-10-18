package `in`.sevanest.sevanestapp.ui.product.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import `in`.sevanest.sevanestapp.AppContainer

class ProductViewModelFactory(private val appContainer: AppContainer) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ProductViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ProductViewModel(appContainer.productRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}