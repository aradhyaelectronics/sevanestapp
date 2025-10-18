package `in`.sevanest.sevanestapp.data.repository

import `in`.sevanest.sevanestapp.data.remote.ApiService
import `in`.sevanest.sevanestapp.data.remote.model.CreateOrderRequest
import `in`.sevanest.sevanestapp.data.remote.model.CreateOrderResponse
import `in`.sevanest.sevanestapp.data.remote.model.Order
import `in`.sevanest.sevanestapp.data.remote.model.PayWithWalletRequest

class OrderRepository(private val apiService: ApiService) {

    suspend fun createOrder(productId: String): CreateOrderResponse {
        return apiService.createOrder(CreateOrderRequest(productId))
    }

    suspend fun payWithWallet(productId: String): Order {
        return apiService.payWithWallet(PayWithWalletRequest(productId))
    }

    suspend fun getMyOrders(): List<Order> {
        return apiService.getMyOrders()
    }
}