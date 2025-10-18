package `in`.sevanest.sevanestapp.ui.orders.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import `in`.sevanest.sevanestapp.data.remote.model.CreateOrderResponse
import `in`.sevanest.sevanestapp.data.remote.model.Order
import `in`.sevanest.sevanestapp.data.repository.OrderRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class CreateOrderUIState {
    object Idle : CreateOrderUIState()
    object Loading : CreateOrderUIState()
    data class Success(val response: CreateOrderResponse) : CreateOrderUIState()
    data class Error(val message: String) : CreateOrderUIState()
}

sealed class MyOrdersUIState {
    object Loading : MyOrdersUIState()
    data class Success(val orders: List<Order>) : MyOrdersUIState()
    data class Error(val message: String) : MyOrdersUIState()
}

sealed class PayWithWalletUIState {
    object Idle : PayWithWalletUIState()
    object Loading : PayWithWalletUIState()
    data class Success(val order: Order) : PayWithWalletUIState()
    data class Error(val message: String) : PayWithWalletUIState()
}

class OrderViewModel(private val orderRepository: OrderRepository) : ViewModel() {

    private val _createOrderState = MutableStateFlow<CreateOrderUIState>(CreateOrderUIState.Idle)
    val createOrderState: StateFlow<CreateOrderUIState> = _createOrderState

    private val _myOrdersState = MutableStateFlow<MyOrdersUIState>(MyOrdersUIState.Loading)
    val myOrdersState: StateFlow<MyOrdersUIState> = _myOrdersState

    private val _payWithWalletState = MutableStateFlow<PayWithWalletUIState>(PayWithWalletUIState.Idle)
    val payWithWalletState: StateFlow<PayWithWalletUIState> = _payWithWalletState

    init {
        fetchMyOrders()
    }

    fun createOrder(productId: String) {
        viewModelScope.launch {
            _createOrderState.value = CreateOrderUIState.Loading
            try {
                val response = orderRepository.createOrder(productId)
                _createOrderState.value = CreateOrderUIState.Success(response)
            } catch (e: Exception) {
                _createOrderState.value = CreateOrderUIState.Error(e.message ?: "An error occurred")
            }
        }
    }

    fun payWithWallet(productId: String) {
        viewModelScope.launch {
            _payWithWalletState.value = PayWithWalletUIState.Loading
            try {
                val order = orderRepository.payWithWallet(productId)
                _payWithWalletState.value = PayWithWalletUIState.Success(order)
            } catch (e: Exception) {
                _payWithWalletState.value = PayWithWalletUIState.Error(e.message ?: "An error occurred")
            }
        }
    }

    fun resetPayWithWalletState() {
        _payWithWalletState.value = PayWithWalletUIState.Idle
    }

    private fun fetchMyOrders() {
        viewModelScope.launch {
            try {
                val orders = orderRepository.getMyOrders()
                _myOrdersState.value = MyOrdersUIState.Success(orders)
            } catch (e: Exception) {
                _myOrdersState.value = MyOrdersUIState.Error(e.message ?: "An error occurred")
            }
        }
    }
}