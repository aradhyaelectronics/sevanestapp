package `in`.sevanest.sevanestapp.ui.product.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import `in`.sevanest.sevanestapp.data.remote.model.Product
import `in`.sevanest.sevanestapp.data.repository.ProductRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class ProductUIState {
    object Loading : ProductUIState()
    data class Success(val products: List<Product>) : ProductUIState()
    data class Error(val message: String) : ProductUIState()
}

sealed class CreateProductUIState {
    object Idle : CreateProductUIState()
    object Loading : CreateProductUIState()
    object Success : CreateProductUIState()
    data class Error(val message: String) : CreateProductUIState()
}

class ProductViewModel(private val productRepository: ProductRepository) : ViewModel() {

    private val _productState = MutableStateFlow<ProductUIState>(ProductUIState.Loading)
    val productState: StateFlow<ProductUIState> = _productState

    private val _createProductState = MutableStateFlow<CreateProductUIState>(CreateProductUIState.Idle)
    val createProductState: StateFlow<CreateProductUIState> = _createProductState

    init {
        fetchProducts("default_city") // TODO: Replace with user's actual city
    }

    fun fetchProducts(city: String?) {
        viewModelScope.launch {
            _productState.value = ProductUIState.Loading
            try {
                val products = productRepository.getProducts(city)
                _productState.value = ProductUIState.Success(products)
            } catch (e: Exception) {
                _productState.value = ProductUIState.Error(e.message ?: "An error occurred")
            }
        }
    }

    fun createProduct(name: String, description: String, price: String, imageUri: String, city: String) {
        viewModelScope.launch {
            _createProductState.value = CreateProductUIState.Loading
            try {
                productRepository.createProduct(name, description, price.toDouble(), imageUri, city)
                _createProductState.value = CreateProductUIState.Success
            } catch (e: Exception) {
                _createProductState.value = CreateProductUIState.Error(e.message ?: "An error occurred")
            }
        }
    }
}